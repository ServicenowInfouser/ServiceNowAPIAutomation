package api.endpoints;

import static io.restassured.RestAssured.given;

import api.payload.Incident;
import api.payload.Problem;
import api.utilities.EncodeBase64;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class ProblemEndPoints extends EncodeBase64 {
	
	public static Response postProblem(Problem payload)
	{
		
		Response response=given()
				 //.auth().basic("admin", "Iy1dT%lEiG+1")
				 //.header("Authorization", "Basic " + EncodeBase64.encodedAuth)
				 .spec(requestSpec)
				 .contentType(ContentType.JSON)
				 .accept(ContentType.JSON)
				 .body(payload)
				 .pathParam("tableName",payload.getTableName())
				 .queryParam("sysparm_fields", "sys_id,number,short_description,description,category,assigned_to")		 
				 .log().body()
				 .when()
		       .post(Routes.problem_post_url);		
				  
		return response;
	}
	
	public static String resolveSysIdToName(String sys_id) {
		Response res = given()
				.spec(requestSpec)
				 .contentType(ContentType.JSON)
				 .accept(ContentType.JSON).queryParam("sysparm_query", "sys_id=" + sys_id)
				.get(Routes.user_get_url);		
		System.out.println("User Response: " + res.asString());
		return res.jsonPath().getString("result[0].name");
	}
	
	public static Response getProblem(String tableName, String sys_id)
	{
		Response response=given()
				 .spec(requestSpec)
				 .contentType(ContentType.JSON)
				 .accept(ContentType.JSON)
				 .pathParam("tableName", tableName)
				 .pathParam("sys_id",sys_id)
				 .queryParam("sysparm_fields", "sys_id,number,short_description,description,category,assigned_to")
				 .log().body()
				 .log().uri()
		  .when()
		       .get(Routes.problem_get_url);
		
		
		return response;
	}
	
	public static Response putProblem(String sys_id,Problem payload)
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
				 .queryParam("sysparm_fields", "sys_id,number,short_description,description,category,assigned_to")		 
				 .log().body()
				 .when()
		       .put(Routes.problem_put_url);		
				  
		return response;
	}
	
	public static Response deleteProblem(String tableName, String sys_id)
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
		       .delete(Routes.problem_delete_url);
		
		
		return response;
	}

}
