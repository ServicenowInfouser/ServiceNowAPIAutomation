package api.endpoints;

public class Routes {
	
	
	public static String base_url="https://dev350073.service-now.com";
	
	//Incident Module
	
	public static String incident_post_url=base_url+"/api/now/table/{tableName}";	
	public static String incident_get_url=base_url+"/api/now/table/{tableName}/{sys_id}";
	public static String incident_put_url=base_url+"/api/now/table/{tableName}/{sys_id}";
    public static String incident_delete_url=base_url+"/api/now/table/{tableName}/{sys_id}";

	//Problem Module
}

