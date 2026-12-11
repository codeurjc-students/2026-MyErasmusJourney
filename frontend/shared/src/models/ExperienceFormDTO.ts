export interface ExperienceFormDTO {
    title: String,
    date: String,
    rating: Number,
    description: String,
    categories: String[],
    latitude: Number | null,
    longitude: Number | null,
    location: String,
    city: String,
    country: String,
}