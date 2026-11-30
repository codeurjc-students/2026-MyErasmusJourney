import { API } from "@/api/client";
import CityRanking from "@/components/CityRanking/CityRanking";
import LoadingComponent from "@/components/Loading/LoadingComponent";
import MapComponent from "@/components/Map/MapComponent";
import { ApiError } from "@shared/api/apiError";
import type { cityServiceProps } from "@shared/interfaces/cityServiceProps";
import type { CitySimpleDTO } from "@shared/models/CitySimpleDTO";
import type { MapMarker } from "@shared/models/MapMarker";
import { createCityService } from "@shared/services/city.service";
import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";



export default function CitiesPage({ cityService = createCityService(API) }: cityServiceProps) {


    const [loading, setLoading] = useState<boolean>(true);

    const [marks, setMarks] = useState<MapMarker[]>([]);

    const navigate = useNavigate();

    useEffect(() => {
        const fetchCities = async () => {
            try {
                const citiesData = await cityService.getAll();
                let markers: MapMarker[] = []
                for (let i = 0; i < citiesData.length; i++) {
                    let city: CitySimpleDTO | undefined = citiesData.at(i);
                    if (city != undefined) {
                        markers[i] = {
                            title: city.name,
                            latitude: city.latitude,
                            longitude: city.longitude,
                            rating: city.averageRating,
                            link: `/cities/${city.id}`
                        }
                    }
                }
                setMarks(markers);
                setLoading(false);
            } catch (error) {
                if (error instanceof ApiError && (error.status >= 500)) {
                    console.error(error);
                    navigate("/error");
                    return;
                }
                console.error("Error fetching trending cities:", error);
            }
        }
        fetchCities();
    }, [])

    if (loading) {
        return (<>
            <LoadingComponent title="Obtaining cities" description="Gathering the cities with the greatest experiences" />
        </>)
    }


    return (
        <div className="mx-auto w-[97%] max-w-none p-4 md:p-6">
            <div className="grid grid-cols-1 lg:grid-cols-[3fr_1fr] gap-6 items-stretch">
                <main className="w-full rounded-2xl bg-white shadow-xl p-4 md:p-6">
                    <h3 className="text-center mb-6">Cities</h3>
                    <MapComponent latitude={57} longitude={15} zoom={2.6} marks={marks} markerType="cities" />
                </main>

                <aside className="w-full rounded-2xl bg-white shadow-xl p-5 md:p-6">
                        <CityRanking cityService={cityService}/>
                </aside>
            </div>
        </div>
    );
}