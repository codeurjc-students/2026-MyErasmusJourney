import { render, screen, waitFor } from "@testing-library/react";
import { MemoryRouter } from "react-router-dom";
import { describe, it, expect } from "vitest";
import "@testing-library/jest-dom";
import Experience from "../../../src/components/Experience/Experience";
import type { ExperienceSimpleDTO } from "@shared/models/ExperienceSimpleDTO";


describe("Experience Component", () => {
  it("renders component", async () => {
    const experience: ExperienceSimpleDTO = { id: 1, title: "Title 1", date: "2026-06-25", rating: 7.32, description: "Description 1", categories: ["Studies", "Accomodation"], cityName: "London", country: "United Kingdom", authorName: "test", authorImageId: null, latitude: 51.5074, longitude: -0.1278 }

    render(
      <MemoryRouter>
        <Experience experience={experience} />
      </MemoryRouter>
    );

    await waitFor(() => {
      expect(screen.getByText("Title 1")).toBeInTheDocument();
      expect(screen.getByText("Description 1")).toBeInTheDocument();
      expect(screen.getByText("7.3")).toBeInTheDocument();
      expect(screen.getByText(/2026-06-25/)).toBeInTheDocument();
    })
  });

  it("renders experience with empty fields", async () => {
    const experience: ExperienceSimpleDTO = { id: 1, title: "Title 1", date: "", rating: 7.32, description: "Description 1", categories: ["Studies", "Accomodation"], cityName: "London", country: "United Kingdom", authorName: "test", authorImageId: 1, latitude: 51.5074, longitude: -0.1278  } //missing date

    render(
      <MemoryRouter>
        <Experience experience={experience} />
      </MemoryRouter>
    );

    await waitFor(() => {
      expect(screen.getByText("7.3")).toBeInTheDocument();
      expect(screen.queryAllByText(/^\d{4}-\d{2}-\d{2}$/)).toHaveLength(0);
    })
  });

  it("renders experience with an empty description", async () => {
    const experience: ExperienceSimpleDTO = { id: 1, title: "Title 1", date: "2026-06-25", rating: 7.32, description: "", categories: ["Studies", "Accomodation"], cityName: "London", country: "United Kingdom", authorName: "test", authorImageId: 4, latitude: 51.5074, longitude: -0.1278 }

    render(
      <MemoryRouter>
        <Experience experience={experience} />
      </MemoryRouter>
    );

    await waitFor(() => {
      expect(screen.queryAllByText("Description 1")).toHaveLength(0);
      expect(screen.getByText("Title 1")).toBeInTheDocument();
    })
  });

  it("renders experience with a rating of 0", async () => {
    const experience: ExperienceSimpleDTO = { id: 1, title: "Title 1", date: "2026-06-25", rating: 0, description: "Description 1", categories: ["Studies", "Accomodation"], cityName: "London", country: "United Kingdom", authorName: "test", authorImageId: 8, latitude: 51.5074, longitude: -0.1278 }

    render(
      <MemoryRouter>
        <Experience experience={experience} />
      </MemoryRouter>
    );

    await waitFor(() => {
      expect(screen.getByText("Title 1")).toBeInTheDocument();
      expect(screen.getByText("Description 1")).toBeInTheDocument();
      expect(screen.getByText("0.0")).toBeInTheDocument();
      expect(screen.getByText(/2026-06-25/)).toBeInTheDocument();
    })
  });

});