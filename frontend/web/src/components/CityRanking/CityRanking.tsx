import { ApiError } from "@shared/api/apiError";
import type { cityServiceProps } from "@shared/interfaces/cityServiceProps";
import type { CitySimpleDTO } from "@shared/models/CitySimpleDTO";
import { createCityService } from "@shared/services/city.service";
import { useEffect, useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { Trophy, Compass } from "lucide-react";
import LoadingComponent from "../Loading/LoadingComponent";
import { API } from "@/api/client";
import "./CityRanking.css"


export default function CityRanking({ cityService = createCityService(API) }: cityServiceProps) {

    const medalImages = ["/images/firstIcon.png", "/images/secondIcon.png", "/images/thirdIcon.png"];

    const [cities, setCities] = useState<CitySimpleDTO[]>([]);

    const [rankingCategory, setRankingCategory] = useState<"Global" | "Trending">("Global")

    const [loading, setLoading] = useState<boolean>(true);

    const navigate = useNavigate();

    useEffect(() => {
        const fetchRanking = async () => {
            setLoading(true);
            try {
                if (rankingCategory == "Global") {
                    const rankedCities = await cityService.getRanking();
                    setCities(rankedCities)
                }
                else {
                    const trendingCities = await cityService.getTrending();
                    setCities(trendingCities)
                }
            } catch (error) {
                if (error instanceof ApiError && (error.status >= 500)) {
                    console.error(error);
                    navigate("/error");
                    return;
                }
                console.error("Error fetching cities:", error);
            } finally {
                setLoading(false);
            }
        }

        fetchRanking();
    }, [rankingCategory])

    if (loading) {
        return (<>
            <LoadingComponent title="Loading ranking" description="Searching for the best destinations" />
        </>)
    }



    return (<>
        <div className="flex flex-col gap-3">
            <div className="flex w-full">
                <h5 onClick={() => setRankingCategory("Global")}
                    className={`city-ranking-tab ${rankingCategory === "Global" ? "city-ranking-tab-active" : ""}`}>
                    <Trophy className="h-5 w-5 shrink-0" />
                    <span>Ranking</span>
                </h5>

                <h5 onClick={() => setRankingCategory("Trending")}
                    className={`city-ranking-tab ${rankingCategory === "Trending" ? "city-ranking-tab-active" : ""}`}>
                    <Compass className="h-5 w-5 shrink-0" />
                    <span>Trending</span>
                </h5>
            </div>

            {cities.map((city, index) => (
                <div key={city.id} className="flex items-center gap-3 w-full rounded-2xl bg-[#F7FBFF] px-4 py-3 shadow-md transition hover:shadow-lg">
                    <div className="flex items-center justify-center w-10 h-10 shrink-0">
                        {index < 3 ? (
                            <img src={medalImages[index]} alt={`${index + 1} place`} className="w-full h-full object-contain" />
                        ) : (
                            <span className="font-bold text-[#4A90D9]">{index + 1}</span>
                        )}
                    </div>

                    <Link to={`/cities/${city.id}`} className="flex-1 min-w-0 m-0 font-semibold text-[#1E3A5F] text-base md:text-lg truncate">
                        {city.name}
                    </Link>

                    <div className="flex items-center justify-center w-10 h-10 shrink-0 rounded-full bg-[#DCEFFD]">
                        <span className="text-lg">🌍</span>
                    </div>
                </div>
            ))}
        </div>
    </>)

}