package api;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ProductApiClient {

    private RequestSpecification reqSpec;

    public ProductApiClient() {
        reqSpec = new RequestSpecBuilder()
                .setBaseUri("https://dummyjson.com")
                .addHeader("Content-Type", "application/json")
                .build();
    }

    // 1. GET All Products & Parse with JsonPath
    public int getProductsListStatusAndCount() {
        Response response = RestAssured.given()
                .spec(reqSpec)
                .when()
                .get("/products")
                .then()
                .extract().response();

        JsonPath js = new JsonPath(response.body().asString());
        return js.getList("products").size();
    }

    // 2. Search Product using queryParam + Jackson ObjectMapper Serialization
    public String searchProductViaApi(String productName) throws Exception {
        ProductRequestPOJO pojo = new ProductRequestPOJO(productName);

        // Jackson ObjectMapper Serialization (Java POJO -> JSON String)
        ObjectMapper mapper = new ObjectMapper();
        String jsonPayload = mapper.writeValueAsString(pojo);
        System.out.println("Serialized JSON Payload: " + jsonPayload);

        Response response = RestAssured.given()
                .spec(reqSpec)
                .queryParam("q", pojo.getSearch_product())
                .when()
                .get("/products/search")
                .then()
                .extract().response();

        JsonPath js = new JsonPath(response.body().asString());
        return js.getString("products[0].title");
    }
}
