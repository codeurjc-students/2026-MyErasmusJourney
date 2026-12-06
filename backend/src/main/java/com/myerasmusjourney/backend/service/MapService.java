package com.myerasmusjourney.backend.service;

import com.myerasmusjourney.backend.dto.AddressDTO;
import tools.jackson.databind.JsonNode;
import com.myerasmusjourney.backend.config.GeoapifyProperties;
import com.myerasmusjourney.backend.dto.LocationDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class MapService {

    @Autowired
    private GeoapifyProperties geoapifyProperties;

    @Autowired
    private RestClient restClient;

    public LocationDTO geoLocateCity(String city, String country) {

        JsonNode response = restClient.get()
                .uri("https://api.geoapify.com/v1/geocode/search?city={city}&country={country}&lang=en&apiKey={apiKey}",
                        city, country, geoapifyProperties.apiKey())
                .retrieve()
                .body(JsonNode.class);

        if (response == null) return null;
        JsonNode properties = response.path("features").path(0).path("properties");
        if (properties.isMissingNode())return null;

        return new LocationDTO(
                properties.path("lat").asDouble(),
                properties.path("lon").asDouble()
        );
    }

    public LocationDTO geoLocateAddress(String address) {

        JsonNode response = restClient.get()
                .uri("https://api.geoapify.com/v1/geocode/search?text={address}&lang=en&apiKey={apiKey}",
                        address, geoapifyProperties.apiKey())
                .retrieve()
                .body(JsonNode.class);

        if (response == null) return null;
        JsonNode properties = response.path("features").path(0).path("properties");
        if (properties.isMissingNode())return null;

        return new LocationDTO(
                properties.path("lat").asDouble(),
                properties.path("lon").asDouble()
        );
    }

    private String formatAddress(String street, String neighborhood, String city, String state, String country){
        return Stream.of(
                        street,
                        neighborhood,
                        city,
                        state,
                        country
                )
                .filter(Objects::nonNull)
                .map(String::trim)
                .filter(value -> !value.isBlank())
                .distinct()
                .collect(Collectors.joining(", "));
    }

    public List<AddressDTO> autofillAddress(String address) {
        List<AddressDTO> results = new LinkedList<>();

        JsonNode response = restClient.get()
                .uri("https://api.geoapify.com/v1/geocode/autocomplete?text={address}&apiKey={apiKey}",
                        address, geoapifyProperties.apiKey())
                .retrieve()
                .body(JsonNode.class);


        if (response == null) return results;
        JsonNode features = response.path("features");

        if (features.isMissingNode())return results;
        if (!features.isArray()) return results;

        for (JsonNode feature: features){
            JsonNode properties = feature.path("properties");

            String city = properties.path("city").asText(null);
            String province = properties.path("state").asText(null);
            String country = properties.path("country").asText(null);
            String street = properties.path("street").asText(null);

            if (city == null || country == null) continue;

            Double latitude = properties.hasNonNull("lat")
                    ? properties.get("lat").asDouble()
                    : null;
            Double longitude = properties.hasNonNull("lon")
                    ? properties.get("lon").asDouble()
                    : null;

            String neighborhood = properties.path("suburb").asText(null);

            if (neighborhood == null) {
                neighborhood = properties.path("district").asText(null);
            }

            if (neighborhood == null) {
                neighborhood = properties.path("quarter").asText(null);
            }

            if(street == null){
                street = properties.path("name").asText(null);
            }

            String formatted;

            if (street == null) {
                formatted = properties.path("formatted").asText(null);;
            }
            else{
                formatted = formatAddress(street, neighborhood, city, province, country);
            }

            results.add(new AddressDTO(formatted, city, country, latitude, longitude));
        }

        return results;
    }
}
