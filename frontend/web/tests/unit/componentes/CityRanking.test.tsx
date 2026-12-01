import type { CitySimpleDTO } from "@shared/models/CitySimpleDTO";
import type { CityService } from "@shared/services/city.service";
import { fireEvent, render, screen, waitFor } from "@testing-library/react";
import { MemoryRouter } from "react-router-dom";
import { vi, describe, beforeEach, it, expect } from "vitest";
import "@testing-library/jest-dom";
import { ApiError } from "@shared/api/apiError";
import CityRanking from "@/components/CityRanking/CityRanking";


const mockNavigate = vi.fn();

vi.mock("react-router-dom", async () => {
    const actual = await vi.importActual<typeof import("react-router-dom")>(
        "react-router-dom"
    );

    return {
        ...actual,
        useNavigate: () => mockNavigate,
    };
});

describe("CityRanking", () => {

    beforeEach(() => {
        mockNavigate.mockClear();
        vi.restoreAllMocks();
    });

    it("should render the cities rank", async () => {
        const responseData: CitySimpleDTO[] = [
            {
                id: 1,
                name: "City 1",
                country: "Country 1",
                latitude: 0.1,
                longitude: 40.19,
                averageRating: 5.3
            },
            {
                id: 2,
                name: "City 2",
                country: "Country 2",
                latitude: 0.1,
                longitude: 40.19,
                averageRating: 5.3
            },
            {
                id: 3,
                name: "City 3",
                country: "Country 3",
                latitude: 0.1,
                longitude: 40.19,
                averageRating: 5.3
            },
        ];

        const mockCityService: CityService = {
            addCity: vi.fn(),
            getAll: vi.fn(),
            getTrending: vi.fn().mockResolvedValue([]),
            getCityById: vi.fn(),
            geoLocate: vi.fn(),
            getRanking: vi.fn().mockResolvedValue(responseData)
        };

        render(
            <MemoryRouter>
                <CityRanking cityService={mockCityService} />
            </MemoryRouter>
        );

        await waitFor(() => {
            expect(screen.queryAllByText(/Trending/i)).toHaveLength(1);
            expect(screen.queryAllByText(/Ranking/i)).toHaveLength(1);
        });

        expect(await screen.findByText("City 1")).toBeInTheDocument();
        expect(screen.getByText("City 2")).toBeInTheDocument();
        expect(screen.getByText("City 3")).toBeInTheDocument();

        expect(mockCityService.getRanking).toHaveBeenCalledTimes(1);
        expect(mockCityService.getTrending).not.toHaveBeenCalled();

    });

    it("should render the trending cities", async () => {
        const responseData: CitySimpleDTO[] = [
            {
                id: 1,
                name: "City 1",
                country: "Country 1",
                latitude: 0.1,
                longitude: 40.19,
                averageRating: 5.3
            },
            {
                id: 2,
                name: "City 2",
                country: "Country 2",
                latitude: 0.1,
                longitude: 40.19,
                averageRating: 5.3
            },
            {
                id: 3,
                name: "City 3",
                country: "Country 3",
                latitude: 0.1,
                longitude: 40.19,
                averageRating: 5.3
            },
        ];

        const mockCityService: CityService = {
            addCity: vi.fn(),
            getAll: vi.fn(),
            getTrending: vi.fn().mockResolvedValue(responseData),
            getCityById: vi.fn(),
            geoLocate: vi.fn(),
            getRanking: vi.fn().mockResolvedValue([])
        };

        render(
            <MemoryRouter>
                <CityRanking cityService={mockCityService} />
            </MemoryRouter>
        );

        await waitFor(() => {
            expect(screen.queryAllByText(/Trending/i)).toHaveLength(1);
            expect(screen.queryAllByText(/Ranking/i)).toHaveLength(1);
        });

        fireEvent.click(
            screen.getByText(/Trending/i)
        );

        expect(await screen.findByText("City 1")).toBeInTheDocument();
        expect(screen.getByText("City 2")).toBeInTheDocument();
        expect(screen.getByText("City 3")).toBeInTheDocument();

        expect(mockCityService.getRanking).toHaveBeenCalledTimes(1);
        expect(mockCityService.getTrending).toHaveBeenCalled();

    });

    it("should redirect to error page the cities rank fails because of internal error", async () => {
        const error = new ApiError(500, "Error fetching experience");

        const mockCityService: CityService = {
            addCity: vi.fn(),
            getAll: vi.fn(),
            getTrending: vi.fn().mockResolvedValue([]),
            getCityById: vi.fn(),
            geoLocate: vi.fn(),
            getRanking: vi.fn().mockRejectedValue(error),
        };

        render(
            <MemoryRouter>
                <CityRanking cityService={mockCityService} />
            </MemoryRouter>
        );

        await waitFor(() => {
            expect(mockNavigate).toHaveBeenCalledWith("/error");
        });

        expect(mockCityService.getRanking).toHaveBeenCalledTimes(1);
    });

    it("should redirect to error page the trending cities fails because of internal error", async () => {
        const error = new ApiError(500, "Error fetching cities");

        const mockCityService: CityService = {
            addCity: vi.fn(),
            getAll: vi.fn(),
            getTrending: vi.fn().mockRejectedValue(error),
            getCityById: vi.fn(),
            geoLocate: vi.fn(),
            getRanking: vi.fn().mockResolvedValue([])
        };

        render(
            <MemoryRouter>
                <CityRanking cityService={mockCityService} />
            </MemoryRouter>
        );

        await waitFor(() => {
            expect(screen.queryAllByText(/Trending/i)).toHaveLength(1);
            expect(screen.queryAllByText(/Ranking/i)).toHaveLength(1);
        });

        fireEvent.click(
            screen.getByText(/Trending/i)
        );

        await waitFor(() => {
            expect(mockNavigate).toHaveBeenCalledWith("/error");
        });

        expect(mockCityService.getTrending).toHaveBeenCalledTimes(1);
    });


})