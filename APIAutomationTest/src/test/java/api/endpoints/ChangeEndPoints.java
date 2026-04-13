package api.endpoints;
import static io.restassured.RestAssured.given;

import api.payload.Change;

import api.utilities.EncodeBase64;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class ChangeEndPoints extends EncodeBase64{
	public static Response postChange(Change payload)
    {
        
        Response response=given()
                 //.auth().basic("admin", "Iy1dT%lEiG+1")
                 //.header("Authorization", "Basic " + EncodeBase64.encodedAuth)
                 .spec(requestSpec)
                 .contentType(ContentType.JSON)
                 .accept(ContentType.JSON)
                 .body(payload)
                 .pathParam("tableName",payload.getTableName())
                 .queryParam("sysparm_fields", "sys_id,number,short_description,description,type")         
                 .log().body()
                 .when()
               .post(Routes.change_post_url);        
                  
        return response;
    }
	
	public static Response getChange(String tableName, String sys_id)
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
               .get(Routes.change_get_url);
        
        
        return response; 
    }    
    public static Response putChange(String sys_id,Change payload)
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
               .put(Routes.change_put_url);        
                  
        return response;
    }
    public static Response deleteChange(String tableName, String sys_id)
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
               .delete(Routes.change_delete_url);
        
        
        return response;
}
}
