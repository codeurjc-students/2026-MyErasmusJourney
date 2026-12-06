package com.myerasmusjourney.backend.dto;

public record AddressDTO(
        String address,
        String city,
        String country,
        Double latitude,
        Double longitude
) {}
