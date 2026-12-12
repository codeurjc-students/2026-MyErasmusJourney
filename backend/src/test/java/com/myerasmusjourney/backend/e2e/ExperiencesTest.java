package com.myerasmusjourney.backend.e2e;


import com.myerasmusjourney.backend.dto.ExperienceDTO;
import com.myerasmusjourney.backend.enumeration.Category;
import io.restassured.response.Response;
import org.hamcrest.Matchers;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;
import static org.hamcrest.Matchers.*;

@Tag("e2e")
class ExperiencesTest extends AuthenticatedE2ETest {

    private ExperienceDTO postExperience() throws JSONException {
        JSONArray categories = new JSONArray();
        categories.put("Transportation");
        categories.put("Studies");

        JSONObject body = new JSONObject();
        body.put("title", "Experience");
        body.put("city", "Copenhagen");
        body.put("country", "Denmark");
        body.put("description", "Whatever user wants");
        body.put("rating", 5.2F);
        body.put("categories", categories);
        body.put("date", LocalDate.of(2022, 1, 13));
        body.put("location", "Rådhuspladsen 1, 1553 København, Dinamarca");


        Response response = given()
                .cookie("AuthToken", this.token)
                .contentType("application/json")
                .body(body.toString()).
                when()
                .post("/api/v2/experiences/");

        return response.getBody().as(ExperienceDTO.class);
    }

    @Test
    void testGetExperiences() {

        when()
                .get("/api/v2/experiences/?page=0&size=3")
                .then()
                .statusCode(200)
                .contentType("application/json")
                .body("content", hasSize(greaterThan(0)))
                .body("content", hasSize(lessThanOrEqualTo(3)))
                .body("content[0].id", notNullValue())
                .body("content[0].date", notNullValue())
                .body("content[0].rating", notNullValue())
                .body("content[0].title", notNullValue())
                .body("content[0].categories", notNullValue())
                .body("content[0].description", notNullValue())
                .body("content[0].authorName", notNullValue())
                .body("content[0].authorImageId", notNullValue())
                .body("content[0].latitude", notNullValue())
                .body("content[0].longitude", notNullValue());
    }

    @Test
    void testGetCategories() {

        when()
                .get("/api/v2/experiences/categories")
                .then()
                .statusCode(200)
                .contentType("application/json")
                .body("", hasSize(greaterThan(0)))
                .body("[0]", equalTo(Category.Accommodation.toString()))
                .body("[1]", equalTo(Category.Culture.toString()))
                .body("[2]", equalTo(Category.Documentation.toString()))
                .body("[3]", equalTo(Category.Gastronomy.toString()))
                .body("[4]", equalTo(Category.Personal_Experience.toString()));
    }

    @Test
    void testPostExperience() throws JSONException {
        JSONArray categories = new JSONArray();
        categories.put("Transportation");
        categories.put("Studies");

        JSONObject body = new JSONObject();
        body.put("title", "Experience");
        body.put("city", "Copenhagen");
        body.put("country", "Denmark");
        body.put("description", "Whatever user wants");
        body.put("rating", 5.2F);
        body.put("categories", categories);
        body.put("date", LocalDate.of(2022, 1, 13));
        body.put("location", "Rådhuspladsen 1, 1553 København, Dinamarca");


        obtainToken("test@email.com");

        given()
                .cookie("AuthToken", this.token)
                .contentType("application/json")
                .body(body.toString()).
                when()
                .post("/api/v2/experiences/")
                .then()
                .statusCode(201)
                .body("id", greaterThan(0))
                .body("title", equalTo(body.get("title")))
                .body("description", equalTo(body.get("description")))
                .body("rating", equalTo(5.2F))
                .body("city.id", equalTo(1))
                .body("date", equalTo(LocalDate.of(2022, 1, 13).toString()))
                .body("categories", hasSize(2));
    }

    @Test
    void testPostExperienceWithoutAuthentication() throws JSONException {
        JSONArray categories = new JSONArray();
        categories.put("Transportation");
        categories.put("Studies");

        JSONObject body = new JSONObject();
        body.put("title", "Experience");
        body.put("city", "Copenhagen");
        body.put("country", "Denmark");
        body.put("description", "Whatever user wants");
        body.put("rating", 5.2F);
        body.put("categories", categories);
        body.put("date", LocalDate.of(2022, 1, 13).toString());


        given()
                .cookie("AuthToken", this.token)
                .contentType("application/json")
                .body(body.toString()).
                when()
                .post("/api/v2/experiences/")
                .then()
                .statusCode(401);
    }

    @Test
    void testPostExperienceWithoutSavedCity() throws JSONException {
        JSONArray categories = new JSONArray();
        categories.put("Transportation");
        categories.put("Studies");

        JSONObject body = new JSONObject();
        body.put("title", "Experience");

        body.put("city", "Toledo");
        body.put("country", "Spain");
        body.put("description", "Whatever user wants");
        body.put("rating", 5.2F);
        body.put("categories", categories);
        body.put("date", JSONObject.NULL);
        body.put("location", "Calle Real del Arrabal, 26, 45003 Toledo");

        obtainToken("test@email.com");

        given()
                .cookie("AuthToken", this.token)
                .contentType("application/json")
                .body(body.toString()).
                when()
                .post("/api/v2/experiences/")
                .then()
                .statusCode(201)
                .body("id", greaterThan(0))
                .body("title", equalTo(body.get("title")))
                .body("description", equalTo(body.get("description")))
                .body("rating", equalTo(5.2F))
                .body("city.id", greaterThan(0))
                .body("date", equalTo(LocalDate.now().toString()))
                .body("categories", hasSize(2));
    }

    @Test
    void testGetExperienceById() {

        when()
                .get("/api/v2/experiences/1")
                .then()
                .statusCode(200)
                .contentType("application/json")
                .body("id", equalTo(1))
                .body("date", notNullValue())
                .body("rating", notNullValue())
                .body("title", notNullValue())
                .body("categories", notNullValue())
                .body("categories", hasSize(greaterThan(0)))
                .body("categories", hasSize(lessThanOrEqualTo(3)))
                .body("description", notNullValue())
                .body("author", notNullValue())
                .body("city", notNullValue());
    }

    @Test
    void testGetExperienceByIdNotFound() {

        when()
                .get("/api/v2/experiences/0")
                .then()
                .statusCode(404);
    }

    @Test
    void testDeleteExperienceByIdSuccess(){
        ExperienceDTO experienceDTO;

        try {
            obtainToken("exampleuser1@email.com");
            experienceDTO = postExperience();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }


        given()
                .cookie("AuthToken", this.token)
                .when()
                .delete("/api/v2/experiences/"+experienceDTO.id())
                .then()
                .statusCode(200)
                .contentType("application/json")
                .body("id", equalTo(experienceDTO.id().intValue()))
                .body("description", equalTo(experienceDTO.description()))
                .body("date", equalTo(experienceDTO.date().toString()))
                .body("rating", equalTo(experienceDTO.rating()));
    }

    @Test
    void testDeleteExperienceByAdmin(){
        ExperienceDTO experienceDTO;

        try {
            obtainToken("exampleuser1@email.com");
            experienceDTO = postExperience();
            obtainToken("testadmin@email.com");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        given()
                .cookie("AuthToken", this.token)
                .when()
                .delete("/api/v2/experiences/"+experienceDTO.id())
                .then()
                .statusCode(200)
                .contentType("application/json")
                .body("id", equalTo(experienceDTO.id().intValue()))
                .body("description", equalTo(experienceDTO.description()))
                .body("date", equalTo(experienceDTO.date().toString()))
                .body("rating", equalTo(experienceDTO.rating()));
    }

    @Test
    void testDeleteExperienceByIdFails(){
        try {
            obtainToken("test@email.com");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        given()
                .cookie("AuthToken", this.token)
                .when()
                .delete("/api/v2/experiences/1")
                .then()
                .statusCode(403);
    }

    @Test
    void testDeleteExperienceWithoutAuthentication(){

        given()
                .when()
                .delete("/api/v2/experiences/1")
                .then()
                .statusCode(401);
    }

    @Test
    void testFilterWithoutCategories(){
        given()
            .param("cityName", "Paris")
            .param("maxRating", 9)
            .param("size", 6)
        .when()
            .get("/api/v2/experiences/")
            .then()
                .statusCode(200)
                .body("content", hasSize(greaterThan(0)))
                .body("page.number", equalTo(0))
                .body("page.size", equalTo(6))
                .body("page.totalElements", equalTo(4));
    }

    @Test
    void testFilterWithCategories(){
        given()
                .param("from", LocalDate.now().minusMonths(5).toString())
                .param("categories", List.of("Studies"))
                .param("size", 6)
                .when()
                .get("/api/v2/experiences/")
                .then()
                .statusCode(200)
                .body("content", hasSize(greaterThan(0)))
                .body("page.number", equalTo(0))
                .body("page.size", equalTo(6))
                .body("page.totalElements", equalTo(8));

    }

    @Test
    void testAddMultimedia() {
        try {
            this.obtainToken("exampleuser1@email.com");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        given()
                .cookie("AuthToken", this.token)
                .multiPart("multipartFileList", "image.jpg", "fake image content".getBytes(), "image/jpeg")
                .multiPart("multipartFileList", "image.png", "fake image content".getBytes(), "image/png")
                .when().post("/api/v2/experiences/1/multimedia")
                .then().statusCode(201)
                .body("$", Matchers.hasSize(Matchers.greaterThan(0)))
                .body("[0].contentType", Matchers.equalTo("image/jpeg"))
                .body("[1].contentType", Matchers.equalTo("image/png"));
    }

    @Test
    void testAddMultimediaWithWrongAuthentication() {
        try {
            this.obtainToken("exampleuser2@email.com");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        given()
                .cookie("AuthToken", this.token)
                .multiPart("multipartFileList", "image.jpg", "fake image content".getBytes(), "image/jpeg")
                .multiPart("multipartFileList", "image.png", "fake image content".getBytes(), "image/png")
                .when().post("/api/v2/experiences/1/multimedia")
                .then()
                .statusCode(403);
    }

    @Test
    void testAddMultimediaWithWrongContentType() {
        try {
            this.obtainToken("exampleuser1@email.com");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        given()
                .cookie("AuthToken", this.token)
                .multiPart("multipartFileList", "image.jpg", "fake image content".getBytes(), "image/jpeg")
                .multiPart("multipartFileList", "image.png", "fake image content".getBytes(), "image/whatever")
                .when()
                .post("/api/v2/experiences/1/multimedia")
                .then()
                .statusCode(415);
    }
}