package com.myerasmusjourney.backend.service;

import com.myerasmusjourney.backend.domain.City;
import com.myerasmusjourney.backend.domain.Experience;
import com.myerasmusjourney.backend.dto.CityDTO;
import com.myerasmusjourney.backend.dto.CityFormDTO;
import com.myerasmusjourney.backend.dto.CitySimpleDTO;
import com.myerasmusjourney.backend.dto.LocationDTO;
import com.myerasmusjourney.backend.enumeration.Category;
import com.myerasmusjourney.backend.mapper.CityMapper;
import com.myerasmusjourney.backend.repository.CityRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class CityService {

    public record CityResult(
            CityDTO city,
            boolean created
    ) {}

    @Autowired
    private CityRepository cityRepository;

    @Autowired
    private CityMapper cityMapper;

    @Autowired
    private MapService mapService;

    @Value("${app.ranking.category-reliability-threshold}")
    private int categoryReliabilityThreshold;

    private String formatName(String value){
        if(value == null || value.isEmpty()){
            return value;
        }
        value = value.trim().toLowerCase();
        return Arrays.stream(value.trim().toLowerCase().split("\\s+"))
                .map(word -> Character.toUpperCase(word.charAt(0)) + word.substring(1))
                .collect(Collectors.joining(" "));
    }

    @Transactional
    public CityResult addCity(CityFormDTO cityFormDTO){
        String cityName = formatName(cityFormDTO.name());
        String countryName = formatName(cityFormDTO.country());
        City savedCity = cityRepository.findByNameAndCountry(cityName, countryName);

        if(savedCity != null) return new CityResult(cityMapper.toDTO(savedCity, cityRepository.findAverageRatingByCityId(savedCity.getId())), false);

        Double latitude;
        Double longitude;

        if (cityFormDTO.latitude() == null || cityFormDTO.longitude() == null){
            LocationDTO locationDTO = mapService.geoLocateCity(cityName, countryName);
            longitude = locationDTO.longitude();
            latitude = locationDTO.latitude();
        }
        else{
            longitude = cityFormDTO.longitude();
            latitude = cityFormDTO.latitude();
        }

        City city = new City(cityName, countryName, cityFormDTO.description(), longitude, latitude);
        city = cityRepository.save(city);

        return new CityResult(cityMapper.toDTO(city, 0.0),true);
    }

    public Collection<CitySimpleDTO> getCities() {
        List<City> cities = cityRepository.findAll();
        List<Double>cityRatings = new LinkedList<>();
        for (City city: cities){
            Double rating = cityRepository.findAverageRatingByCityId(city.getId());
            if (rating != null) cityRatings.add(rating);
            else cityRatings.add(0.0);
        }
        return cityMapper.toSimpleDTOs(cities, cityRatings);
    }

    @Transactional
    public CityDTO getCity(Long id) {
        Double averageRating = cityRepository.findAverageRatingByCityId(id);
        return cityMapper.toDTO(findById(id), averageRating);
    }

    public City findById(Long id) {
        return cityRepository.findById(id).orElseThrow(() -> new NoSuchElementException("City not found"));
    }

    public void emptyCities(){
        if (cityRepository.count()>0) cityRepository.deleteAll();
    }

    @Transactional
    public List<CitySimpleDTO> getTrendingCities() {
        List <City> cities = cityRepository.findAll();
        List<Experience> experiences;
        List<Map.Entry<Double, City>> trendingCities = new ArrayList<>();
        HashMap<City, Float> publicationGrowth = new HashMap<>();
        HashMap<City, Float> ratingTrend = new HashMap<>();
        HashMap<City, Integer> nCityExperiences = new HashMap<>();

        int totalExperiences = 0;
        for (City city: cities){
            experiences = cityRepository.findRecentExperiencesOfCity(city.getName(), city.getCountry(), LocalDate.now().minusDays(14),LocalDate.now());
            float totalRecentRating = 0;
            float totalPreviousRating = 0;
            float cityRatingTrend = 0;
            float cityPublicationGrowth = 0;
            int previousExperiences = 0;
            int recentExperiences = 0;

            for(Experience experience: experiences){
                if (experience.getDate().isAfter(LocalDate.now().minusDays(8))){
                    totalRecentRating += experience.getRating();
                    recentExperiences++;
                }
                else{
                    totalPreviousRating += experience.getRating();
                    previousExperiences ++;
                }
            }

            if (!experiences.isEmpty()){
                float recentRating = totalRecentRating/recentExperiences;
                float previousRating = totalPreviousRating/previousExperiences;
                if (previousRating >0) cityRatingTrend = (recentRating/previousRating) - 1;
                else cityRatingTrend = Math.min(1, recentRating);
                if (previousExperiences>0) cityPublicationGrowth =  ((float) recentExperiences /previousExperiences) - 1;
                else cityPublicationGrowth = 1;
            }
            totalExperiences += experiences.size();
            ratingTrend.put(city, Math.max(0, cityRatingTrend));
            publicationGrowth.put(city, Math.max(0, cityPublicationGrowth));
            nCityExperiences.put(city, experiences.size());
        }

        for(City city: cities){
            Double trendingScore = 0.3 * publicationGrowth.get(city) + 0.3 * ((float) nCityExperiences.get(city) /totalExperiences) + 0.4 * ratingTrend.get(city);
            trendingCities.add(Map.entry(trendingScore, city));
        }
        trendingCities.sort(Map.Entry.<Double, City>comparingByKey().reversed());

        List<Double> cityRatings = new LinkedList<>();

        for (Map.Entry<Double, City> entry: trendingCities){
            cityRatings.add(cityRepository.findAverageRatingByCityId(entry.getValue().getId()));
        }

        if(trendingCities.size()>7) {
            return cityMapper.toSimpleDTOs(trendingCities.stream().map(Map.Entry::getValue).toList().subList(0,7), cityRatings.subList(0, 7));
        }

        return cityMapper.toSimpleDTOs(trendingCities.stream().map(Map.Entry::getValue).toList(), cityRatings);
    }

    private Double getQuantityReliability(int nExperiences){
        int superiorLimit;
        int inferiorLimit;
        double superiorReliabilityLimit;
        double inferiorReliabilityLimit;

        if(nExperiences>0 && nExperiences<=10){
            inferiorLimit = 0;
            superiorLimit = 10;
            inferiorReliabilityLimit = 0.0;
            superiorReliabilityLimit = 0.3;
        }
        else if (nExperiences>10 && nExperiences<=20){
            inferiorLimit = 10;
            superiorLimit = 20;
            inferiorReliabilityLimit = 0.3;
            superiorReliabilityLimit = 0.6;
        }
        else if (nExperiences>20 && nExperiences<=30){
            inferiorLimit = 20;
            superiorLimit = 30;
            inferiorReliabilityLimit = 0.6;
            superiorReliabilityLimit = 0.8;
        }
        else if (nExperiences>30 && nExperiences<=50){
            inferiorLimit = 30;
            superiorLimit = 50;
            inferiorReliabilityLimit = 0.8;
            superiorReliabilityLimit = 0.9;
        }
        else if (nExperiences>50 && nExperiences<=100){
            inferiorLimit = 50;
            superiorLimit = 100;
            inferiorReliabilityLimit = 0.9;
            superiorReliabilityLimit = 0.95;
        }
        else if (nExperiences>100){
            return 0.95;
        }
        else{
            return 0.0;
        }

        double reliabilityDifference = superiorReliabilityLimit - inferiorReliabilityLimit;
        double differentiability = superiorLimit - inferiorLimit;

        return inferiorReliabilityLimit + ((nExperiences - inferiorLimit) / (differentiability)) * reliabilityDifference;
    }

    @Transactional
    public List<CitySimpleDTO> getCityRanking() {
        List<City> cities = cityRepository.findAll();
        TreeMap<Double, List<City>> cityRankingMap =  new TreeMap<>(Comparator.reverseOrder());
        for(City city: cities){
            List<Double> categoryAdjustedAverageRating = new LinkedList<>();
            int coveredCategories = 0;
            double totalCategoriesAverage = 0.0;
            int nCategories = 0;

            for(Category category: Category.values()){
                List<Experience> experiences = cityRepository.getCityExperiencesOfACategory(city.getName(), city.getCountry(), category); //get city experiences with a specific category

                if (experiences.isEmpty()) { //no experiences in this categorie? then let's jump to the next one
                    continue;
                }

                Double categoryTotalRating = 0.0;

                for(Experience experience: experiences){ //getting total rating of a specific category
                    categoryTotalRating += experience.getRating();
                }
                //calculate reliability based on how many experiences related to that category has
                double categoryReliability = Math.min((double) experiences.size() / categoryReliabilityThreshold, 1.0);

                //using the reliability and total category rating to calculate the adjusted average rating of the category
                double categoryRating = categoryTotalRating / experiences.size();
                double adjustedCategoryRating = 5 + categoryReliability * (categoryRating - 5);

                //saving the city reliability in this category and adjusted average rating
                categoryAdjustedAverageRating.add(adjustedCategoryRating);
                if (experiences.size() >= categoryReliabilityThreshold) {
                    coveredCategories +=1; //category has a 100% reliability
                }
                totalCategoriesAverage += adjustedCategoryRating;
                nCategories+=1;
            }
            Double cityCoverage = (double) coveredCategories/Category.values().length; //how many categories have a 100% reliability

            if (nCategories == 0) continue;
            double categoriesGlobalRating= totalCategoriesAverage/nCategories;

            double totalDeviation = 0.0;
            for(Double adjustedRating: categoryAdjustedAverageRating){ //calculate the sum of all category deviations
                totalDeviation += Math.pow((adjustedRating-categoriesGlobalRating), 2);
            }

            double adjustedDeviation = Math.sqrt(totalDeviation/categoryAdjustedAverageRating.size()); //square root to get the final city deviation

            double cityAverage = categoriesGlobalRating - 0.5 * adjustedDeviation; //applying penalty for deviation to globalRating

            Double quantityReliability = getQuantityReliability(city.getExperiences().size());
            double finalReliability = quantityReliability * cityCoverage;  //final reliability taking into account the number of experiences and the number of categories covered

            Double rankingPuntuation = 5 + finalReliability * (cityAverage - 5);

            List<City> citiesWithSamePuntuation = cityRankingMap.get(rankingPuntuation);
            if (citiesWithSamePuntuation == null) citiesWithSamePuntuation = new LinkedList<>();
            citiesWithSamePuntuation.add(city);
            cityRankingMap.put(rankingPuntuation, citiesWithSamePuntuation);
        }
        List<City> rankedCityList = new LinkedList<>();

        for(List<City> list: cityRankingMap.values()){
            rankedCityList.addAll(list);
        }

        if(rankedCityList.size()>10) rankedCityList = rankedCityList.subList(0,10);

        return cityMapper.toSimpleDTOs(rankedCityList);
    }

    public City findOrAddCity(String cityName, String country) {
        City city = cityRepository.findByNameAndCountry(cityName, country);
        if (city != null) return city;

        this.addCity(new CityFormDTO(cityName,null, country, null, null));
        return cityRepository.findByNameAndCountry(cityName, country);
    }
}
