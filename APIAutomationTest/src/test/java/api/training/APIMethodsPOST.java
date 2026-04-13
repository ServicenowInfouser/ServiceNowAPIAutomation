package api.training;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class APIMethodsPOST {
	
	public static void main(String[] args) {
	
    Response response = 
    given()
        .baseUri("https://dev350073.service-now.com")
        .auth().basic("admin", "Iy1dT%lEiG+1")
        .contentType(ContentType.JSON)
 		.queryParam("sysparm_fields", "sys_id,number,short_description,description")
		.body("{ \"short_description\": \"Test incident\", \"description\": \"software\" }")
    .when()
        .post("/api/now/table/incident")                 
    .then()
        .statusCode(201)               
            
        .extract()
        .response();

// Print response
   System.out.println("Response Body: " + response.asPrettyString());

}}
