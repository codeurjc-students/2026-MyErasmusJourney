package com.myerasmusjourney.backend.e2e;

import org.json.JSONException;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.Matchers.equalTo;

@Tag("e2e")
public class LocationsTest extends AuthenticatedE2ETest{

    @Test
    void testAutofillAddress() throws JSONException {
        obtainToken("exampleuser1@email.com");
        given()
                .param("text", "Calle de la Princesa, Madrid")
                .cookie("AuthToken", this.token)
                .when()
                .get("/api/v2/locations/autocomplete")
                .then()
                .statusCode(200)
                .body("", hasSize(greaterThan(1)))
                .body("[1].address", equalTo("Calle de la Princesa, Moncloa-Aravaca, Madrid, Community of Madrid, Spain"))
                .body("[0].city", equalTo("Madrid"))
                .body("[0].country", equalTo("Spain"));
    }

    @Test
    void testAutofillAddressWithoutAuthentication(){
        given()
                .param("text", "Plaza España")
                .when()
                .get("/api/v2/locations/autocomplete")
                .then()
                .statusCode(401);
    }
}
