package com.myerasmusjourney.backend.integration;

import com.myerasmusjourney.backend.TestDataBase;
import com.myerasmusjourney.backend.dto.AddressDTO;
import com.myerasmusjourney.backend.dto.LocationDTO;
import com.myerasmusjourney.backend.service.MapService;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

@Tag("integration")
public class MapServiceTest extends TestDataBase {

    @Autowired
    private MapService mapService;

    @Test
    void shouldReturnLocationWhenCityIsFound() {
        LocationDTO result = mapService.geoLocateCity("Madrid", "Spain");

        assertNotNull(result);
        assertEquals(40.416782, result.latitude(), 0.1);
        assertEquals(-3.703507, result.longitude(), 0.1);
    }

    @Test
    void shouldReturnNullWhenCityIsNotFound() {
        LocationDTO result = mapService.geoLocateCity(
                "ThisCityDoesNotExist123456",
                "ThisCountryDoesNotExist123456"
        );
        assertNull(result);
    }

    @Test
    void testGeolocateLocation(){
        LocationDTO result = mapService.geoLocateAddress("Calle Alcala, Madrid, Spain");

        assertNotNull(result);
        assertEquals(40.431900, result.latitude(), 0.1);
        assertEquals(-3.656881, result.longitude(), 0.1);
    }

    @Test
    void testGeolocateLocationFail() {
        LocationDTO result = mapService.geoLocateAddress("StreetNotFound123");
        assertNull(result);
    }

    @Test
    void testAddressAutofill(){
        Set<AddressDTO> expected = new HashSet<>();
        expected.add(new AddressDTO("Plaza España, Plaza España, Valladolid, Castile and León, Spain", "Valladolid", "Spain", 41.6499582, -4.7246622));
        expected.add(new AddressDTO("Valladolid, Plaza España, Valladolid, Castile and León, Spain", "Valladolid", "Spain", 41.6499582, -4.7246622));
        expected.add(new AddressDTO("Plaza España, Plaza España, Concordia, Entre Ríos Province, Argentina", "Concordia", "Argentina", -31.3959564, -58.0243135));
        expected.add(new AddressDTO("Plaza España, Plaza España, Potosí, Potosí, Bolivia", "Potosí", "Bolivia", -19.5895503, -65.749054));

        List<AddressDTO> result = mapService.autofillAddress("Plaza España");

        assertEquals(expected.size(), result.size());
        for(AddressDTO option: result){
            assertTrue(expected.contains(option));
        }
    }

    @Test
    void testAddressAutofillFails(){
        List<AddressDTO> result = mapService.autofillAddress("StreetNotFound123");
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }
}
