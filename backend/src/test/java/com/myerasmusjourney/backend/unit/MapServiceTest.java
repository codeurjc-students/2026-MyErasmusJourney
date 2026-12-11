package com.myerasmusjourney.backend.unit;

import com.myerasmusjourney.backend.config.GeoapifyProperties;
import com.myerasmusjourney.backend.dto.AddressDTO;
import com.myerasmusjourney.backend.dto.LocationDTO;
import com.myerasmusjourney.backend.service.MapService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;

import java.util.List;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasToString;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.anything;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.queryParam;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

@Tag("unit")
public class MapServiceTest {

    private MapService mapService;
    private MockRestServiceServer server;

    @BeforeEach
    void setUp() {
        RestClient.Builder builder = RestClient.builder();

        server = MockRestServiceServer.bindTo(builder).build();

        RestClient restClient = builder.build();

        mapService = new MapService();

        ReflectionTestUtils.setField(mapService, "restClient", restClient);
        ReflectionTestUtils.setField(
                mapService,
                "geoapifyProperties",
                new GeoapifyProperties("test-api-key")
        );
    }

    @Test
    void shouldReturnLocationWhenCityIsFound() {
        String response = """
                {
                    "type": "FeatureCollection",
                    "features": [
                        {
                            "type": "Feature",
                            "properties": {
                                "lat": 40.416782,
                                "lon": -3.703507
                            }
                        }
                    ]
                }
                """;

        server.expect(requestTo(hasToString(containsString(
                        "api.geoapify.com/v1/geocode/search"))))
                .andExpect(method(HttpMethod.GET))
                .andExpect(queryParam("city", equalTo("Madrid")))
                .andExpect(queryParam("country", equalTo("Spain")))
                .andExpect(queryParam("apiKey", equalTo("test-api-key")))
                .andRespond(withSuccess(response, MediaType.APPLICATION_JSON));

        LocationDTO result = mapService.geoLocateCity("Madrid", "Spain");

        assertNotNull(result);
        assertEquals(40.416782, result.latitude());
        assertEquals(-3.703507, result.longitude());

        server.verify();
    }

    @Test
    void shouldReturnNullWhenResponseIsNull() {
        server.expect(anything())
                .andRespond(withSuccess("", MediaType.APPLICATION_JSON));

        LocationDTO result = mapService.geoLocateCity("Madrid", "Spain");

        assertNull(result);
        server.verify();
    }

    @Test
    void shouldReturnNullWhenFeaturesAreEmpty() {
        String response = """
                {
                    "type": "FeatureCollection",
                    "features": []
                }
                """;

        server.expect(anything())
                .andRespond(withSuccess(response, MediaType.APPLICATION_JSON));

        LocationDTO result = mapService.geoLocateCity("Madrid", "Spain");

        assertNull(result);
        server.verify();
    }

    @Test
    void shouldReturnNullWhenPropertiesAreMissing() {
        String response = """
                {
                    "type": "FeatureCollection",
                    "features": [
                        {
                            "type": "Feature"
                        }
                    ]
                }
                """;

        server.expect(anything())
                .andRespond(withSuccess(response, MediaType.APPLICATION_JSON));

        LocationDTO result = mapService.geoLocateCity("Madrid", "Spain");

        assertNull(result);
        server.verify();
    }

    @Test
    void shouldReturnLocationWhenAddressIsFound() {
        String response = """
                {
                    "type": "FeatureCollection",
                    "features": [
                        {
                            "type": "Feature",
                            "properties": {
                                "lat": 40.416782,
                                "lon": -3.703507
                            }
                        }
                    ]
                }
                """;

        server.expect(requestTo(hasToString(containsString(
                        "api.geoapify.com/v1/geocode/search"))))
                .andExpect(method(HttpMethod.GET))
                .andExpect(queryParam("text", equalTo("Calle%20Alcala")))
                .andExpect(queryParam("apiKey", equalTo("test-api-key")))
                .andRespond(withSuccess(response, MediaType.APPLICATION_JSON));

        LocationDTO result = mapService.geoLocateAddress("Calle Alcala");

        assertNotNull(result);
        assertEquals(40.416782, result.latitude());
        assertEquals(-3.703507, result.longitude());

        server.verify();
    }

    @Test
    void shouldReturnAddressSuggestionsWhenAddressesAreFound() {
        String response = """
            {
                "type": "FeatureCollection",
                "features": [
                    {
                        "type": "Feature",
                        "properties": {
                            "city": "Madrid",
                            "state": "Community of Madrid",
                            "country": "Spain",
                            "street": "Calle Alcalde Luis Silvela",
                            "suburb": "San Blas - Canillejas",
                            "lat": 40.4494011,
                            "lon": -3.5990698
                        }
                    }
                ]
            }
            """;

        server.expect(requestTo(hasToString(containsString(
                        "api.geoapify.com/v1/geocode/autocomplete"))))
                .andExpect(method(HttpMethod.GET))
                .andExpect(queryParam("text", equalTo("Calle%20Alcal")))
                .andExpect(queryParam("apiKey", equalTo("test-api-key")))
                .andRespond(withSuccess(response, MediaType.APPLICATION_JSON));

        List<AddressDTO> results = mapService.autofillAddress("Calle Alcal");

        assertEquals(1, results.size());

        AddressDTO result = results.getFirst();

        assertEquals("Calle Alcalde Luis Silvela, San Blas - Canillejas, Madrid, Community of Madrid, Spain", result.address());
        assertEquals("Madrid", result.city());
        assertEquals("Spain", result.country());
        assertEquals(40.4494011, result.latitude());
        assertEquals(-3.5990698, result.longitude());

        server.verify();
    }

    @Test
    void shouldReturnEmptyListWhenAutofillResponseIsNull() {
        server.expect(anything())
                .andRespond(withSuccess("", MediaType.APPLICATION_JSON));

        List<AddressDTO> results = mapService.autofillAddress("Calle Alcalá");

        assertNotNull(results);
        assertTrue(results.isEmpty());

        server.verify();
    }

    @Test
    void shouldReturnEmptyListWhenFeaturesAreMissing() {
        String response = """
            {
                "type": "FeatureCollection"
            }
            """;

        server.expect(anything())
                .andRespond(withSuccess(response, MediaType.APPLICATION_JSON));

        List<AddressDTO> results = mapService.autofillAddress("Calle Alcalá");

        assertNotNull(results);
        assertTrue(results.isEmpty());

        server.verify();
    }

    @Test
    void shouldReturnEmptyListWhenFeaturesAreNotAnArray() {
        String response = """
            {
                "type": "FeatureCollection",
                "features": {}
            }
            """;

        server.expect(anything())
                .andRespond(withSuccess(response, MediaType.APPLICATION_JSON));

        List<AddressDTO> results = mapService.autofillAddress("Calle Alcalá");

        assertNotNull(results);
        assertTrue(results.isEmpty());

        server.verify();
    }

    @Test
    void shouldReturnEmptyListWhenFeaturesAreEmpty() {
        String response = """
            {
                "type": "FeatureCollection",
                "features": []
            }
            """;

        server.expect(anything())
                .andRespond(withSuccess(response, MediaType.APPLICATION_JSON));

        List<AddressDTO> results = mapService.autofillAddress("Calle Alcalá");

        assertNotNull(results);
        assertTrue(results.isEmpty());

        server.verify();
    }

    @Test
    void shouldReturnNullOptionalFieldsWhenTheyAreMissing() {
        String response = """
            {
                "type": "FeatureCollection",
                "features": [
                    {
                        "type": "Feature",
                        "properties": {
                            "city": "Madrid",
                            "country": "Spain",
                            "street": "Calle Alcalá"
                        }
                    }
                ]
            }
            """;

        server.expect(anything())
                .andRespond(withSuccess(response, MediaType.APPLICATION_JSON));

        List<AddressDTO> results = mapService.autofillAddress("Calle Alcalá");

        assertEquals(1, results.size());

        AddressDTO result = results.getFirst();

        assertEquals("Calle Alcalá, Madrid, Spain", result.address());
        assertEquals("Madrid", result.city());
        assertEquals("Spain", result.country());
        assertNull(result.latitude());
        assertNull(result.longitude());

        server.verify();
    }

    @Test
    void shouldUseDistrictWhenSuburbIsMissing() {
        String response = """
            {
                "type": "FeatureCollection",
                "features": [
                    {
                        "type": "Feature",
                        "properties": {
                            "city": "Madrid",
                            "country": "Spain",
                            "street": "Calle Alcalá",
                            "district": "San Blas"
                        }
                    }
                ]
            }
            """;

        server.expect(anything())
                .andRespond(withSuccess(response, MediaType.APPLICATION_JSON));

        List<AddressDTO> results = mapService.autofillAddress("Calle Alcalá");

        assertEquals(1, results.size());
        assertEquals("Calle Alcalá, San Blas, Madrid, Spain", results.getFirst().address());

        server.verify();
    }

    @Test
    void shouldUseQuarterWhenSuburbAndDistrictAreMissing() {
        String response = """
            {
                "type": "FeatureCollection",
                "features": [
                    {
                        "type": "Feature",
                        "properties": {
                            "city": "Madrid",
                            "country": "Spain",
                            "street": "Calle Alcalá",
                            "quarter": "Rejas"
                        }
                    }
                ]
            }
            """;

        server.expect(anything())
                .andRespond(withSuccess(response, MediaType.APPLICATION_JSON));

        List<AddressDTO> results = mapService.autofillAddress("Calle Alcalá");

        assertEquals(1, results.size());
        assertEquals("Calle Alcalá, Rejas, Madrid, Spain", results.getFirst().address());

        server.verify();
    }

    @Test
    void shouldUseFormattedWhenNoNecessaryInformationFound() {
        String response = """
            {
                "type": "FeatureCollection",
                "features": [
                    {
                        "type": "Feature",
                        "properties": {
                            "country": "Spain",
                            "city": "Madrid",
                            "formatted": "Calle Alcalá, Rejas, Madrid, MD, Spain"
                        }
                    }
                ]
            }
            """;

        server.expect(anything())
                .andRespond(withSuccess(response, MediaType.APPLICATION_JSON));

        List<AddressDTO> results = mapService.autofillAddress("Calle Alcalá");

        assertEquals(1, results.size());
        assertEquals("Calle Alcalá, Rejas, Madrid, MD, Spain", results.getFirst().address());
        assertEquals("Madrid", results.getFirst().city());
        assertEquals("Spain", results.getFirst().country());

        server.verify();
    }

    @Test
    void shouldSkipFeaturesWithoutRequiredAddressFields() {
        String response = """
            {
                "type": "FeatureCollection",
                "features": [
                    {
                        "type": "Feature",
                        "properties": {
                            "country": "Spain",
                            "street": "Calle Alcalá"
                        }
                    },
                    {
                        "type": "Feature",
                        "properties": {
                            "city": "Madrid",
                            "street": "Calle Alcalá"
                        }
                    },
                    {
                        "type": "Feature",
                        "properties": {
                            "city": "Madrid",
                            "country": "Spain"
                        }
                    }
                ]
            }
            """;

        server.expect(anything())
                .andRespond(withSuccess(response, MediaType.APPLICATION_JSON));

        List<AddressDTO> results = mapService.autofillAddress("Calle Alcalá");

        assertEquals(1, results.size());
        assertEquals("Madrid", results.getFirst().city());
        assertEquals("Spain", results.getFirst().country());

        server.verify();
    }
}