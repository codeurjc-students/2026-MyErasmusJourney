import type {Page} from "./Page";

export interface ExperienceSimpleDTO{
    id: number;
    title: string;
    date: string;
    rating: number;
    description: string;
    categories: string[]
    cityName: string;
    country: string;
    authorName: string;
    authorImageId: number | null;
    latitude: number;
    longitude: number;
}

export interface ExperiencePageDTO {
    content: ExperienceSimpleDTO[];
    page: Page
}