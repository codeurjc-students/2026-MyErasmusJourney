package com.myerasmusjourney.backend.unit;

import com.myerasmusjourney.backend.domain.City;
import com.myerasmusjourney.backend.domain.User;
import com.myerasmusjourney.backend.domain.Experience;
import com.myerasmusjourney.backend.dto.CityDTO;
import com.myerasmusjourney.backend.dto.CityFormDTO;
import com.myerasmusjourney.backend.dto.CitySimpleDTO;
import com.myerasmusjourney.backend.dto.LocationDTO;
import com.myerasmusjourney.backend.enumeration.Category;
import com.myerasmusjourney.backend.mapper.CityMapper;
import com.myerasmusjourney.backend.repository.CityRepository;
import com.myerasmusjourney.backend.service.CityService;
import com.myerasmusjourney.backend.service.MapService;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.reflect.Method;
import java.time.LocalDate;
import java.util.*;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
@Tag("unit")
public class CityServiceTest {

    @Mock
    private CityRepository cityRepository;

    @Mock
    private CityMapper cityMapper;

    @Mock
    private MapService mapService;

    @InjectMocks
    private CityService cityService;

    @Test
    void testAddCitySuccessfully() {
        CityFormDTO cityForm = new CityFormDTO("Munich", "A city in Germany", "Germany",-3.703507, 40.416782);

        City savedCity = new City("Munich", "Germany", "A city in Germany", -3.703507, 40.416782);
        savedCity.setId(1L);

        CityDTO expectedDTO = new CityDTO(1L, "Munich", "A city in Germany", "Germany", 0.0, -3.703507, 40.416782, List.of());

        when(cityRepository.findByNameAndCountry("Munich", "Germany")).thenReturn(null);
        when(cityRepository.save(any(City.class))).thenReturn(savedCity);
        when(cityMapper.toDTO(savedCity, 0.0d)).thenReturn(expectedDTO);

        CityService.CityResult result = cityService.addCity(cityForm);

        assertTrue(result.created());
        assertNotNull(result.city());

        verify(cityRepository).findByNameAndCountry("Munich", "Germany");
        verify(cityRepository).save(any(City.class));
        verify(cityMapper).toDTO(savedCity, 0.0d);
    }

    @Test
    void testAddCitySuccessfullyWithoutCoordinates() {
        CityFormDTO cityForm = new CityFormDTO("Munich", "A city in Germany","Germany",  null,  null);

        City savedCity = new City("Munich", "Germany", "A city in Germany", -3.703507, 40.416782);
        savedCity.setId(1L);

        CityDTO expectedDTO = new CityDTO(1L, "Munich", "A city in Germany", "Germany",  0.0, -3.703507, 40.416782, List.of());

        LocationDTO locationDTO = new LocationDTO(-3.703507, 40.416782);

        when(cityRepository.findByNameAndCountry("Munich","Germany")).thenReturn(null);
        when(mapService.geoLocateCity(cityForm.name(), cityForm.country())).thenReturn(locationDTO);
        when(cityRepository.save(any(City.class))).thenReturn(savedCity);
        when(cityMapper.toDTO(savedCity, 0.0)).thenReturn(expectedDTO);


        CityService.CityResult result = cityService.addCity(cityForm);

        assertTrue(result.created());
        assertNotNull(result.city());

        verify(cityRepository).findByNameAndCountry("Munich", "Germany");
        verify(mapService).geoLocateCity(cityForm.name(), cityForm.country());
        verify(cityRepository).save(any(City.class));
        verify(cityMapper).toDTO(savedCity, 0.0);
    }

    @Test
    void testAddCityAlreadyExists() {
        CityFormDTO cityForm = new CityFormDTO("Munich","A city in Germany", "Germany", -3.703507, 40.416782);

        City existingCity = new City("Munich","Germany","Existing description", -3.703507, 40.416782);
        existingCity.setId(1L);

        CityDTO expectedDTO = new CityDTO(1L,"Munich","Existing description", "Germany", 5.1, -3.703507, 40.416782, List.of());

        when(cityRepository.findByNameAndCountry("Munich", "Germany")).thenReturn(existingCity);
        when(cityRepository.findAverageRatingByCityId(1L)).thenReturn(5.1);
        when(cityMapper.toDTO(existingCity, 5.1)).thenReturn(expectedDTO);

        CityService.CityResult result = cityService.addCity(cityForm);

        assertFalse(result.created());
        assertNotNull(result.city());

        verify(cityRepository).findByNameAndCountry("Munich", "Germany");
        verify(cityMapper).toDTO(existingCity, 5.1);
        verify(cityRepository).findAverageRatingByCityId(1L);
        verify(cityRepository, never()).save(any(City.class));
    }

    @Test
    void testGetTrendingCities(){

        User user = new User();

        List<City> cities = List.of(
                new City("Madrid", "Spain", "", -3.703507, 40.416782),
                new City("Rome", "Italy", "", -3.703507, 40.416782),
                new City("Berlin", "Germany", "", -3.703507, 40.416782)
        );

        List<Experience> experiences = List.of(
                // Madrid
                new Experience(
                        "Good experience in Madrid.",
                        "Madrid experience 1",
                        7.0F,
                        LocalDate.now().minusDays(13),
                        List.of("Culture"),
                        cities.getFirst(),
                        user,
                        "address",
                        -1.0,
                        4.1
                ),
                new Experience(
                        "Madrid experience 2",
                        "Nice city and good atmosphere.",
                        8.0F,
                        LocalDate.now().minusDays(10),
                        List.of("Gastronomy"),
                        cities.getFirst(),
                        user,
                        "address",
                        -1.0,
                        4.1
                ),
                new Experience(
                        "Madrid experience 3",
                        "Very good experience in Madrid.",
                        9.0F,
                        LocalDate.now().minusDays(6),
                        List.of("Social_Events"),
                        cities.getFirst(),
                        user,
                        "address",
                        -1.0,
                        4.1
                ),
                new Experience(
                        "Madrid experience 4",
                        "Excellent experience in Madrid.",
                        10.0F,
                        LocalDate.now().minusDays(2),
                        List.of("Culture"),
                        cities.getFirst(),
                        user,
                        "address",
                        -1.0,
                        4.1
                ),

                // Rome
                new Experience(

                        "Rome experience 1",
                        "Nice experience in Rome.",
                        8.0F,
                        LocalDate.now().minusDays(12),
                        List.of("Culture"),
                        cities.get(1),
                        user,
                        "address",
                        -1.0,
                        4.1
                ),
                new Experience(
                        "Rome experience 2",
                        "Good experience in Rome.",
                        7.0F,
                        LocalDate.now().minusDays(8),
                        List.of("Gastronomy"),
                        cities.get(1),
                        user,
                        "address",
                        -1.0,
                        4.1
                ),
                new Experience(
                        "Rome experience 3",
                        "Average experience in Rome.",
                        6.0F,
                        LocalDate.now().minusDays(3),
                        List.of("Personal_Experience"),
                        cities.get(1),
                        user,
                        "address",
                        -1.0,
                        4.1
                ),

                // Berlin
                new Experience(
                        "Berlin experience 1",
                        "Very good experience in Berlin.",
                        9.0F,
                        LocalDate.now().minusDays(11),
                        List.of("Culture"),
                        cities.get(2),
                        user,
                        "address",
                        -1.0,
                        4.1
                ),
                new Experience(
                        "Berlin experience 2",
                        "Good experience in Berlin.",
                        8.0F,
                        LocalDate.now().minusDays(4),
                        List.of("Transportation"),
                        cities.get(2),
                        user,
                        "address",
                        -1.0,
                        4.1
                )
        );

        List<CitySimpleDTO> expected = List.of(
                new CitySimpleDTO(null, "Madrid", "", "Spain", 8.5, 40.416782, -3.703507),
                new CitySimpleDTO(null, "Rome", "", "Italy", 7.0, 40.416782, -3.703507),
                new CitySimpleDTO(null, "Berlin", "", "Germany", 8.5, 40.416782, -3.703507)
        );

        List<Double> ratings = List.of(8.5, 7.5, 8.5);

        when(cityRepository.findAll()).thenReturn(cities);
        when(cityRepository.findRecentExperiencesOfCity(any(String.class), any(String.class), any(LocalDate.class), any(LocalDate.class))).thenReturn(experiences);
        when(cityRepository.findAverageRatingByCityId(null)).thenReturn(8.5, 7.5, 8.5);
        when(cityMapper.toSimpleDTOs(cities, ratings)).thenReturn(expected);

        List<CitySimpleDTO> result = cityService.getTrendingCities();

        assertEquals(expected.size(), result.size());
        for(int i = 0; i < expected.size(); i++){
            assertEquals(expected.get(i), result.get(i));
        }

        verify(cityRepository).findAll();
        verify(cityRepository, atLeastOnce()).findRecentExperiencesOfCity(any(String.class), any(String.class), any(LocalDate.class), any(LocalDate.class));
        verify(cityRepository, atLeastOnce()).findAverageRatingByCityId(null);
        verify(cityMapper).toSimpleDTOs(cities, ratings);
    }

    @Test
    void testGetCities() {
        List<City> cities = List.of(
                new City("Madrid", "Spain", "Madrid description", -3.703507, 40.416782),
                new City("Rome", "Italy", "Rome description", -3.703507, 40.416782),
                new City("Berlin", "Germany", "Berlin description", -3.703507, 40.416782)
        );

        List<Double> ratings = List.of(1.5, 6.4, 8.9);

        List<CitySimpleDTO> expected = List.of(
                new CitySimpleDTO(null, "Madrid", "", "Spain", 1.5, 40.416782, -3.703507),
                new CitySimpleDTO(null, "Rome","",  "Italy", 6.4, 40.416782, -3.703507),
                new CitySimpleDTO(null, "Berlin", "", "Germany", 8.9, 40.416782, -3.703507)
        );

        when(cityRepository.findAll()).thenReturn(cities);
        when(cityRepository.findAverageRatingByCityId(null)).thenReturn(1.5, 6.4, 8.9);
        when(cityMapper.toSimpleDTOs(cities, ratings)).thenReturn(expected);

        Collection<CitySimpleDTO> result = cityService.getCities();

        assertNotNull(result);
        assertEquals(expected, result);

        verify(cityRepository).findAll();
        verify(cityRepository, atLeastOnce()).findAverageRatingByCityId(null);
        verify(cityMapper).toSimpleDTOs(cities, ratings);
    }

    @Test
    void testGetCitiesEmpty() {
        List<City> cities = List.of();
        List<CitySimpleDTO> expected = List.of();

        when(cityRepository.findAll()).thenReturn(cities);
        when(cityMapper.toSimpleDTOs(cities, List.of())).thenReturn(expected);

        Collection<CitySimpleDTO> result = cityService.getCities();

        assertNotNull(result);
        assertTrue(result.isEmpty());

        verify(cityRepository).findAll();
        verify(cityMapper).toSimpleDTOs(cities, List.of());
    }

    @Test
    void testGetCity(){
        City city = new City("Munich", "Germany", "City in Germany", -3.703507, 40.416782);
        city.setId(1L);

        CityDTO expected = new CityDTO(1L, "Munich", "City in Germany", "Germany", 0.0, -3.703507, 40.416782, List.of());

        when(cityRepository.findById(1L)).thenReturn(Optional.of(city));
        when(cityRepository.findAverageRatingByCityId(1L)).thenReturn(0.0);
        when(cityMapper.toDTO(city, 0.0)).thenReturn(expected);

        CityDTO result = cityService.getCity(1L);

        assertEquals(expected, result);

        verify(cityRepository).findById(1L);
        verify(cityRepository).findAverageRatingByCityId(1L);
        verify(cityMapper).toDTO(city,0.0);
    }

    @Test
    void testGetCityNotFound(){
        Long id = 0L;

        when(cityRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class, () -> cityService.getCity(id));
    }

    @Captor
    private ArgumentCaptor<List<City>> rankedCitiesCaptor;

    private final Map<String, List<Experience>> categorizedExperiences = new HashMap<>();
    private final User rankingAuthor = new User();

    private City newCity(String name) {
        return new City(name, name + "Country", "", 0.0, 0.0);
    }

    /** Adds an experience to the city and registers it for each of its categories in the fake repository. */
    private void addExperience(City city, float rating, String... categories) {
        Experience experience = new Experience("title", "description", rating, LocalDate.now(),
                List.of(categories), city, rankingAuthor, null, null, null);
        city.getExperiences().add(experience);
        for (String category : categories) {
            categorizedExperiences
                    .computeIfAbsent(categoryKey(city.getName(), city.getCountry(), category), k -> new ArrayList<>())
                    .add(experience);
        }
    }

    /** Adds experiences that count for the city total but are not returned in any category query. */
    private void padTotalExperiencesTo(City city, int total) {
        while (city.getExperiences().size() < total) {
            city.getExperiences().add(new Experience("pad", "pad", 5.0F, LocalDate.now(),
                    List.of("Culture"), city, rankingAuthor, null, null, null));
        }
    }

    /** 3 experiences with the same rating in every category -> 100% coverage, 24 experiences. */
    private void withFullCoverage(City city, float rating) {
        for (Category category : Category.values()) {
            for (int i = 0; i < 3; i++) {
                addExperience(city, rating, category.name());
            }
        }
    }

    private String categoryKey(String name, String country, String category) {
        return name + "|" + country + "|" + category;
    }

    private List<City> rank(City... cities) {
        lenient().when(cityRepository.findAll()).thenReturn(List.of(cities));
        lenient().when(cityRepository.getCityExperiencesOfACategory(any(String.class), any(String.class), any(Category.class)))
                .thenAnswer(invocation -> categorizedExperiences.getOrDefault(
                        categoryKey(invocation.getArgument(0), invocation.getArgument(1),
                                ((Category) invocation.getArgument(2)).name()),
                        List.of()));
        lenient().when(cityMapper.toSimpleDTOs(any())).thenReturn(List.of());

        cityService.getCityRanking();

        verify(cityMapper).toSimpleDTOs(rankedCitiesCaptor.capture());
        return rankedCitiesCaptor.getValue();
    }

    @ParameterizedTest(name = "{0} experiences -> reliability {1}")
    @CsvSource({
            "-1, 0.0", "0, 0.0", "5, 0.15", "10, 0.3", "15, 0.45", "20, 0.6", "25, 0.7",
            "30, 0.8", "40, 0.85", "50, 0.9", "75, 0.925", "100, 0.95", "101, 0.95", "1000, 0.95"
    })
    void testQuantityReliabilityTable(int experiences, double expected) throws Exception {
        Method method = CityService.class.getDeclaredMethod("getQuantityReliability", int.class);
        method.setAccessible(true);

        double result = (Double) method.invoke(cityService, experiences);

        assertEquals(expected, result, 1e-9);
    }

    @Test
    void testQuantityReliabilityIsMonotonic() throws Exception {
        Method method = CityService.class.getDeclaredMethod("getQuantityReliability", int.class);
        method.setAccessible(true);

        double previous = 0.0;
        for (int n = 0; n <= 150; n++) {
            double current = (Double) method.invoke(cityService, n);
            assertTrue(current >= previous, "Reliability decreased at n=" + n);
            previous = current;
        }
    }

    @Test
    void testGetCityRankingNoCities() {
        List<City> ranking = rank();

        assertTrue(ranking.isEmpty());
    }

    @Test
    void testGetCityRankingSkipsCityWithoutExperiences() {
        City empty = newCity("Empty");
        City valid = newCity("Valid");
        withFullCoverage(valid, 8.0F);

        List<City> ranking = rank(empty, valid);

        assertEquals(List.of(valid), ranking);
    }

    @Test
    void testGetCityRankingQueriesEveryCategory() {
        City city = newCity("Rome");
        withFullCoverage(city, 8.0F);

        rank(city);

        verify(cityRepository, times(Category.values().length))
                .getCityExperiencesOfACategory(any(String.class), any(String.class), any(Category.class));
    }

    @Test
    void testGetCityRankingHigherRatingFirst() {
        City good = newCity("Good");
        City bad = newCity("Bad");
        withFullCoverage(good, 9.0F);
        withFullCoverage(bad, 6.0F);

        List<City> ranking = rank(bad, good);

        assertEquals(List.of(good, bad), ranking);
    }

    @Test
    void testGetCityRankingMoreExperiencesFirst() {
        City lotsOfData = newCity("LotsOfData");
        City littleData = newCity("LittleData");
        withFullCoverage(lotsOfData, 8.0F);
        withFullCoverage(littleData, 8.0F);
        padTotalExperiencesTo(lotsOfData, 50);
        padTotalExperiencesTo(littleData, 24);

        List<City> ranking = rank(littleData, lotsOfData);

        assertEquals(List.of(lotsOfData, littleData), ranking);
    }

    @Test
    void testGetCityRankingCoverageBeatsRawRating() {
        City fullCoverage = newCity("FullCoverage");
        withFullCoverage(fullCoverage, 7.0F);

        City oneCategory = newCity("OneCategory");
        for (int i = 0; i < 3; i++) {
            addExperience(oneCategory, 10.0F, "Culture");
        }
        padTotalExperiencesTo(oneCategory, 24);

        List<City> ranking = rank(oneCategory, fullCoverage);

        assertEquals(List.of(fullCoverage, oneCategory), ranking);
    }

    @Test
    void testGetCityRankingFewExperiencesShrunkTowardsNeutral() {
        City solid = newCity("Solid");
        for (int i = 0; i < 3; i++) {
            addExperience(solid, 10.0F, "Culture");
        }
        padTotalExperiencesTo(solid, 30);

        City single = newCity("Single");
        addExperience(single, 10.0F, "Culture");
        padTotalExperiencesTo(single, 30);

        List<City> ranking = rank(single, solid);

        assertEquals(List.of(single, solid), ranking);
    }

    @Test
    void testGetCityRankingNeutralCityAboveLowRatedCity() {
        City neutral = newCity("Neutral");
        addExperience(neutral, 9.0F, "Culture");
        addExperience(neutral, 9.0F, "Culture"); // 2 experiences -> not covered -> coverage 0 -> score 5

        City terrible = newCity("Terrible");
        withFullCoverage(terrible, 2.0F); // score below 5

        List<City> ranking = rank(terrible, neutral);

        assertEquals(List.of(neutral, terrible), ranking);
    }

    @Test
    void testGetCityRankingPenalisesUnbalancedCategories() {
        City uniform = newCity("Uniform");
        withFullCoverage(uniform, 8.0F);

        City unbalanced = newCity("Unbalanced");
        for (Category category : Category.values()) {
            float rating = (category == Category.Accommodation) ? 3.0F : 8.0F;
            for (int i = 0; i < 3; i++) {
                addExperience(unbalanced, rating, category.name());
            }
        }

        List<City> ranking = rank(unbalanced, uniform);

        assertEquals(List.of(uniform, unbalanced), ranking);
    }

    @Test
    void testGetCityRankingTiesKeepOriginalOrder() {
        City first = newCity("First");
        City second = newCity("Second");
        City third = newCity("Third");
        withFullCoverage(first, 8.0F);
        withFullCoverage(second, 8.0F);
        withFullCoverage(third, 8.0F);

        List<City> ranking = rank(first, second, third);

        assertEquals(List.of(first, second, third), ranking);
    }

    @Test
    void testGetCityRankingZeroCoverageCitiesTieAtNeutral() {
        City a = newCity("A");
        City b = newCity("B");
        addExperience(a, 9.0F, "Culture");
        addExperience(a, 9.0F, "Culture");
        addExperience(b, 6.0F, "Culture");
        addExperience(b, 6.0F, "Culture");

        List<City> ranking = rank(a, b);

        assertEquals(List.of(a, b), ranking);
    }

    @Test
    void testGetCityRankingExampleDataset() {
        City paris = newCity("Paris");
        addExperience(paris, 7.8F, "Accommodation", "Studies");
        addExperience(paris, 8.8F, "Culture", "Social_Events");
        addExperience(paris, 8.0F, "Studies", "Personal_Experience");
        addExperience(paris, 8.7F, "Social_Events", "Personal_Experience");

        City rome = newCity("Rome");
        addExperience(rome, 8.8F, "Culture", "Personal_Experience");
        addExperience(rome, 8.4F, "Gastronomy", "Culture");
        addExperience(rome, 8.9F, "Accommodation", "Personal_Experience");
        addExperience(rome, 8.2F, "Social_Events", "Transportation", "Personal_Experience");

        City berlin = newCity("Berlin");
        addExperience(berlin, 7.8F, "Accommodation", "Documentation");
        addExperience(berlin, 8.6F, "Culture", "Personal_Experience");
        addExperience(berlin, 8.0F, "Transportation", "Personal_Experience");
        addExperience(berlin, 8.8F, "Culture", "Personal_Experience");
        addExperience(berlin, 8.1F, "Social_Events", "Studies");
        addExperience(berlin, 8.7F, "Social_Events", "Culture");

        City barcelona = newCity("Barcelona");
        addExperience(barcelona, 7.2F, "Accommodation", "Studies");
        addExperience(barcelona, 9.2F, "Culture", "Social_Events");
        addExperience(barcelona, 7.5F, "Transportation", "Personal_Experience");
        addExperience(barcelona, 9.0F, "Social_Events", "Personal_Experience");
        addExperience(barcelona, 7.8F, "Studies", "Social_Events");
        addExperience(barcelona, 9.4F, "Personal_Experience", "Culture");

        // Hand-calculated scores: Barcelona ~5.0730, Berlin ~5.0598, Rome ~5.0193, Paris 5.0
        List<City> ranking = rank(paris, rome, berlin, barcelona);

        assertEquals(List.of(berlin, barcelona, rome, paris), ranking);
    }

    @Test
    void testFindOrAddCitySuccess(){
        City city = new City("Valencia", null, "Spain", 14.5, 23.1);
        when(cityRepository.findByNameAndCountry("Valencia","Spain")).thenReturn(city);

        City result = cityService.findOrAddCity("Valencia","Spain");

        assertEquals(city, result);
        verify(cityRepository).findByNameAndCountry("Valencia", "Spain");
    }

    @Test
    void testFindOrAddCityNotFound(){
        City city = new City("Valencia", "Spain", null, 14.5, 23.1);
        CityDTO dto = new CityDTO(1L, "Valencia", null, "Spain", 0.0, 23.1, 14.5, new LinkedList<>());

        when(cityRepository.findByNameAndCountry("Valencia","Spain")).thenReturn(null, null, city);
        when(cityRepository.save(any(City.class))).thenReturn(city);
        when(mapService.geoLocateCity("Valencia", "Spain")).thenReturn(new LocationDTO(14.5, 23.1));
        when(cityMapper.toDTO(city, 0.0d)).thenReturn(dto);

        City result = cityService.findOrAddCity("Valencia","Spain");

        assertEquals(city, result);

        verify(cityRepository, times(3)).findByNameAndCountry("Valencia", "Spain");
        verify(mapService).geoLocateCity("Valencia", "Spain");
        verify(cityMapper).toDTO(city, 0.0d);
        verify(cityRepository).save(any(City.class));
    }
}