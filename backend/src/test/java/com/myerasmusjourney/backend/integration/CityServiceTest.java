package com.myerasmusjourney.backend.integration;

import com.myerasmusjourney.backend.TestDataBase;
import com.myerasmusjourney.backend.domain.City;
import com.myerasmusjourney.backend.domain.Experience;
import com.myerasmusjourney.backend.domain.User;
import com.myerasmusjourney.backend.dto.*;
import com.myerasmusjourney.backend.mapper.CityMapper;
import com.myerasmusjourney.backend.repository.CityRepository;
import com.myerasmusjourney.backend.repository.ExperienceRepository;
import com.myerasmusjourney.backend.service.CityService;
import com.myerasmusjourney.backend.service.UserService;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.*;

@Tag("integration")
public class CityServiceTest extends TestDataBase {

    @Autowired
    private CityRepository cityRepository;

    @Autowired
    private ExperienceRepository experienceRepository;

    @Autowired
    private CityService cityService;

    @Autowired
    private UserService userService;

    @Autowired
    private CityMapper cityMapper;


    private void createExperience(){
        User user = userService.getLoggedUser();
        City madrid = cityRepository.findByName("Madrid").getFirst();
        City berlin = cityRepository.findByName("Berlin").getFirst();
        City rome = cityRepository.findByName("Rome").getFirst();

        List<Experience> experiencesMadrid = List.of(
            new Experience("Madrid Accommodation 1", "Test experience", 8.0f, LocalDate.of(2026, 1, 1), List.of("Accommodation"), madrid, user, null, -3.703507, 40.416782),
            new Experience("Madrid Accommodation 2", "Test experience", 8.0f, LocalDate.of(2026, 1, 2), List.of("Accommodation"), madrid, user, null, -3.703507, 40.416782),
            new Experience("Madrid Accommodation 3", "Test experience", 8.0f, LocalDate.of(2026, 1, 3), List.of("Accommodation"), madrid, user, null, -3.703507, 40.416782),

            new Experience("Madrid Culture 1", "Test experience", 8.0f, LocalDate.of(2026, 1, 4), List.of("Culture"), madrid, user, null, -3.703507, 40.416782),
            new Experience("Madrid Culture 2", "Test experience", 8.0f, LocalDate.of(2026, 1, 5), List.of("Culture"), madrid, user, null, -3.703507, 40.416782),
            new Experience("Madrid Culture 3", "Test experience", 8.0f, LocalDate.of(2026, 1, 6), List.of("Culture"), madrid, user, null, -3.703507, 40.416782),

            new Experience("Madrid Documentation 1", "Test experience", 8.0f, LocalDate.of(2026, 1, 7), List.of("Documentation"), madrid, user, null, -3.703507, 40.416782),
            new Experience("Madrid Documentation 2", "Test experience", 8.0f, LocalDate.of(2026, 1, 8), List.of("Documentation"), madrid, user, null, -3.703507, 40.416782),
            new Experience("Madrid Documentation 3", "Test experience", 8.0f, LocalDate.of(2026, 1, 9), List.of("Documentation"), madrid, user,null, -3.703507, 40.416782),

            new Experience("Madrid Gastronomy 1", "Test experience", 8.0f, LocalDate.of(2026, 1, 10), List.of("Gastronomy"), madrid, user, null, -3.703507, 40.416782),
            new Experience("Madrid Gastronomy 2", "Test experience", 8.0f, LocalDate.of(2026, 1, 11), List.of("Gastronomy"), madrid, user, null, -3.703507, 40.416782),
            new Experience("Madrid Gastronomy 3", "Test experience", 8.0f, LocalDate.of(2026, 1, 12), List.of("Gastronomy"), madrid, user, null, -3.703507, 40.416782),

            new Experience("Madrid Personal Experience 1", "Test experience", 8.0f, LocalDate.of(2026, 1, 13), List.of("Personal_Experience"), madrid, user,null, -3.703507, 40.416782),
            new Experience("Madrid Personal Experience 2", "Test experience", 8.0f, LocalDate.of(2026, 1, 14), List.of("Personal_Experience"), madrid, user, null, -3.703507, 40.416782),
            new Experience("Madrid Personal Experience 3", "Test experience", 8.0f, LocalDate.of(2026, 1, 15), List.of("Personal_Experience"), madrid, user, null, -3.703507, 40.416782),

            new Experience("Madrid Social Events 1", "Test experience", 8.0f, LocalDate.of(2026, 1, 16), List.of("Social_Events"), madrid, user, null, -3.703507, 40.416782),
            new Experience("Madrid Social Events 2", "Test experience", 8.0f, LocalDate.of(2026, 1, 17), List.of("Social_Events"), madrid, user, null, -3.703507, 40.416782),
            new Experience("Madrid Social Events 3", "Test experience", 8.0f, LocalDate.of(2026, 1, 18), List.of("Social_Events"), madrid, user, null, -3.703507, 40.416782),

            new Experience("Madrid Transportation 1", "Test experience", 8.0f, LocalDate.of(2026, 1, 19), List.of("Transportation"), madrid, user, null, -3.703507, 40.416782),
            new Experience("Madrid Transportation 2", "Test experience", 8.0f, LocalDate.of(2026, 1, 20), List.of("Transportation"), madrid, user, null, -3.703507, 40.416782),
            new Experience("Madrid Transportation 3", "Test experience", 8.0f, LocalDate.of(2026, 1, 21), List.of("Transportation"), madrid, user, null, -3.703507, 40.416782)
        );

        experienceRepository.saveAll(experiencesMadrid);

        List<Experience> experiencesRome = List.of(
            new Experience("Rome Accommodation 1", "Test experience", 10.0f, LocalDate.of(2026, 2, 1), List.of("Accommodation"), rome, user, null, -3.703507, 40.416782),
            new Experience("Rome Accommodation 2", "Test experience", 10.0f, LocalDate.of(2026, 2, 2), List.of("Accommodation"), rome, user, null, -3.703507, 40.416782),
            new Experience("Rome Accommodation 3", "Test experience", 10.0f, LocalDate.of(2026, 2, 3), List.of("Accommodation"), rome, user, null, -3.703507, 40.416782),
            new Experience("Rome Accommodation 4", "Test experience", 10.0f, LocalDate.of(2026, 2, 4), List.of("Accommodation"), rome, user, null, -3.703507, 40.416782),
            new Experience("Rome Accommodation 5", "Test experience", 10.0f, LocalDate.of(2026, 2, 5), List.of("Accommodation"), rome, user, null, -3.703507, 40.416782),
            new Experience("Rome Accommodation 6", "Test experience", 10.0f, LocalDate.of(2026, 2, 6), List.of("Accommodation"), rome, user, null, -3.703507, 40.416782),

            new Experience("Rome Culture 1", "Test experience", 10.0f, LocalDate.of(2026, 2, 7), List.of("Culture"), rome, user, null, -3.703507, 40.416782),
            new Experience("Rome Culture 2", "Test experience", 10.0f, LocalDate.of(2026, 2, 8), List.of("Culture"), rome, user, null, -3.703507, 40.416782),
            new Experience("Rome Culture 3", "Test experience", 10.0f, LocalDate.of(2026, 2, 9), List.of("Culture"), rome, user, null, -3.703507, 40.416782),
            new Experience("Rome Culture 4", "Test experience", 10.0f, LocalDate.of(2026, 2, 10), List.of("Culture"), rome, user, null, -3.703507, 40.416782),
            new Experience("Rome Culture 5", "Test experience", 10.0f, LocalDate.of(2026, 2, 11), List.of("Culture"), rome, user, null, -3.703507, 40.416782),
            new Experience("Rome Culture 6", "Test experience", 10.0f, LocalDate.of(2026, 2, 12), List.of("Culture"), rome, user, null, -3.703507, 40.416782),

            new Experience("Rome Documentation 1", "Test experience", 10.0f, LocalDate.of(2026, 2, 13), List.of("Documentation"), rome, user, null, -3.703507, 40.416782),
            new Experience("Rome Documentation 2", "Test experience", 10.0f, LocalDate.of(2026, 2, 14), List.of("Documentation"), rome, user, null, -3.703507, 40.416782),
            new Experience("Rome Documentation 3", "Test experience", 10.0f, LocalDate.of(2026, 2, 15), List.of("Documentation"), rome, user, null, -3.703507, 40.416782),
            new Experience("Rome Documentation 4", "Test experience", 10.0f, LocalDate.of(2026, 2, 16), List.of("Documentation"), rome, user, null, -3.703507, 40.416782),
            new Experience("Rome Documentation 5", "Test experience", 10.0f, LocalDate.of(2026, 2, 17), List.of("Documentation"), rome, user, null, -3.703507, 40.416782),

            new Experience("Rome Gastronomy 1", "Test experience", 5.0f, LocalDate.of(2026, 2, 18), List.of("Gastronomy"), rome, user, null, -3.703507, 40.416782),
            new Experience("Rome Personal Experience 1", "Test experience", 5.0f, LocalDate.of(2026, 2, 19), List.of("Personal_Experience"), rome, user, null, -3.703507, 40.416782),
            new Experience("Rome Social Events 1", "Test experience", 5.0f, LocalDate.of(2026, 2, 20), List.of("Social_Events"), rome, user, null, -3.703507, 40.416782),
            new Experience("Rome Transportation 1", "Test experience", 5.0f, LocalDate.of(2026, 2, 21), List.of("Transportation"), rome, user, null, -3.703507, 40.416782)
        );

        experienceRepository.saveAll(experiencesRome);

        List<Experience> experiencesBerlin = List.of(
                new Experience("Berlin Culture 1", "Test experience", 10.0f, LocalDate.of(2026, 3, 1), List.of("Culture"), berlin, user, null, -3.703507, 40.416782),
                new Experience("Berlin Culture 2", "Test experience", 10.0f, LocalDate.of(2026, 3, 2), List.of("Culture"), berlin, user, null, -3.703507, 40.416782),
                new Experience("Berlin Culture 3", "Test experience", 10.0f, LocalDate.of(2026, 3, 3), List.of("Culture"), berlin, user, null, -3.703507, 40.416782),
                new Experience("Berlin Culture 4", "Test experience", 10.0f, LocalDate.of(2026, 3, 4), List.of("Culture"), berlin, user, null, -3.703507, 40.416782),
                new Experience("Berlin Culture 5", "Test experience", 10.0f, LocalDate.of(2026, 3, 5), List.of("Culture"), berlin, user, null, -3.703507, 40.416782),
                new Experience("Berlin Culture 6", "Test experience", 10.0f, LocalDate.of(2026, 3, 6), List.of("Culture"), berlin, user, null, -3.703507, 40.416782),
                new Experience("Berlin Culture 7", "Test experience", 10.0f, LocalDate.of(2026, 3, 7), List.of("Culture"), berlin, user, null, -3.703507, 40.416782),
                new Experience("Berlin Culture 8", "Test experience", 10.0f, LocalDate.of(2026, 3, 8), List.of("Culture"), berlin, user, null, -3.703507, 40.416782),
                new Experience("Berlin Culture 9", "Test experience", 10.0f, LocalDate.of(2026, 3, 9), List.of("Culture"), berlin, user, null, -3.703507, 40.416782),
                new Experience("Berlin Culture 10", "Test experience", 10.0f, LocalDate.of(2026, 3, 10), List.of("Culture"), berlin, user, null, -3.703507, 40.416782)
        );

        experienceRepository.saveAll(experiencesBerlin);

    }

    @BeforeEach
    void setup() {
        if(cityRepository.count() > 0) cityRepository.deleteAll();

        List<City> cities = List.of(
                new City("Madrid", "Spain", "", -3.703507, 40.416782),
                new City("Rome", "Italy", "", -3.703507, 40.416782),
                new City("Berlin", "Germany", "", -3.703507, 40.416782)
        );

        cityRepository.saveAll(cities);
    }

    @AfterEach
    void deleteCities() {
        cityRepository.deleteAll();
    }

    @Test
    void testAddCitySuccessfully() {
        CityFormDTO cityForm = new CityFormDTO("Munich", "A city in Germany", "Germany", -3.703507, 40.416782);

        CityService.CityResult result = cityService.addCity(cityForm);

        assertTrue(result.created());
        assertNotNull(result.city());

        CityDTO cityDTO = result.city();

        assertNotNull(cityDTO.id());
        assertEquals("Munich", cityDTO.name());
        assertEquals("Germany", cityDTO.country());
        assertEquals("A city in Germany", cityDTO.description());

        City savedCity = cityRepository.findById(cityDTO.id()).orElse(null);

        assertNotNull(savedCity);
        assertEquals("Munich", savedCity.getName());
        assertEquals("Germany", savedCity.getCountry());
        assertEquals("A city in Germany", savedCity.getDescription());
    }

    @Test
    void testAddCitySuccessfullyWithoutCoordinates() {
        CityFormDTO cityForm = new CityFormDTO("Munich", "A city in Germany", "Germany", null,  null);

        CityService.CityResult result = cityService.addCity(cityForm);

        assertTrue(result.created());
        assertNotNull(result.city());

        CityDTO cityDTO = result.city();

        assertNotNull(cityDTO.id());
        assertEquals("Munich", cityDTO.name());
        assertEquals("Germany", cityDTO.country());
        assertEquals("A city in Germany", cityDTO.description());

        City savedCity = cityRepository.findById(cityDTO.id()).orElse(null);

        assertNotNull(savedCity);
        assertEquals("Munich", savedCity.getName());
        assertEquals("Germany", savedCity.getCountry());
        assertEquals("A city in Germany", savedCity.getDescription());
    }

    @Test
    void testAddCityAlreadyExists() {
        City existingCity = cityRepository.save(new City("Munich", "Germany", "Existing description", -3.703507, 40.416782));

        CityFormDTO cityForm = new CityFormDTO("Munich", "New description", "Germany", -3.703507, 40.416782);

        CityService.CityResult result = cityService.addCity(cityForm);

        assertFalse(result.created());
        assertNotNull(result.city());

        CityDTO cityDTO = result.city();

        assertEquals(existingCity.getId(), cityDTO.id());
        assertEquals("Munich", cityDTO.name());
        assertEquals("Germany", cityDTO.country());
        assertEquals("Existing description", cityDTO.description());

        List<City> cities = cityRepository.findByName("Munich");

        assertEquals(1, cities.size());
        assertEquals(existingCity.getId(), cities.getFirst().getId());
    }

    @Test
    void testAddCitySameNameDifferentCountry() {
        City existingCity = cityRepository.save(new City("Munich", "Germany", "Munich in Germany", -3.703507, 40.416782));

        CityFormDTO cityForm = new CityFormDTO("Munich", "Another Munich", "United States", -3.703507, 40.416782);

        CityService.CityResult result = cityService.addCity(cityForm);

        assertTrue(result.created());
        assertNotNull(result.city());

        CityDTO cityDTO = result.city();

        assertNotNull(cityDTO.id());
        assertNotEquals(existingCity.getId(), cityDTO.id());

        assertEquals("Munich", cityDTO.name());
        assertEquals("United States", cityDTO.country());
        assertEquals("Another Munich", cityDTO.description());

        List<City> cities = cityRepository.findByName("Munich");

        assertEquals(2, cities.size());

        City germanCity = cities.stream().filter(city -> city.getCountry().equals("Germany")).findFirst().orElse(null);

        City americanCity = cities.stream().filter(city -> city.getCountry().equals("United States")).findFirst().orElse(null);

        assertNotNull(germanCity);
        assertNotNull(americanCity);

        assertEquals("Munich in Germany", germanCity.getDescription());
        assertEquals("Another Munich", americanCity.getDescription());
    }

    @Test
    @Transactional
    void testTrendingCities(){
        Authentication authentication = new UsernamePasswordAuthenticationToken("test@email.com",null, List.of());
        SecurityContextHolder.getContext().setAuthentication(authentication);

        User user = userService.getLoggedUser();

        City madrid = cityRepository.findByName("Madrid").getFirst();
        City berlin = cityRepository.findByName("Berlin").getFirst();
        City rome = cityRepository.findByName("Rome").getFirst();

        List<Experience> experiences = List.of(
                // Madrid
                new Experience(
                        "Good experience in Madrid.",
                        "Madrid experience 1",
                        7.0F,
                        LocalDate.now().minusDays(13),
                        List.of("Culture"),
                        madrid,
                        user,
                        null, -3.703507, 40.416782
                ),
                new Experience(
                        "Madrid experience 2",
                        "Nice city and good atmosphere.",
                        8.0F,
                        LocalDate.now().minusDays(10),
                        List.of("Gastronomy"),
                        madrid,
                        user,
                        null, -3.703507, 40.416782
                ),
                new Experience(
                        "Madrid experience 3",
                        "Very good experience in Madrid.",
                        9.0F,
                        LocalDate.now().minusDays(6),
                        List.of("Social_Events"),
                        madrid,
                        user,
                        null, -3.703507, 40.416782
                ),
                new Experience(
                        "Madrid experience 4",
                        "Excellent experience in Madrid.",
                        10.0F,
                        LocalDate.now().minusDays(2),
                        List.of("Culture"),
                        madrid,
                        user,
                        null, -3.703507, 40.416782
                ),

                // Rome
                new Experience(

                        "Rome experience 1",
                        "Nice experience in Rome.",
                        8.0F,
                        LocalDate.now().minusDays(12),
                        List.of("Culture"),
                        rome,
                        user,
                        null, -3.703507, 40.416782
                ),
                new Experience(
                        "Rome experience 2",
                        "Good experience in Rome.",
                        7.0F,
                        LocalDate.now().minusDays(8),
                        List.of("Gastronomy"),
                        rome,
                        user,
                        null, -3.703507, 40.416782
                ),
                new Experience(
                        "Rome experience 3",
                        "Average experience in Rome.",
                        6.0F,
                        LocalDate.now().minusDays(3),
                        List.of("Personal_Experience"),
                        rome,
                        user,
                        null, -3.703507, 40.416782
                ),

                // Berlin
                new Experience(
                        "Berlin experience 1",
                        "Very good experience in Berlin.",
                        9.0F,
                        LocalDate.now().minusDays(11),
                        List.of("Culture"),
                        berlin,
                        user,
                        null, -3.703507, 40.416782
                ),
                new Experience(
                        "Berlin experience 2",
                        "Good experience in Berlin.",
                        8.0F,
                        LocalDate.now().minusDays(4),
                        List.of("Transportation"),
                        berlin,
                        user,
                        null, -3.703507, 40.416782
                )
        );

        experienceRepository.saveAll(experiences);

        List<CitySimpleDTO> expectedList = cityMapper.toSimpleDTOs(List.of(madrid, rome, berlin), List.of(8.5, 7.0, 8.5));

        List<CitySimpleDTO> resultList = cityService.getTrendingCities();

        assertEquals(expectedList.size(), resultList.size());

        for(int i = 0; i < resultList.size(); i++){
            assertEquals(expectedList.get(i), resultList.get(i));
        }
    }

    @Test
    void testGetCities() {
        Collection<CitySimpleDTO> result = cityService.getCities();

        assertNotNull(result);
        assertEquals(3, result.size());

        List<CitySimpleDTO> cities = result.stream().toList();

        assertTrue(cities.stream()
                .anyMatch(city ->
                        city.name().equals("Madrid") &&
                        city.country().equals("Spain") &&
                        city.averageRating() != null &&
                        city.longitude() != null &&
                        city.latitude() != null
                )
        );

        assertTrue(cities.stream()
                .anyMatch(city ->
                        city.name().equals("Rome") &&
                        city.country().equals("Italy")&&
                        city.averageRating() != null &&
                        city.longitude() != null &&
                        city.latitude() != null));

        assertTrue(cities.stream()
                .anyMatch(city ->
                        city.name().equals("Berlin") &&
                        city.country().equals("Germany")&&
                        city.averageRating() != null &&
                        city.longitude() != null &&
                        city.latitude() != null));
    }

    @Test
    void testGetCitiesEmpty() {
        cityRepository.deleteAll();

        Collection<CitySimpleDTO> result = cityService.getCities();

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    @Transactional
    void testGetCity(){
        List<City> cities = cityRepository.findAll();

        City city = cities.getFirst();
        Double rating = cityRepository.findAverageRatingByCityId(city.getId());

        CityDTO expected = cityMapper.toDTO(city, rating);

        CityDTO result = cityService.getCity(city.getId());

        assertEquals(expected, result);
    }

    @Test
    void testGetCityNotFound(){
        Long id = 0L;

        assertThrows(NoSuchElementException.class, () -> cityService.getCity(id));
    }

    @Test
    void testGetCityRanking(){
        Authentication authentication = new UsernamePasswordAuthenticationToken("test@email.com",null, List.of());
        SecurityContextHolder.getContext().setAuthentication(authentication);

        createExperience();

        List<City> expectedCities = List.of(cityRepository.findByName("Madrid").getFirst(), cityRepository.findByName("Rome").getFirst(), cityRepository.findByName("Berlin").getFirst());
        List<CitySimpleDTO> expected = cityMapper.toSimpleDTOs(expectedCities);

        List<CitySimpleDTO> rankedCities = cityService.getCityRanking();

        assertEquals(expected.size(), rankedCities.size());
        for(int i = 0; i < rankedCities.size(); i++){
            assertEquals(expected.get(i), rankedCities.get(i));
        }

    }

    @Test
    void testFindOrAddCitySuccess(){
        City expected = cityRepository.findByNameAndCountry("Rome", "Italy");

        City result = cityService.findOrAddCity("Rome", "Italy");

        assertEquals(expected.getId(), result.getId());
        assertEquals(expected.getName(), result.getName());
        assertEquals(expected.getCountry(), result.getCountry());
        assertEquals(expected.getLatitude(), result.getLatitude());
        assertEquals(expected.getLongitude(), result.getLongitude());
    }

    @Test
    void testFindOrAddCityNotFound(){

        City result = cityService.findOrAddCity("Paris", "France");
        City expected = cityRepository.findByNameAndCountry("Paris", "France");
        assertEquals(expected.getId(), result.getId());
        assertEquals(expected.getName(), result.getName());
        assertEquals(expected.getCountry(), result.getCountry());
        assertEquals(expected.getLatitude(), result.getLatitude());
        assertEquals(expected.getLongitude(), result.getLongitude());
    }
}