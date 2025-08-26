package com.nttdata.steps;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.ResponseSpecification;
import org.junit.Assert;

public class ConsultarMascota {

    private String URL_BASE;
    Response response;

    public String getURL_BASE() {
        return URL_BASE;
    }

    public void setURL_BASE(String URL_BASE) {
        this.URL_BASE = URL_BASE;
    }

    public void validarStatusCode(int statusCodeEsperado) {
        //Assert.assertEquals("No cumple", "200", "200");
        Assert.assertEquals("Status Code", statusCodeEsperado, response.statusCode());
    }

    public void validardatosorden(String status, String complete, int quantity) {
        Assert.assertEquals("Comparacion de datos", status+complete+quantity,
                response.jsonPath().getString("status")+
                        response.jsonPath().getString("complete")+
                        response.jsonPath().getString("quantity"));

    }

    public void envioOrdendecompra(int petId, int quantity) {
        response = RestAssured
                .given()
                .contentType("application/json")
                .relaxedHTTPSValidation()
                .baseUri(this.URL_BASE)
                .body("{\n" +
                        "  \"id\": 0,\n" +
                        "  \"petId\": " + petId + ",\n" +
                        "  \"quantity\": " + quantity + ",\n" +
                        "  \"shipDate\": \"2025-08-26T22:16:40.850Z\",\n" +
                        "  \"status\": \"placed\",\n" +
                        "  \"complete\": true\n" +
                        "}")
                .when()
                .post("/store/order")
                .then()
                .extract().response();
    }

    public void consultoordendecompra(int arg0) {
        response = RestAssured
                .given()
                .contentType("application/json")
                .relaxedHTTPSValidation()
                .baseUri(this.URL_BASE)
                .when()
                .log().all()
                .get("/store/order/" + arg0)
                .then()
                .extract().response();
    }

    public void validocuerpodeorden() {
        Assert.assertNotEquals("Comparacion de complete", "0", response.jsonPath().getString("quantity"));
    }
}
