package com.myerasmusjourney.backend.dto;

import com.myerasmusjourney.backend.enumeration.Category;

import java.time.LocalDate;
import java.util.Collection;

public record ExperienceDTO (
        Long id,
        LocalDate date,
        Float rating,
        String title,
        String description,
        Collection<Category> categories,
        CitySimpleDTO city,
        UserSimpleDTO author,
        Collection<CommentSimpleDTO> comments,
        Collection<MultimediaSimpleDTO> multimedia,
        String location,
        Double latitude,
        Double longitude
){}
