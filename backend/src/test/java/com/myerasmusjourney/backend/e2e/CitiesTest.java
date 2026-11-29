package com.myerasmusjourney.backend.e2e;

import org.json.JSONException;
import org.json.JSONObject;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;
import io.restassured.response.Response;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

@Tag("e2e")
public class CitiesTest extends AuthenticatedE2ETest {

    @Test
    void testAddingCitySuccessfully() throws JSONException {
        JSONObject body = new JSONObject();
        body.put("name", "Madrid");
        body.put("country", "Spain");
        body.put("description", "Capital of Spain");
        body.put("longitude", -3.703507);
        body.put("latitude", 40.416782);

        obtainToken("testadmin@email.com");

        Response response = given()
                .cookie("AuthToken", this.token)
                .contentType("application/json")
                .body(body.toString())
                .when()
                .post("/api/v2/cities/");

        double longitude = response.jsonPath().getDouble("longitude");
        double latitude = response.jsonPath().getDouble("latitude");

        assertEquals(-3.703507, longitude, 0.000001);
        assertEquals(40.416782, latitude, 0.000001);
    }

    @Test
    void testAddingCitySuccessfullyWithoutCoordinates() throws JSONException {
        JSONObject body = new JSONObject();
        body.put("name", "Valencia");
        body.put("country", "Spain");
        body.put("description", "City in Spain");
        body.put("longitude", null);
        body.put("latitude", null);

        obtainToken("testadmin@email.com");

        given()
                .cookie("AuthToken", this.token)
                .contentType("application/json")
                .body(body.toString()).
                when()
                .post("/api/v2/cities/")
                .then()
                .statusCode(201)
                .body("id", greaterThan(0))
                .body("name", equalTo(body.get("name")))
                .body("country", equalTo(body.get("country")))
                .body("longitude", notNullValue())
                .body("latitude", notNullValue());
    }

    @Test
    void testAddingCitiesWithSameNameDifferentCountry() throws JSONException {
        JSONObject germanCity = new JSONObject();
        germanCity.put("name", "Munich");
        germanCity.put("country", "Germany");
        germanCity.put("description", "City of Germany");

        obtainToken("testadmin@email.com");

        given()
                .cookie("AuthToken", this.token)
                .contentType("application/json")
                .body(germanCity.toString()).
                when()
                .post("/api/v2/cities/")
                .then()
                .statusCode(201)
                .body("id", greaterThan(0))
                .body("name", equalTo(germanCity.get("name")))
                .body("country", equalTo(germanCity.get("country")));

        JSONObject otherCity = new JSONObject();
        otherCity.put("name", "Munich");
        otherCity.put("country", "Italy");
        otherCity.put("description", "Made up city");

        given()
                .cookie("AuthToken", this.token)
                .contentType("application/json")
                .body(otherCity.toString()).
                when()
                .post("/api/v2/cities/")
                .then()
                .statusCode(201)
                .body("id", greaterThan(0))
                .body("name", equalTo(otherCity.get("name")))
                .body("country", equalTo(otherCity.get("country")));
    }

    @Test
    void testAddingTwoTimesSameCity() throws JSONException {
        JSONObject body = new JSONObject();
        body.put("name", "Kiev");
        body.put("country", "Ucraine");
        body.put("description", "Capital of Germany");

        obtainToken("testadmin@email.com");

        given()
                .cookie("AuthToken", this.token)
                .contentType("application/json")
                .body(body.toString()).
                when()
                .post("/api/v2/cities/")
                .then()
                .statusCode(201)
                .body("id", greaterThan(0))
                .body("name", equalTo(body.get("name")))
                .body("country", equalTo(body.get("country")));

        given()
                .cookie("AuthToken", this.token)
                .contentType("application/json")
                .body(body.toString()).
                when()
                .post("/api/v2/cities/")
                .then()
                .statusCode(200)
                .body("id", greaterThan(0))
                .body("name", equalTo(body.get("name")))
                .body("country", equalTo(body.get("country")));
    }

    @Test
    void testAddingCityWithoutAdmin() throws JSONException {
        JSONObject body = new JSONObject();
        body.put("name", "Madrid");
        body.put("country", "Spain");
        body.put("description", "Capital of Spain");

        obtainToken("test@email.com");

        given()
                .cookie("AuthToken", this.token)
                .contentType("application/json")
                .body(body.toString()).
                when()
                .post("/api/v2/cities/")
                .then()
                .statusCode(403);
    }

    @Test
    void testGetTrendingCities(){
        when()
                .get("/api/v2/cities/trending")
                .then()
                .statusCode(200)
                .contentType("application/json")
                .body("", hasSize(greaterThan(0)))
                .body("", hasSize(lessThan(8)))
                .body("[0].id", notNullValue())
                .body("[0].name", notNullValue())
                .body("[0].country", notNullValue())
                .body("[0].description", notNullValue())
                .body("[0].longitude", notNullValue())
                .body("[0].latitude", notNullValue())
                .body("[0].averageRating", greaterThanOrEqualTo(0.0F));
    }

    @Test
    void testGetCities() {

        when()
                .get("/api/v2/cities/")
                .then()
                .statusCode(200)
                .contentType("application/json")
                .body("", hasSize(greaterThan(0)))
                .body("[0].id", notNullValue())
                .body("[0].name", notNullValue())
                .body("[0].country", notNullValue())
                .body("[0].description", notNullValue())
                .body("[0].longitude", notNullValue())
                .body("[0].latitude", notNullValue())
                .body("[0].averageRating", greaterThanOrEqualTo(0.0F));
    }

    @Test
    void testGetCity() {

        when()
                .get("/api/v2/cities/1")
                .then()
                .statusCode(200)
                .contentType("application/json")
                .body("id", equalTo(1))
                .body("name", notNullValue())
                .body("country", notNullValue())
                .body("description", notNullValue())
                .body("averageRating", greaterThan(0.0F))
                .body("experiences", hasSize(greaterThan(0)));
    }

    @Test
    void testGetCityNotFound() {

        when()
                .get("/api/v2/cities/0")
                .then()
                .statusCode(404);
    }

    @Test
    void testGeolocateCity() throws JSONException {

        obtainToken("testadmin@email.com");

        given()
                .cookie("AuthToken", this.token)
                .param("city", "Madrid")
                .param("country", "Spain")
                .when()
                .get("/api/v2/cities/geolocate")
                .then()
                .statusCode(200)
                .body("longitude", notNullValue())
                .body("latitude", notNullValue());
    }

    @Test
    void testGetCityRanking() {

        given()
                .cookie("AuthToken", this.token)
                .param("city", "Madrid")
                .param("country", "Spain")
                .when()
                .get("/api/v2/cities/ranking")
                .then()
                .statusCode(200)
                .body("", hasSize(greaterThan(0)))
                .body("", hasSize(lessThan(11)))
                .body("[0].id", equalTo(4))
                .body("[0].name", equalTo("Barcelona"))
                .body("[0].country", equalTo("Spain"))
                .body("[0].description", notNullValue())
                .body("[0].longitude", notNullValue())
                .body("[0].latitude", notNullValue())
                .body("[0].averageRating", nullValue());
    }
}
