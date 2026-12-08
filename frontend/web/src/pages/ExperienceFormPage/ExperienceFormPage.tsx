import type { locationServiceProps } from "@shared/interfaces/locationServiceProps";
import type { experienceServiceProps } from "@shared/interfaces/experienceServiceProps";
import type { ExperienceFormDTO } from "@shared/models/ExperienceFormDTO";

import { createExperienceService } from "@shared/services/experience.service";
import { createLocationService } from "@shared/services/location.service";
import { useUserStore } from "@shared/stores/userStore";
import { useEffect, useRef, useState, type ChangeEvent } from "react";
import { useNavigate } from "react-router-dom";
import { API } from "../../api/client";
import { ApiError } from "@shared/api/apiError";
import { toast } from "sonner";
import type { AddressDTO } from "@shared/models/AddressDTO";

/**
 * Page with the form to publish a new experience, including optional
 * multimedia (photos and videos).
 * The services can be injected (used by the integration tests); by default
 * they use the real API client.
 */
export default function ExperienceFormPage({ experienceService = createExperienceService(API), locationService = createLocationService(API) }: experienceServiceProps & locationServiceProps) {

    const [categories, setCategories] = useState<string[]>([]);

    const [addresses, setAddresses] = useState<AddressDTO[]>([]);
    const [addressInput, setAddressInput] = useState<string>("");
    const [selectedAddress, setSelectedAddress] = useState<AddressDTO | null>(null);

    const [loading, setLoading] = useState<boolean>(true);

    const { user } = useUserStore();

    const skipNextAutofill = useRef(false);

    const navigate = useNavigate();

    const today = new Date();


    // On mount: redirect to login if nobody is authenticated and load the
    // categories and cities that populate the form.
    useEffect(() => {
        if (user === null) {
            navigate("/log-in");
        }

        const fetchCategories = async () => {
            try {
                const data = await experienceService.getCategories();
                setCategories(data)
            }
            catch (error) {
                console.error(error)
            }
        }
        Promise.all([
            fetchCategories(),
        ]).finally(() => setLoading(false));
    }, [])

    /** Turns a backend category (e.g. "FOOD_AND_DRINK") into a readable label. */
    function formatCategory(category: string): string {
        return category.replace(/_/g, " ");
    }

    useEffect(() => {
        // Evitamos consultar al seleccionar una sugerencia.
        if (skipNextAutofill.current) {
            skipNextAutofill.current = false;
            return;
        }

        const value = addressInput.trim();

        if (value.length < 3) {
            setAddresses([]);
            return;
        }

        let cancelled = false;

        const timeout = setTimeout(async () => {
            try {
                const data = await locationService.getAutofillOptions(value);

                if (!cancelled) {
                    setAddresses(data);
                }
            } catch (error) {
                if (!cancelled) {
                    console.error(error);
                    setAddresses([]);
                }
            }
        }, 500);

        return () => {
            cancelled = true;
            clearTimeout(timeout);
        };
    }, [addressInput]);

    async function onChangeAddress(e: ChangeEvent<HTMLInputElement>) {
        const value = e.target.value;

        setAddressInput(value);
    }

    function handleSelectAddress(address: AddressDTO) {
        skipNextAutofill.current = true;
        setSelectedAddress(address);
        setAddressInput(address.address);
        setAddresses([]);
    }
    /**
     * Submits the form:
     * 1. Validates that at most 3 categories are selected.
     * 2. Creates the experience.
     * 3. Uploads the selected multimedia files, if any.
     * 4. Navigates to the new experience's detail page.
     * Errors: 5xx navigates to the error page, 415 warns about the unsupported
     * file format, anything else shows a toast with the error message.
     */
    async function handleSubmit(event: React.FormEvent<HTMLFormElement>) {
        console.log("Submitting experience form...");
        event.preventDefault();

        const formData = new FormData(event.currentTarget);

        const title = formData.get("title") as string;
        const description = formData.get("description") as string;
        const dateValue = formData.get("date") as string;
        const rating = Number(formData.get("rating") as string)
        const categories = formData.getAll("categories") as string[];
        const address = formData.get("address") as string;
        const city = selectedAddress?.city ?? formData.get("city") as string;
        const country = selectedAddress?.country ?? formData.get("country") as string;

        const multimediaInput = event.currentTarget.elements.namedItem("multimedia") as HTMLInputElement;
        const files = multimediaInput.files
            ? Array.from(multimediaInput.files)
            : [];

        console.log("Form data:", { title, description, dateValue, rating, categories, files, city, country });

        if (categories.length > 3) {
            console.log("Too many categories selected:", categories);
            toast.warning("No more than 3 categories are allowed for an experience");
            return;
        }

        if(!city || !country){
            toast.warning("City and country are required fields");
            return;
        }

        const date = new Date(dateValue);


        date.setHours(0, 0, 0, 0);
        today.setHours(0, 0, 0, 0);
        console.log("Selected date:", date, "Today:", today);
        if (date > new Date()) {
            console.log("Selected date is after today:", date);
            toast.warning("The experience cannot have a date after today");
            return;
        }

        let latitude = null;
        let longitude = null;

        if (selectedAddress && address === selectedAddress.address && city === selectedAddress.city && country === selectedAddress.country) {
            console.log("Adding coordinates")
            latitude = selectedAddress.latitude
            longitude = selectedAddress.longitude
        }

        const experienceRequest: ExperienceFormDTO = {
            title,
            description,
            date: dateValue,
            rating,
            categories,
            latitude: latitude,
            longitude: longitude,
            location: address,
            city: city,
            country: country,
        }

        for (const file of files) {
            if (file.size > 16 * 1024 * 1024) {
                toast.warning("File size exceeds the 16MB limit. Please upload smaller files.");
                return;
            }
        }

        try {
            const newExperience = await experienceService.postExperience(experienceRequest);

            if (files.length > 0) {
                await experienceService.addMultimedia(files, newExperience.id);
            }
            console.log("Experience created successfully:", newExperience);
            navigate(`/experiences/${newExperience.id}`)
        }
        catch (error) {
            if (error instanceof ApiError && error.status >= 500) {
                console.error(error);
                navigate("/error");
                return;
            }
            else if (error instanceof ApiError && error.status === 415) {
                toast.error("Unsupported file format. Please upload images (JPEG, PNG, GIF) or videos (MP4, WebM, QuickTime, AVI, MKV).");
            }
            else if (error instanceof Error) {
                toast.error(error.message);
            } else {
                toast.error("Error while publishing your experience.");
            }
        }

    }

    if (loading) {
        return (
            <div className="min-h-[60vh] flex items-center justify-center p-6" role="status">
                <div className="flex flex-col items-center gap-4 text-center">
                    <div className="w-12 h-12 border-4 border-[#D5E1EE] border-t-[#4A90D9] rounded-full animate-spin" />

                    <div className="space-y-1">
                        <h3 className="text-xl font-bold text-[#1E3A5F]">
                            Rendering the experience form...
                        </h3>
                        <p className="text-[#4A90C2]">
                            We're gathering all the necessary information to help you publish your experience. This may take a few seconds.
                        </p>
                    </div>
                </div>
            </div>
        );
    }


    return (<>
        <div className="container mx-auto max-w-6xl rounded-3xl bg-white shadow-2xl p-6 md:p-10">

            <h3 id="experienceFormTitle" className="text-center mb-10">New Experience</h3>

            <form onSubmit={handleSubmit} className="mx-auto grid grid-cols-1 md:grid-cols-2 gap-x-8 gap-y-6">
                <div className="flex flex-col gap-6">

                    <div className="flex flex-col gap-3">

                        <div className="flex flex-col gap-3 sm:col-span-3">
                            <label htmlFor="title">Title</label>
                            <input type="text" id="title" name="title" required />
                        </div>
                    </div>

                    <div className="grid grid-cols-1 sm:grid-cols-2 gap-6">
                        <div className="flex flex-col gap-3 sm:col-span-1">
                            <label htmlFor="rating">Rating</label>
                            <input type="number" id="rating" name="rating" min="0" max="10" step="0.1" required />
                        </div>
                        <div className="flex flex-col gap-3">
                            <label htmlFor="date">Date</label>
                            <input type="date" id="date" name="date" />
                        </div>
                    </div>

                    <div className="flex flex-col gap-3">
                        <label>Category</label>
                        <div className="grid grid-cols-2 sm:grid-cols-3 gap-x-6 gap-y-3">
                            {categories.map(category => (
                                <label key={category} className="flex items-center gap-2">
                                    <input type="checkbox" name="categories" value={category} />{formatCategory(category)}
                                </label>
                            ))}
                        </div>
                    </div>

                    <div className="flex flex-col gap-3 sm:col-span-3">
                        <label htmlFor="address">Address</label>

                        <div className="relative w-full">
                            <input type="text" id="address" name="address" value={addressInput} onChange={onChangeAddress} autoComplete="off" required className="w-full" />

                            {addresses.length > 0 && (
                                <ul className="absolute left-0 right-0 top-full z-50 mt-2
                           max-h-60 overflow-y-auto rounded-xl
                           border border-[#D5E1EE] bg-white shadow-lg">

                                    {addresses.map((address, index) => (
                                        <li key={`${address.address}-${index}`}>
                                            <button
                                                type="button"
                                                onMouseDown={(e) => e.preventDefault()}
                                                onClick={() => handleSelectAddress(address)}
                                                className="!flex !w-full !items-center !justify-start
                                       !rounded-none !border-0 !bg-white
                                       !px-4 !py-3 !text-left !text-[#1E3A5F]
                                       border-b border-[#E5EDF5]
                                       transition-colors hover:!bg-[#DCEFFD]
                                       hover:!text-[#1E3A5F]"
                                            >
                                                <span className="block break-words font-medium">
                                                    {address.address}
                                                </span>
                                            </button>
                                        </li>
                                    ))}
                                </ul>
                            )}
                        </div>
                    </div>

                    <div className="grid grid-cols-1 sm:grid-cols-2 gap-6">
                        <div className="flex flex-col gap-3">
                            <label htmlFor="city">City</label>
                            <input type="text" id="city" name="city" value={selectedAddress?.city} required />
                        </div>
                        <div className="flex flex-col gap-3">
                            <label htmlFor="country">Country</label>
                            <input type="text" id="country" name="country" value={selectedAddress?.country} required />
                        </div>
                    </div>

                    <div className="flex flex-col gap-3">
                        <label htmlFor="description">Experience Description</label>
                        <textarea id="description" name="description" rows={6} required className="resize-none" />
                    </div>

                    <div className="flex justify-center mt-2">
                        <button type="submit">Publish</button>
                    </div>

                </div>

                <div className="flex flex-col items-center justify-center gap-6">
                    <div className="flex justify-center items-center w-full flex-1">
                        <input type="file" id="multimedia" name="multimedia" accept="image/jpeg, image/png, image/gif, video/mp4, video/webm, video/quicktime, video/x-msvideo, video/x-matroska" multiple />
                    </div>
                    <p>Add Multimedia</p>
                </div>

            </form>
        </div>
    </>)
}
