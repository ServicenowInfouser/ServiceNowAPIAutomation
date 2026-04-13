package api.training;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class APIMethods {	

	    public static void main(String[] args) {
	        // Set Base URI
	        //RestAssured.baseURI = "https://dev350073.service-now.com";

	        // Perform GET request
	        Response response = 
	            given()
	                .baseUri("https://dev350073.service-now.com")
	                .auth().basic("admin", "Iy1dT%lEiG+1")
	                .contentType(ContentType.JSON)// Specify content type
	         		.queryParam("sysparm_fields", "sys_id,number,short_description,description")
					
	            .when()
	                .get("/api/now/table/incident/46b66a40a9fe198101f243dfbc79033d")                 
	            .then()
	                .statusCode(200)                 // Validate status code
	                .body("result.number", equalTo("INC0000009"))      
	                .extract()
	                .response();

	        // Print response
	        System.out.println("Response Body: " + response.asPrettyString());
	        
//	        Response response = 
//		            given()
//		                .baseUri("https://dev350073.service-now.com")
//		                .auth().basic("admin", "Iy1dT%lEiG+1")
//		                .contentType(ContentType.JSON)
//		         		.queryParam("sysparm_fields", "sys_id,number,short_description,description")
//						.body("{ \"short_description\": \"Test incident\", \"description\": \"software\" }")
//		            .when()
//		                .post("/api/now/table/incident")                 
//		            .then()
//		                .statusCode(201)               
//		                    
//		                .extract()
//		                .response();
//
//		        // Print response
//		        System.out.println("Response Body: " + response.asPrettyString());
	    
	}}



