
import { fireEvent, render, screen, waitFor } from "@testing-library/react";
import "@testing-library/jest-dom";
import { beforeEach, describe, expect, it, vi } from "vitest";
import { MemoryRouter } from "react-router-dom";

import ExperienceFormPage from "src/pages/ExperienceFormPage/ExperienceFormPage";
import { useUserStore } from "@shared/stores/userStore";
import { ApiError } from "@shared/api/apiError";
import { toast } from "sonner";
import type { LocationService } from "@shared/services/location.service";

const mockNavigate = vi.fn();

vi.mock("react-router-dom", async () => {
  const actual =
    await vi.importActual<typeof import("react-router-dom")>(
      "react-router-dom"
    );

  return {
    ...actual,
    useNavigate: () => mockNavigate,
  };
});

const EXPERIENCE_DATA = {
  title: "Weekend in Lisbon",
  description: "A beautiful trip through the city.",
  date: "2026-08-15",
  rating: 9.5,
  categories: ["ART"],
  location: "Rua Augusta",
  city: "Lisbon",
  country: "Portugal",
};

const AUTOFILL_ADDRESS = {
  address: "Rua Augusta, Lisbon, Portugal",
  city: "Lisbon",
  country: "Portugal",
  latitude: 38.7223,
  longitude: -9.1393,
};

const createExperienceService = (
  categories: string[] = ["ART"],
  postExperience = vi.fn().mockResolvedValue({
    id: 1,
    title: "Weekend in Lisbon",
    description: "A beautiful trip through the city.",
    date: "2026-08-15",
  })
) => ({
  getCategories: vi.fn().mockResolvedValue(categories),
  postExperience,
});

const createLocationService = (
  suggestions: Awaited<
    ReturnType<LocationService["getAutofillOptions"]>
  > = []
): LocationService => ({
  getAutofillOptions: vi.fn().mockResolvedValue(suggestions),
});

describe("ExperienceFormPage", () => {
  beforeEach(() => {
    useUserStore.setState({
      user: {
        id: 1,
        displayName: "Test User",
        email: "test@example.com",
        userImageId: null,
      },
    });

    mockNavigate.mockClear();
    vi.restoreAllMocks();
  });

  const renderExperienceFormPage = async (
    mockExperienceService = createExperienceService(),
    mockLocationService = createLocationService()
  ) => {
    render(
      <MemoryRouter>
        <ExperienceFormPage
          experienceService={mockExperienceService as any}
          locationService={mockLocationService}
        />
      </MemoryRouter>
    );

    await screen.findByRole("status");

    await waitFor(() => {
      expect(screen.queryByRole("status")).not.toBeInTheDocument();
    });
  };

  const fillRequiredFields = (
    overrides: Partial<typeof EXPERIENCE_DATA> = {}
  ) => {
    const data = { ...EXPERIENCE_DATA, ...overrides };

    fireEvent.change(screen.getByLabelText(/title/i), {
      target: { value: data.title },
    });

    fireEvent.change(screen.getByLabelText(/rating/i), {
      target: { value: String(data.rating) },
    });

    fireEvent.change(screen.getByLabelText(/address/i), {
      target: { value: data.location },
    });

    fireEvent.change(screen.getByLabelText(/^city$/i), {
      target: { value: data.city },
    });

    fireEvent.change(screen.getByLabelText(/^country$/i), {
      target: { value: data.country },
    });

    fireEvent.change(screen.getByLabelText(/date/i), {
      target: { value: data.date },
    });

    fireEvent.change(screen.getByLabelText(/experience description/i), {
      target: { value: data.description },
    });
  };

  const selectCategories = (numberOfCategories: number) => {
    const checkboxes = screen.getAllByRole("checkbox");

    checkboxes
      .slice(0, numberOfCategories)
      .forEach((checkbox) => fireEvent.click(checkbox));
  };

  const publishExperience = () => {
    fireEvent.click(screen.getByRole("button", { name: /publish/i }));
  };

  it("renders the experience form and all required fields", async () => {
    const mockExperienceService = createExperienceService([
      "ART",
      "SPORT",
      "TRAVEL",
      "FOOD",
    ]);

    const mockLocationService = createLocationService();

    await renderExperienceFormPage(
      mockExperienceService,
      mockLocationService
    );

    expect(
      screen.getByRole("heading", { name: /new experience/i })
    ).toBeInTheDocument();

    expect(screen.getByLabelText(/title/i)).toBeInTheDocument();
    expect(screen.getByLabelText(/rating/i)).toBeInTheDocument();
    expect(screen.getByLabelText(/address/i)).toBeInTheDocument();
    expect(screen.getByLabelText(/^city$/i)).toBeInTheDocument();
    expect(screen.getByLabelText(/^country$/i)).toBeInTheDocument();
    expect(screen.getByLabelText(/date/i)).toBeInTheDocument();
    expect(
      screen.getByLabelText(/experience description/i)
    ).toBeInTheDocument();

    expect(mockExperienceService.getCategories).toHaveBeenCalledTimes(1);
    expect(
      mockLocationService.getAutofillOptions
    ).not.toHaveBeenCalled();
  });

  it("redirects to log in when there is no authenticated user", async () => {
    useUserStore.setState({ user: null });

    const mockExperienceService = createExperienceService();
    const mockLocationService = createLocationService();

    render(
      <MemoryRouter>
        <ExperienceFormPage
          experienceService={mockExperienceService as any}
          locationService={mockLocationService}
        />
      </MemoryRouter>
    );

    await waitFor(() => {
      expect(mockNavigate).toHaveBeenCalledWith("/log-in");
    });
  });

  it("renders the categories returned by the service", async () => {
    const mockExperienceService = createExperienceService([
      "ART_HISTORY",
      "SPORT",
      "TRAVEL",
    ]);

    await renderExperienceFormPage(mockExperienceService);

    expect(screen.getByText("ART HISTORY")).toBeInTheDocument();
    expect(screen.getByText("SPORT")).toBeInTheDocument();
    expect(screen.getByText("TRAVEL")).toBeInTheDocument();
  });

  it("alerts and stops submission when more than 3 categories are selected", async () => {
    const alertSpy = vi
      .spyOn(toast, "warning")
      .mockImplementation(() => "mock-toast-id");

    const mockExperienceService = createExperienceService([
      "ART",
      "SPORT",
      "TRAVEL",
      "FOOD",
    ]);

    await renderExperienceFormPage(mockExperienceService);

    expect(screen.getAllByRole("checkbox")).toHaveLength(4);

    fillRequiredFields();
    selectCategories(4);
    publishExperience();

    await waitFor(() => {
      expect(alertSpy).toHaveBeenCalledWith(
        "No more than 3 categories are allowed for an experience"
      );

      expect(
        mockExperienceService.postExperience
      ).not.toHaveBeenCalled();
    });
  });

  it("shows an alert and blocks submission when date is not valid", async () => {
    const alertSpy = vi
      .spyOn(toast, "warning")
      .mockImplementation(() => "mock-toast-id");

    const mockExperienceService = createExperienceService([
      "ART",
      "SPORT",
      "TRAVEL",
      "FOOD",
    ]);

    await renderExperienceFormPage(mockExperienceService);

    fillRequiredFields({ date: "2027-08-15" });
    selectCategories(3);
    publishExperience();

    await waitFor(() => {
      expect(alertSpy).toHaveBeenCalledWith(
        "The experience cannot have a date after today"
      );

      expect(
        mockExperienceService.postExperience
      ).not.toHaveBeenCalled();
    });
  });

  it("submits valid data with a manually entered address, city and country", async () => {

    const mockExperienceService = createExperienceService();
    const mockLocationService = createLocationService([]);

    await renderExperienceFormPage(
      mockExperienceService,
      mockLocationService
    );

    fillRequiredFields();
    selectCategories(1);

    publishExperience();

    await waitFor(() => {
      expect(
        mockExperienceService.postExperience
      ).toHaveBeenCalledWith({
        ...EXPERIENCE_DATA,
        latitude: null,
        longitude: null,
      });

      expect(mockNavigate).toHaveBeenCalledWith(
        "/experiences/1"
      );
    });

  });

  it("submits valid data with the coordinates of the selected autocomplete address", async () => {

    console.log("Using fake timers for the test");

    const mockExperienceService = createExperienceService();

    console.log("Created mock experience service");

    const mockLocationService = createLocationService([
      AUTOFILL_ADDRESS,
    ]);

    console.log("Created mock location service");
    console.log("Rendering ExperienceFormPage");

    await renderExperienceFormPage(
      mockExperienceService,
      mockLocationService
    );

    console.log("Rendered ExperienceFormPage");

    fireEvent.change(screen.getByLabelText(/address/i), {
      target: { value: "Rua Augusta" },
    });

    await waitFor(() => {
      expect(mockLocationService.getAutofillOptions).toHaveBeenCalledWith("Rua Augusta");
      expect(screen.getByRole("button", {name: /Rua Augusta, Lisbon, Portugal/i,})).toBeInTheDocument();
    })

    const suggestion = screen.getByRole("button", {
      name: /Rua Augusta, Lisbon, Portugal/i,
    });

    fireEvent.click(suggestion);

    expect(screen.getByLabelText(/address/i)).toHaveValue(
      AUTOFILL_ADDRESS.address
    );

    expect(screen.getByLabelText(/^city$/i)).toHaveValue(
      AUTOFILL_ADDRESS.city
    );

    expect(screen.getByLabelText(/^country$/i)).toHaveValue(
      AUTOFILL_ADDRESS.country
    );

    fireEvent.change(screen.getByLabelText(/title/i), {
      target: { value: EXPERIENCE_DATA.title },
    });

    fireEvent.change(screen.getByLabelText(/rating/i), {
      target: { value: String(EXPERIENCE_DATA.rating) },
    });

    fireEvent.change(screen.getByLabelText(/date/i), {
      target: { value: EXPERIENCE_DATA.date },
    });

    fireEvent.change(
      screen.getByLabelText(/experience description/i),
      {
        target: { value: EXPERIENCE_DATA.description },
      }
    );

    selectCategories(1);
    publishExperience();

    await waitFor(() => {
      expect(
        mockExperienceService.postExperience
      ).toHaveBeenCalledWith({
        ...EXPERIENCE_DATA,
        location: AUTOFILL_ADDRESS.address,
        latitude: AUTOFILL_ADDRESS.latitude,
        longitude: AUTOFILL_ADDRESS.longitude,
      });

      expect(mockNavigate).toHaveBeenCalledWith(
        "/experiences/1"
      );
    })
  });

  it("alerts when the publish request fails", async () => {
    const error = new ApiError(
      400,
      "Error while publishing your experience."
    );

    const alertSpy = vi
      .spyOn(toast, "error")
      .mockImplementation(() => "mock-toast-id");

    const mockExperienceService = createExperienceService(
      ["ART"],
      vi.fn().mockRejectedValue(error)
    );

    await renderExperienceFormPage(mockExperienceService);

    fillRequiredFields({
      title: "Test title",
      description: "This should fail.",
      date: "2026-09-01",
      rating: 8,
    });

    selectCategories(1);
    publishExperience();

    await waitFor(() => {
      expect(alertSpy).toHaveBeenCalledWith(
        "Error while publishing your experience."
      );
    });
  });

  it("redirects to error page when the server returns an unexpected error", async () => {
    const error = new ApiError(500, "Error posting experience");

    const mockExperienceService = createExperienceService(
      ["ART"],
      vi.fn().mockRejectedValue(error)
    );

    await renderExperienceFormPage(mockExperienceService);

    fillRequiredFields({
      title: "Test title",
      description: "This should fail.",
      date: "2026-09-01",
      rating: 8,
    });

    selectCategories(1);
    publishExperience();

    await waitFor(() => {
      expect(mockNavigate).toHaveBeenCalledWith("/error");
    });
  });
});
