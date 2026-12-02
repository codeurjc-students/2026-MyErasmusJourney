import type { cityServiceProps } from "@shared/interfaces/cityServiceProps";
import type { experienceServiceProps } from "@shared/interfaces/experienceServiceProps";
import type { CitySimpleDTO } from "@shared/models/CitySimpleDTO";
import type { ExperienceFilters } from "@shared/models/ExperienceFilters";
import { ApiError } from "@shared/api/apiError";
import { createCityService } from "@shared/services/city.service";
import { createExperienceService } from "@shared/services/experience.service";
import { useEffect, useState, type FormEvent } from "react";
import { useNavigate } from "react-router-dom";
import { API } from "../../api/client";
import "./Filter.css";
import { toast } from "sonner";
import LoadingComponent from "../Loading/LoadingComponent";
import { Trash2 } from "lucide-react";

interface filterProps {
    setFilters: (filters: ExperienceFilters) => void;
    filters: ExperienceFilters;
}

export default function Filter({ setFilters, filters, experienceService = createExperienceService(API), cityService = createCityService(API) }: filterProps & experienceServiceProps & cityServiceProps) {

    const initialFilters: ExperienceFilters = {
        page: 0,
        minRating: undefined,
        maxRating: undefined,
        from: undefined,
        to: undefined,
        cityName: undefined,
        categories: []
    };

    const [cities, setCities] = useState<CitySimpleDTO[]>([]);
    const [categories, setCategories] = useState<string[]>([]);
    const [isLoading, setIsLoading] = useState(true);
    const navigate = useNavigate();
    const [draftFilters, setDraftFilters] = useState<ExperienceFilters>(filters);

    function formatCategory(category: string): string {
        return category.replaceAll("_", " ");
    }

    useEffect(() => {
        const fetchCities = async () => {
            try {
                const data = await cityService.getAll();
                setCities(data);
            } catch (error) {
                if (error instanceof ApiError && error.status >= 500) {
                    console.error(error);
                    navigate("/error");
                    return;
                }
                else if (error instanceof Error) {
                    toast.error(error.message);
                } else {
                    toast.error("An unexpected error occurred");
                }
            }
        };

        const fetchCategories = async () => {
            try {
                const data = await experienceService.getCategories();
                setCategories(data);
            } catch (error) {
                if (error instanceof ApiError && error.status >= 500) {
                    console.error(error);
                    navigate("/error");
                    return;
                }
                else if (error instanceof Error) {
                    toast.error(error.message);
                } else {
                    toast.error("An unexpected error occurred while fetching categories");
                }
            }
        };

        Promise.all([
            fetchCities(),
            fetchCategories()
        ]).finally(() => setIsLoading(false));
    }, []);

    function filterExperiences(e: FormEvent<HTMLFormElement>) {
        e.preventDefault();

        const formData = new FormData(e.currentTarget);

        const minRatingValue = formData.get("minRating");
        const maxRatingValue = formData.get("maxRating");
        const cityValue = (formData.get("city") as string).trim();

        const minRating = minRatingValue ? Number(minRatingValue) : undefined;
        const maxRating = maxRatingValue ? Number(maxRatingValue) : undefined;
        const from = (formData.get("from") as string) || undefined;
        const to = (formData.get("to") as string) || undefined;
        const cityName = cityValue || undefined;
        const selectedCategories = formData.getAll("categories") as string[];

        setFilters({ minRating, maxRating, from, to, cityName, page: 0, categories: selectedCategories })
    }

    function cleanFilters() {
        setFilters(initialFilters);
        setFilters(initialFilters);
    }

    if (isLoading) {
        return (
            <>
                <LoadingComponent description="Filter options are loading. Please wait a moment while we prepare the best experiences for you." />
            </>
        );
    }

    return (
        <form className="filter-panel" onSubmit={filterExperiences}>
            <h4 className="filter-title">Tailor Your Exploration</h4>

            <div className="filter-section">
                <h5>Rating</h5>

                <div className="filter-rating">
                    <div className="filter-field">
                        <label htmlFor="minRating">At least</label>
                        <input
                            type="number"
                            id="minRating"
                            name="minRating"
                            min="0"
                            max="10"
                            step="0.01"
                            placeholder="0.00"
                            value={draftFilters.minRating}
                            onChange={event => setDraftFilters(prev => ({
                                ...prev,
                                minRating: event.target.value === "" ? undefined : Number(event.target.value)
                            }))}
                        />
                    </div>

                    <div className="filter-field">
                        <label htmlFor="maxRating">No more than</label>
                        <input
                            type="number"
                            id="maxRating"
                            name="maxRating"
                            min="0"
                            max="10"
                            step="0.01"
                            placeholder="10.00"
                            value={draftFilters.maxRating}
                            onChange={event => setDraftFilters(prev => ({
                                ...prev,
                                maxRating: event.target.value === "" ? undefined : Number(event.target.value)
                            }))}
                        />
                    </div>
                </div>
            </div>

            <div className="filter-section">
                <h5>Date</h5>

                <div className="filter-dates">
                    <div className="filter-field">
                        <label htmlFor="from">From</label>
                        <input
                            type="date"
                            id="from"
                            name="from"
                            value={draftFilters.from}
                            onChange={event => setDraftFilters(prev => ({
                                ...prev,
                                from: event.target.value
                            }))}
                        />
                    </div>

                    <div className="filter-field">
                        <label htmlFor="to">To</label>
                        <input
                            type="date"
                            id="to"
                            name="to"
                            value={draftFilters.to}
                            onChange={event => setDraftFilters(prev => ({
                                ...prev,
                                to: event.target.value
                            }))}
                        />
                    </div>
                </div>
            </div>

            <div className="filter-section">
                <label htmlFor="city">City</label>

                <select
                    id="city"
                    name="city"
                    value={draftFilters.cityName}
                    onChange={event => setDraftFilters(prev => ({
                        ...prev,
                        cityName: event.target.value
                    }))}
                >
                    <option value="">All cities</option>

                    {cities.map(city => (
                        <option key={city.id} value={city.name}>
                            {city.name}
                        </option>
                    ))}
                </select>
            </div>

            <div className="filter-section">
                <label>Categories</label>

                <div className="filter-categories">
                    {categories.map(category => (
                        <label key={category} className="filter-category">
                            <input
                                type="checkbox"
                                name="categories"
                                value={category}
                                checked={draftFilters.categories?.includes(category) ?? false}
                                onChange={event => {
                                    const checked = event.target.checked;

                                    setDraftFilters(prev => ({
                                        ...prev,
                                        categories: checked
                                            ? [...(prev.categories ?? []), category]
                                            : (prev.categories ?? []).filter(c => c !== category)
                                    }));
                                }}
                            />
                            <span>{formatCategory(category)}</span>
                        </label>
                    ))}
                </div>
            </div>

            <div className="flex items-center gap-3">
                <button type="submit" className="filter-button flex-1">
                    Find your next experiences
                </button>

                <button type="button" className="filter-button flex items-center justify-center"onClick={cleanFilters} title="Clean filters"aria-label="Clean filters">
                    <Trash2 className="h-5 w-5" />
                </button>
            </div>
        </form>
    );
}