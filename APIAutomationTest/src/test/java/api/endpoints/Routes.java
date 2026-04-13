package api.endpoints;

public class Routes {
	
	
	public static String base_url="https://dev350073.service-now.com";
	
	//Incident Module
	
	public static String incident_post_url=base_url+"/api/now/table/{tableName}";	
	public static String incident_get_url=base_url+"/api/now/table/{tableName}/{sys_id}";
	public static String incident_put_url=base_url+"/api/now/table/{tableName}/{sys_id}";
    public static String incident_delete_url=base_url+"/api/now/table/{tableName}/{sys_id}";

//Change Modules
    
    public static String change_post_url=base_url+"/api/now/table/{tableName}";    
    public static String change_get_url=base_url+"/api/now/table/{tableName}/{sys_id}";
    public static String change_put_url=base_url+"/api/now/table/{tableName}/{sys_id}";
    public static String change_delete_url=base_url+"/api/now/table/{tableName}/{sys_id}";
    
   //Problem Module
    
    public static String problem_post_url=base_url+"/api/now/table/{tableName}";
    public static String problem_get_url=base_url+"/api/now/table/{tableName}/{sys_id}";
    public static String problem_put_url=base_url+"/api/now/table/{tableName}/{sys_id}";
    public static String problem_delete_url=base_url+"/api/now/table/{tableName}/{sys_id}";
    public static String user_get_url=base_url+"/api/now/table/sys_user";
}

