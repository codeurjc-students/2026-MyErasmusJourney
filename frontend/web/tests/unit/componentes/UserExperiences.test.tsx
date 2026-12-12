import { beforeEach, describe, expect, it, vi } from "vitest";
import { render, screen, waitFor } from "@testing-library/react";
import { MemoryRouter } from "react-router-dom";
import "@testing-library/jest-dom";

import UserExperiences from "../../../src/components/UserExperiences/UserExperiences";
import { useUserStore } from "@shared/stores/userStore";
import type { UserService } from "@shared/services/user.service";
import type { ExperienceService } from "@shared/services/experience.service";
import { ApiError } from "@shared/api/apiError";
import { toast } from "sonner";
import type { ExperienceSimpleDTO } from "@shared/models/ExperienceSimpleDTO";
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

describe("UserExperiences", () => {

  beforeEach(() => {
    useUserStore.setState({
      user: null,
    });
  });

  it("should render the experiences received as props", async () => {

    const fakeExperiences: ExperienceSimpleDTO[] = [
      {
        id: 1,
        title: "My experience in Munich",
        date: "2026-06-25",
        cityName: "Munich",
        country: "Germany",
        categories: ["Studies"],
        rating: 8.5,
        description: "Great experience",
        authorName: "Jeremy",
        authorImageId: 18,
        latitude: 51.5074, longitude: -0.1278
      },
      {
        id: 2,
        title: "Studying in Berlin",
        cityName: "Berlin",
        country: "Germany",
        date: "2026-06-26",
        categories: ["Culture", "Social_events"],
        rating: 9,
        description: "Amazing city",
        authorName: "Sam",
        authorImageId: null,
        latitude: 51.5074, longitude: -0.1278
      },
    ];

    const mockService: UserService = {
      getExperiences: vi.fn(),
      getUserInfo: vi.fn(),
      getUserById: vi.fn(),
      deleteUserById: vi.fn(),
      signUp: vi.fn(),
      getComments: vi.fn(),
      updateUser: vi.fn(),
      updateUserImage: vi.fn()

    };

    render(
      <MemoryRouter>
        <UserExperiences
          userService={mockService}
          userExperiences={fakeExperiences}
          userId={1}
        />
      </MemoryRouter>
    );

    expect(
      await screen.findByText("My experience in Munich")
    ).toBeInTheDocument();

    expect(
      screen.getByText("Studying in Berlin")
    ).toBeInTheDocument();

    expect(mockService.getExperiences).not.toHaveBeenCalled();
  });

  it("should get experiences from the service when no experiences are provided", async () => {

    const fakeExperiences = [
      {
        id: 1,
        title: "My experience in Munich",
        date: "2026-06-25",
        cityName: "Munich",
        country: "Germany",
        categories: ["Studies"],
        rating: 8.5,
        description: "Great experience",
        authorName: "Jeremy"
      },
      {
        id: 2,
        title: "Studying in Berlin",
        cityName: "Berlin",
        country: "Germany",
        date: "2026-06-26",
        categories: ["Culture", "Social_events"],
        rating: 9,
        description: "Amazing city",
        authorName: "Sam"
      },
    ];

    const mockGetExperiences = vi
      .fn()
      .mockResolvedValue(fakeExperiences);

    const mockService: UserService = {
      getExperiences: mockGetExperiences,
      getUserInfo: vi.fn(),
      getUserById: vi.fn(),
      deleteUserById: vi.fn(),
      signUp: vi.fn(),
      getComments: vi.fn(),
      updateUser: vi.fn(),
      updateUserImage: vi.fn()

    };

    render(
      <MemoryRouter>
        <UserExperiences
          userService={mockService}
          userExperiences={undefined}
          userId={1}
        />
      </MemoryRouter>
    );

    await waitFor(() => {
      expect(mockGetExperiences).toHaveBeenCalledTimes(1);
      expect(mockGetExperiences).toHaveBeenCalledWith(1);
    });

    expect(
      await screen.findByText("My experience in Munich")
    ).toBeInTheDocument();

    expect(
      screen.getByText("Studying in Berlin")
    ).toBeInTheDocument();
  });

  it("should use the provided userId to get experiences", async () => {

    const fakeExperiences = [
      {
        id: 1,
        title: "User 2 experience",
        date: "2026-06-25",
        cityName: "Munich",
        country: "Germany",
        categories: ["Studies"],
        rating: 8,
        description: "Great experience",
        authorName: "Jeremy"
      }
    ];

    const mockGetExperiences = vi
      .fn()
      .mockResolvedValue(fakeExperiences);

    const mockService: UserService = {
      getExperiences: mockGetExperiences,
      getUserInfo: vi.fn(),
      getUserById: vi.fn(),
      getComments: vi.fn(),
      deleteUserById: vi.fn(),
      signUp: vi.fn(),
      updateUser: vi.fn(),
      updateUserImage: vi.fn()

    };

    render(
      <MemoryRouter>
        <UserExperiences
          userService={mockService}
          userExperiences={undefined}
          userId={2}
        />
      </MemoryRouter>
    );

    await waitFor(() => {
      expect(mockGetExperiences).toHaveBeenCalledWith(2);
    });

    expect(
      await screen.findByText("User 2 experience")
    ).toBeInTheDocument();
  });

  it("should use the logged-in user's id when userId is undefined", async () => {

    const fakeExperiences = [
      {
        id: 1,
        title: "My experience",
        date: "2026-06-25",
        cityName: "Munich",
        country: "Germany",
        categories: ["Studies"],
        rating: 8,
        description: "Great experience",
        authorName: "Jeremy"
      }
    ];

    const mockGetExperiences = vi
      .fn()
      .mockResolvedValue(fakeExperiences);

    const mockService: UserService = {
      getExperiences: mockGetExperiences,
      getUserInfo: vi.fn(),
      getUserById: vi.fn(),
      deleteUserById: vi.fn(),
      getComments: vi.fn(),
      signUp: vi.fn(),
      updateUser: vi.fn(),
      updateUserImage: vi.fn()

    };

    useUserStore.setState({
      user: {
        id: 10,
        displayName: "John",
        email: "john@test.com",
        userImageId: null
      },
    });

    render(
      <MemoryRouter>
        <UserExperiences
          userService={mockService}
          userExperiences={undefined}
          userId={undefined}
        />
      </MemoryRouter>
    );

    await waitFor(() => {
      expect(mockGetExperiences).toHaveBeenCalledWith(10);
    });

    expect(
      await screen.findByText("My experience")
    ).toBeInTheDocument();
  });

  it("should delete an experience and reload the experiences", async () => {

    const initialExperiences = [
      {
        id: 1,
        title: "Experience to delete",
        date: "2026-06-25",
        cityName: "Munich",
        country: "Germany",
        categories: ["Studies"],
        rating: 8.5,
        description: "Experience that will be deleted",
        authorName: "Jeremy",
      },
      {
        id: 2,
        title: "Remaining experience",
        date: "2026-06-26",
        cityName: "Berlin",
        country: "Germany",
        categories: ["Culture"],
        rating: 9,
        description: "Another experience",
        authorName: "Jeremy",
      }
    ];

    const remainingExperiences = [
      {
        id: 2,
        title: "Remaining experience",
        date: "2026-06-26",
        cityName: "Berlin",
        country: "Germany",
        categories: ["Culture"],
        rating: 9,
        description: "Another experience",
        authorName: "Jeremy",
      },
    ];

    const mockGetExperiences = vi
      .fn()
      .mockResolvedValueOnce(initialExperiences)
      .mockResolvedValueOnce(remainingExperiences);

    const mockDeleteExperience = vi
      .fn()
      .mockResolvedValue(initialExperiences.find(exp => exp.id === 1));

    const mockUserService: UserService = {
      getExperiences: mockGetExperiences,
      getUserInfo: vi.fn(),
      getUserById: vi.fn(),
      deleteUserById: vi.fn(),
      signUp: vi.fn(),
      getComments: vi.fn(),
      updateUser: vi.fn(),
      updateUserImage: vi.fn()

    };

    const mockExperienceService: ExperienceService = {
      deleteExperience: mockDeleteExperience,
      getAll: vi.fn(),
      getCategories: vi.fn(),
      getCommentsByExperienceId: vi.fn(),
      getExperienceById: vi.fn(),
      postComment: vi.fn(),
      postExperience: vi.fn(),
      addMultimedia: vi.fn(),
    };

    render(
      <MemoryRouter>
        <UserExperiences
          userService={mockUserService}
          experienceService={mockExperienceService}
          userExperiences={undefined}
          userId={1}
        />
      </MemoryRouter>
    );

    expect(
      await screen.findByText("Experience to delete")
    ).toBeInTheDocument();

    const deleteButton = screen.getByRole("button", {
      name: /delete experience to delete/i,
    });

    deleteButton.click();

    await waitFor(() => {
      expect(mockDeleteExperience).toHaveBeenCalledTimes(1);
      expect(mockDeleteExperience).toHaveBeenCalledWith(1);
    });

    await waitFor(() => {
      expect(mockGetExperiences).toHaveBeenCalledTimes(2);
      expect(mockGetExperiences).toHaveBeenLastCalledWith(1);
    });

    expect(
      await screen.findByText("Remaining experience")
    ).toBeInTheDocument();

    expect(
      screen.queryByText("Experience to delete")
    ).not.toBeInTheDocument();
  });

  it("should show an alert when deleting an experience fails", async () => {

    const mockDeleteExperience = vi
      .fn()
      .mockRejectedValue(new ApiError(403, "Error deleting experience:ApiError: Delete failed"));

    const mockGetExperiences = vi
      .fn()
      .mockResolvedValue([
        {
          id: 1,
          title: "Experience to delete",
          date: "2026-06-25",
          cityName: "Munich",
          country: "Germany",
          categories: ["Studies"],
          rating: 8.5,
          description: "Experience that will be deleted",
          authorName: "Jeremy",
        },
      ]);

    const mockUserService: UserService = {
      getExperiences: mockGetExperiences,
      getUserInfo: vi.fn(),
      getUserById: vi.fn(),
      deleteUserById: vi.fn(),
      signUp: vi.fn(),
      getComments: vi.fn(),
      updateUser: vi.fn(),
      updateUserImage: vi.fn()
    };

    const mockExperienceService: ExperienceService = {
      deleteExperience: mockDeleteExperience,
      getAll: vi.fn(),
      getCategories: vi.fn(),
      getCommentsByExperienceId: vi.fn(),
      getExperienceById: vi.fn(),
      postComment: vi.fn(),
      postExperience: vi.fn(),
      addMultimedia: vi.fn(),
    };

    const alertSpy = vi
      .spyOn(toast, "error")
      .mockImplementation(() => { return "mock-toast-id" });

    render(
      <MemoryRouter>
        <UserExperiences
          userService={mockUserService}
          experienceService={mockExperienceService}
          userExperiences={undefined}
          userId={1}
        />
      </MemoryRouter>
    );

    expect(
      await screen.findByText("Experience to delete")
    ).toBeInTheDocument();

    await screen
      .getByRole("button", {
        name: /delete experience to delete/i,
      })
      .click();

    await waitFor(() => {
      expect(mockDeleteExperience).toHaveBeenCalledWith(1);
    });

    expect(alertSpy).toHaveBeenCalledWith(
      "Error deleting experience:ApiError: Delete failed"
    );

    expect(mockGetExperiences).toHaveBeenCalledTimes(1);

    alertSpy.mockRestore();
  });

  it("should redirect to error page when deleting an experience fails in server", async () => {

    const mockDeleteExperience = vi
      .fn()
      .mockRejectedValue(new ApiError(500, "Delete failed"));

    const mockGetExperiences = vi
      .fn()
      .mockResolvedValue([
        {
          id: 1,
          title: "Experience to delete",
          date: "2026-06-25",
          cityName: "Munich",
          country: "Germany",
          categories: ["Studies"],
          rating: 8.5,
          description: "Experience that will be deleted",
          authorName: "Jeremy",
        },
      ]);

    const mockUserService: UserService = {
      getExperiences: mockGetExperiences,
      getUserInfo: vi.fn(),
      getUserById: vi.fn(),
      deleteUserById: vi.fn(),
      signUp: vi.fn(),
      updateUser: vi.fn(),
      getComments: vi.fn(),
      updateUserImage: vi.fn()
    };

    const mockExperienceService: ExperienceService = {
      deleteExperience: mockDeleteExperience,
      getAll: vi.fn(),
      getCategories: vi.fn(),
      getCommentsByExperienceId: vi.fn(),
      getExperienceById: vi.fn(),
      postComment: vi.fn(),
      postExperience: vi.fn(),
      addMultimedia: vi.fn(),
    };

    render(
      <MemoryRouter>
        <UserExperiences
          userService={mockUserService}
          experienceService={mockExperienceService}
          userExperiences={undefined}
          userId={1}
        />
      </MemoryRouter>
    );

    expect(
      await screen.findByText("Experience to delete")
    ).toBeInTheDocument();

    await screen
      .getByRole("button", {
        name: /delete experience to delete/i,
      })
      .click();

    await waitFor(() => {
      expect(mockDeleteExperience).toHaveBeenCalledWith(1);
    });

    expect(mockNavigate).toHaveBeenCalled();


  });

  it("should navigate to error page when fetching experiences fails with server error (500)", async () => {

    const mockGetExperiences = vi
      .fn()
      .mockRejectedValue(new ApiError(500, "Server error"));

    const mockUserService: UserService = {
      getExperiences: mockGetExperiences,
      getUserInfo: vi.fn(),
      getUserById: vi.fn(),
      deleteUserById: vi.fn(),
      signUp: vi.fn(),
      getComments: vi.fn(),
      updateUser: vi.fn(),
      updateUserImage: vi.fn()
    };

    const mockExperienceService: ExperienceService = {} as any;

    render(
      <MemoryRouter>
        <UserExperiences
          userService={mockUserService}
          experienceService={mockExperienceService}
          userExperiences={undefined}
          userId={1}
        />
      </MemoryRouter>
    );

    await waitFor(() => {
      expect(mockGetExperiences).toHaveBeenCalledWith(1);
      expect(mockNavigate).toHaveBeenCalledWith("/error");
    });

  });

});