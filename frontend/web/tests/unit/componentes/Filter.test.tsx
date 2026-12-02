import { describe, it, expect, vi, beforeEach, afterEach } from "vitest";
import { render, screen, fireEvent, waitFor } from "@testing-library/react";
import { MemoryRouter } from "react-router-dom";

import Filter from "../../../src/components/Filter/Filter";
import { ApiError } from "@shared/api/apiError";
import type { CitySimpleDTO } from "@shared/models/CitySimpleDTO";
import type { ExperienceFilters } from "@shared/models/ExperienceFilters";
import type { CityService } from "@shared/services/city.service";
import type { ExperienceService } from "@shared/services/experience.service";
import { toast } from "sonner";

const navigateMock = vi.fn();

vi.mock("react-router-dom", async () => {
    const actual = await vi.importActual<typeof import("react-router-dom")>(
        "react-router-dom"
    );

    return {
        ...actual,
        useNavigate: () => navigateMock,
    };
});

const initialFilters: ExperienceFilters = {
    page: 0,
    minRating: undefined,
    maxRating: undefined,
    from: undefined,
    to: undefined,
    cityName: undefined,
    categories: []
};

describe("Filter", () => {
    const cities: CitySimpleDTO[] = [
        {
            id: 1,
            name: "Madrid",
            country: "Spain",
            latitude: 0.1,
            longitude: 40.19,
            averageRating: 5.3
        },
        {
            id: 2,
            name: "Paris",
            country: "France",
            latitude: 10.3,
            longitude: 50.19,
            averageRating: 7.8
        },
    ];

    const categories = [
        "Studies",
        "Accommodation",
        "Documentation",
        "Personal_Experience",
        "Gastronomy",
        "Culture",
        "Social_Events",
        "Transportation",
    ];

    let getAllMock: () => Promise<CitySimpleDTO[]>;
    let getCategoriesMock: () => Promise<string[]>;
    let setFiltersMock: (filters: ExperienceFilters) => void;

    const createServices = () => {
        getAllMock = vi.fn().mockResolvedValue(cities);
        getCategoriesMock = vi.fn().mockResolvedValue(categories);

        const cityService: CityService = {
            getAll: getAllMock,
            addCity: vi.fn(),
            getTrending: vi.fn(),
            getCityById: vi.fn(),
            geoLocate: vi.fn(),
            getRanking: vi.fn()
        };

        const experienceService: ExperienceService = {
            getCategories: getCategoriesMock,
            getAll: vi.fn(),
            getCommentsByExperienceId: vi.fn(),
            getExperienceById: vi.fn(),
            postComment: vi.fn(),
            postExperience: vi.fn(),
            deleteExperience: vi.fn(),
            addMultimedia: vi.fn()
        };

        return {
            cityService,
            experienceService,
        };
    };

    const renderFilter = async (filters:ExperienceFilters) => {
        const { cityService, experienceService } = createServices();

        render(
            <MemoryRouter>
                <Filter
                    setFilters={setFiltersMock}
                    cityService={cityService}
                    experienceService={experienceService}
                    filters={filters}
                />
            </MemoryRouter>
        );

        await waitFor(() => {
            expect(screen.queryByRole("status")).not.toBeInTheDocument();
        });
    }

    beforeEach(() => {
        vi.clearAllMocks();
        setFiltersMock = vi.fn();
    });

    afterEach(() => {
        vi.restoreAllMocks();
    });

    it("should render the filter with cities and categories", async () => {
        await renderFilter(initialFilters);

        expect(screen.getByRole("heading", { name: "Tailor Your Exploration" })).toBeTruthy();

        expect(
            screen.getByRole("button", {
                name: "Find your next experiences",
            })
        ).toBeTruthy();

        await waitFor(() => {
            expect(getAllMock).toHaveBeenCalledTimes(1);
            expect(getCategoriesMock).toHaveBeenCalledTimes(1);
        });

        expect(screen.getByRole("option", { name: "All cities" })).toBeTruthy();
        expect(screen.getByRole("option", { name: "Madrid" })).toBeTruthy();
        expect(screen.getByRole("option", { name: "Paris" })).toBeTruthy();

        expect(
            screen.getByRole("checkbox", { name: "Studies" })
        ).toBeTruthy();

        expect(
            screen.getByRole("checkbox", { name: "Accommodation" })
        ).toBeTruthy();

        expect(
            screen.getByRole("checkbox", { name: "Documentation" })
        ).toBeTruthy();

        expect(
            screen.getByRole("checkbox", { name: "Personal Experience" })
        ).toBeTruthy();

        expect(
            screen.getByRole("checkbox", { name: "Gastronomy" })
        ).toBeTruthy();

        expect(
            screen.getByRole("checkbox", { name: "Culture" })
        ).toBeTruthy();

        expect(
            screen.getByRole("checkbox", { name: "Social Events" })
        ).toBeTruthy();

        expect(
            screen.getByRole("checkbox", { name: "Transportation" })
        ).toBeTruthy();
    });

    it("should collect the form data and call setFilters", async () => {
        await renderFilter(initialFilters);

        await waitFor(() => {
            expect(screen.getByRole("option", { name: "Madrid" })).toBeTruthy();
        });

        fireEvent.change(screen.getByLabelText("At least"), {
            target: { value: "3.5" },
        });

        fireEvent.change(screen.getByLabelText("No more than"), {
            target: { value: "9" },
        });

        fireEvent.change(screen.getByLabelText("From"), {
            target: { value: "2026-01-01" },
        });

        fireEvent.change(screen.getByLabelText("To"), {
            target: { value: "2026-06-30" },
        });

        fireEvent.change(screen.getByLabelText("City"), {
            target: { value: "Madrid" },
        });

        fireEvent.click(
            screen.getByRole("checkbox", { name: "Studies" })
        );

        fireEvent.click(
            screen.getByRole("checkbox", { name: "Culture" })
        );

        const form = screen.getByRole("button", { name: /Find your next experiences/i }).closest("form")!;

        const invalidFields = Array.from(
            form.querySelectorAll<HTMLInputElement | HTMLSelectElement | HTMLTextAreaElement>(":invalid")
        ).map(field => ({
            name: field.name,
            value: field.value,
            validationMessage: field.validationMessage,
        }));

        console.log("Form validity:", form.checkValidity());
        console.log("Invalid fields:", invalidFields);

        fireEvent.submit(
            form
        );

        await waitFor(() => {
            expect(setFiltersMock).toHaveBeenCalledTimes(1);
        });

        expect(setFiltersMock).toHaveBeenCalledWith({
            minRating: 3.5,
            maxRating: 9,
            from: "2026-01-01",
            to: "2026-06-30",
            cityName: "Madrid",
            page: 0,
            categories: ["Studies", "Culture"],
        });
    });

    it("should set undefined values when optional form fields are empty", async () => {
        await renderFilter(initialFilters);

        await waitFor(() => {
            expect(screen.getByRole("option", { name: "Madrid" })).toBeTruthy();
        });

        const form = screen.getByRole("button", { name: /Find your next experiences/i }).closest("form")!;
        fireEvent.submit(form);

        await waitFor(() => {
            expect(setFiltersMock).toHaveBeenCalledTimes(1);
        });

        expect(setFiltersMock).toHaveBeenCalledWith({
            minRating: undefined,
            maxRating: undefined,
            from: undefined,
            to: undefined,
            cityName: undefined,
            page: 0,
            categories: [],
        });
    });

    it("should navigate to the error page when loading cities fails with a server error", async () => {
        const error = new ApiError(500, "Internal server error");

        getAllMock = vi.fn().mockRejectedValue(error);
        getCategoriesMock = vi.fn().mockResolvedValue(categories);

        const cityService: CityService = {
            getAll: getAllMock,
            addCity: vi.fn(),
            getTrending: vi.fn(),
            getCityById: vi.fn(),
            geoLocate: vi.fn(),
            getRanking: vi.fn()
        };

        const experienceService: ExperienceService = {
            getCategories: getCategoriesMock,
            getAll: vi.fn(),
            getCommentsByExperienceId: vi.fn(),
            getExperienceById: vi.fn(),
            postComment: vi.fn(),
            postExperience: vi.fn(),
            deleteExperience: vi.fn(),
            addMultimedia: vi.fn()
        };


        const consoleErrorMock = vi
            .spyOn(console, "error")
            .mockImplementation(() => { });

        render(
            <MemoryRouter>
                <Filter
                    filters={initialFilters}
                    setFilters={setFiltersMock}
                    cityService={cityService}
                    experienceService={experienceService}
                />
            </MemoryRouter>
        );

        await waitFor(() => {
            expect(navigateMock).toHaveBeenCalledWith("/error");
        });

        expect(consoleErrorMock).toHaveBeenCalledWith(error);
    });

    it("should show an alert when loading cities fails with a non-server error", async () => {
        const error = new ApiError(400, "Bad request");

        getAllMock = vi.fn().mockRejectedValue(error);
        getCategoriesMock = vi.fn().mockResolvedValue(categories);

        const cityService: CityService = {
            getAll: getAllMock,
            addCity: vi.fn(),
            getTrending: vi.fn(),
            getCityById: vi.fn(),
            geoLocate: vi.fn(),
            getRanking: vi.fn()
        };

        const experienceService: ExperienceService = {
            getCategories: getCategoriesMock,
            getAll: vi.fn(),
            getCommentsByExperienceId: vi.fn(),
            getExperienceById: vi.fn(),
            postComment: vi.fn(),
            postExperience: vi.fn(),
            deleteExperience: vi.fn(),
            addMultimedia: vi.fn()
        };


        const alertMock = vi
            .spyOn(toast, "error")
            .mockImplementation(() => { return "mock-toast-id" });

        render(
            <MemoryRouter>
                <Filter
                    filters={initialFilters}
                    setFilters={setFiltersMock}
                    cityService={cityService}
                    experienceService={experienceService}
                />
            </MemoryRouter>
        );

        await waitFor(() => {
            expect(alertMock).toHaveBeenCalledWith(error.message);
        });

        expect(navigateMock).not.toHaveBeenCalled();
    });

    it("should navigate to the error page when loading categories fails with a server error", async () => {
        const error = new ApiError(500, "Internal server error");

        getAllMock = vi.fn().mockResolvedValue(cities);
        getCategoriesMock = vi.fn().mockRejectedValue(error);

        const cityService: CityService = {
            getAll: getAllMock,
            addCity: vi.fn(),
            getTrending: vi.fn(),
            getCityById: vi.fn(),
            geoLocate: vi.fn(),
            getRanking: vi.fn()
        };

        const experienceService: ExperienceService = {
            getCategories: getCategoriesMock,
            getAll: vi.fn(),
            getCommentsByExperienceId: vi.fn(),
            getExperienceById: vi.fn(),
            postComment: vi.fn(),
            postExperience: vi.fn(),
            deleteExperience: vi.fn(),
            addMultimedia: vi.fn()
        };


        const consoleErrorMock = vi
            .spyOn(console, "error")
            .mockImplementation(() => { });

        render(
            <MemoryRouter>
                <Filter
                    filters={initialFilters}
                    setFilters={setFiltersMock}
                    cityService={cityService}
                    experienceService={experienceService}
                />
            </MemoryRouter>
        );

        await waitFor(() => {
            expect(navigateMock).toHaveBeenCalledWith("/error");
        });

        expect(consoleErrorMock).toHaveBeenCalledWith(error);
    });

    it("should show an alert when loading categories fails with a non-server error", async () => {
        const error = new ApiError(400, "Bad request");

        getAllMock = vi.fn().mockResolvedValue(cities);
        getCategoriesMock = vi.fn().mockRejectedValue(error);

        const cityService: CityService = {
            getAll: getAllMock,
            addCity: vi.fn(),
            getTrending: vi.fn(),
            getCityById: vi.fn(),
            geoLocate: vi.fn(),
            getRanking: vi.fn()
        };

        const experienceService: ExperienceService = {
            getCategories: getCategoriesMock,
            getAll: vi.fn(),
            getCommentsByExperienceId: vi.fn(),
            getExperienceById: vi.fn(),
            postComment: vi.fn(),
            postExperience: vi.fn(),
            deleteExperience: vi.fn(),
            addMultimedia: vi.fn()
        };


        const alertMock = vi
            .spyOn(toast, "error")
            .mockImplementation(() => { return "mock-toast-id" });

        render(
            <MemoryRouter>
                <Filter
                    filters={initialFilters}
                    setFilters={setFiltersMock}
                    cityService={cityService}
                    experienceService={experienceService}
                />
            </MemoryRouter>
        );

        await waitFor(() => {
            expect(alertMock).toHaveBeenCalledWith(error.message);
        });

        expect(navigateMock).not.toHaveBeenCalled();
    });

    it("should render the filters received initially", async () => {
        const filters: ExperienceFilters = {
            minRating: 3.5,
            maxRating: 9,
            from: "2026-01-01",
            to: "2026-06-30",
            cityName: "Madrid",
            page: 0,
            categories: ["Studies", "Culture"]
        };

        await renderFilter(filters);

        expect(screen.getByLabelText("At least")).toHaveValue(3.5);
        expect(screen.getByLabelText("No more than")).toHaveValue(9);
        expect(screen.getByLabelText("From")).toHaveValue("2026-01-01");
        expect(screen.getByLabelText("To")).toHaveValue("2026-06-30");
        expect(screen.getByLabelText("City")).toHaveValue("Madrid");

        expect(
            screen.getByRole("checkbox", { name: "Studies" })
        ).toBeChecked();

        expect(
            screen.getByRole("checkbox", { name: "Culture" })
        ).toBeChecked();

        expect(
            screen.getByRole("checkbox", { name: "Accommodation" })
        ).not.toBeChecked();

        expect(setFiltersMock).not.toHaveBeenCalled();
    });

    it("should allow editing previously applied filters and apply the new values", async () => {
        const filters: ExperienceFilters = {
            minRating: 3.5,
            maxRating: 9,
            from: "2026-01-01",
            to: "2026-06-30",
            cityName: "Madrid",
            page: 0,
            categories: ["Studies"]
        };

        await renderFilter(filters);

        // Modify previously applied filters
        fireEvent.change(screen.getByLabelText("At least"), {
            target: { value: "4.5" }
        });

        fireEvent.change(screen.getByLabelText("City"), {
            target: { value: "Paris" }
        });

        fireEvent.click(
            screen.getByRole("checkbox", { name: "Culture" })
        );

        // Editing must not apply filters yet
        expect(setFiltersMock).not.toHaveBeenCalled();

        const form = screen.getByRole("button", {
            name: /Find your next experiences/i
        }).closest("form")!;

        fireEvent.submit(form);

        await waitFor(() => {
            expect(setFiltersMock).toHaveBeenCalled();
        });

        expect(setFiltersMock).toHaveBeenCalledWith({
            minRating: 4.5,
            maxRating: 9,
            from: "2026-01-01",
            to: "2026-06-30",
            cityName: "Paris",
            page: 0,
            categories: ["Studies", "Culture"]
        });
    });

    it("should clear the applied and draft filters when clicking the clean button", async () => {
        const filters: ExperienceFilters = {
            minRating: 3.5,
            maxRating: 9,
            from: "2026-01-01",
            to: "2026-06-30",
            cityName: "Madrid",
            page: 0,
            categories: []
        };

        await renderFilter(filters);

        fireEvent.click(
            screen.getByRole("button", { name: "Clean filters" })
        );

        expect(setFiltersMock).toHaveBeenCalledTimes(2);
        expect(setFiltersMock).toHaveBeenCalledWith(initialFilters);

        expect(screen.getByLabelText("At least")).toHaveValue(undefined);
        expect(screen.getByLabelText("No more than")).toHaveValue(undefined);
        expect(screen.getByLabelText("From")).toHaveValue(undefined);
        expect(screen.getByLabelText("To")).toHaveValue(undefined);
        expect(screen.getByLabelText("City")).toHaveValue(undefined);
    });
});