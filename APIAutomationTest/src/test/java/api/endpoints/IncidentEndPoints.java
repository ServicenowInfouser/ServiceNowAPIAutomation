package api.endpoints;

import static io.restassured.RestAssured.given;

import com.aventstack.extentreports.gherkin.model.Then;

import api.payload.Incident;
import api.utilities.EncodeBase64;
import io.restassured.http.ContentType;
import io.restassured.response.Response;


public class IncidentEndPoints extends EncodeBase64 {
	
	public static Response postIncident(Incident payload)
	{
		
		Response response=given()
				 //.auth().basic("admin", "Iy1dT%lEiG+1")
				 //.header("Authorization", "Basic " + EncodeBase64.encodedAuth)
				 .spec(requestSpec)
				 .contentType(ContentType.JSON)
				 .accept(ContentType.JSON)
				 .body(payload)
				 .pathParam("tableName",payload.getTableName())
				 .queryParam("sysparm_fields", "sys_id,number,short_description,description")		 
				 .log().body()
				 .when()
		       .post(Routes.incident_post_url);		
				  
		return response;
	}
	
	
	
	public static Response getIncident(String tableName, String sys_id)
	{
		Response response=given()
				 .spec(requestSpec)
				 .contentType(ContentType.JSON)
				 .accept(ContentType.JSON)
				 .pathParam("tableName", tableName)
				 .pathParam("sys_id",sys_id)
				 .queryParam("sysparm_fields", "sys_id,number,short_description,description")
				 .log().body()
				 .log().uri()
		  .when()
		       .get(Routes.incident_get_url);
		
		
		return response;
	}
	
	public static Response putIncident(String sys_id,Incident payload)
	{
		
		Response response=given()
				 //.auth().basic("admin", "Iy1dT%lEiG+1")
				 //.header("Authorization", "Basic " + EncodeBase64.encodedAuth)
				 .spec(requestSpec)
				 .contentType(ContentType.JSON)
				 .accept(ContentType.JSON)	
				 .body(payload)
				 .pathParam("tableName",payload.getTableName())
				 .pathParam("sys_id",sys_id)				 
				 .queryParam("sysparm_fields", "sys_id,number,short_description,description")		 
				 .log().body()
				 .when()
		       .put(Routes.incident_put_url);		
				  
		return response;
	}
	
	public static Response deleteIncident(String tableName, String sys_id)
	{
		Response response=given()
				 .spec(requestSpec)
				 .contentType(ContentType.JSON)
				 .accept(ContentType.JSON)
				 .pathParam("tableName", tableName)
				 .pathParam("sys_id",sys_id)
				 //.queryParam("sysparm_fields", "sys_id,number,short_description,description")
				 //.log().body()
				 .log().uri()
		  .when()
		       .delete(Routes.incident_delete_url);
		
		
		return response;
	}

}
