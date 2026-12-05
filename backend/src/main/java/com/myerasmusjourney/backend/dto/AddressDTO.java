package com.myerasmusjourney.backend.dto;

public record AddressDTO (
        String street,
        String neighborhood,
        String city,
        String province,
        String country,
        Double latitude,
        Double longitude
){}
