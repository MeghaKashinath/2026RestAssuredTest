package DAY1;


import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;


public class Httprequres {
	
	
	int id;
	//@Test(priority=1)
	void getUsers()
	
	{
		given()
		.header("x-api-key", "pub_a2429221cf6512cdc9e05455f388dbafe78bea2b68863931774ce8c562394e1a") 
		.when()
		  .get("https://reqres.in/api/users?page=2")
		.then()
		   .statusCode(200)
		   .body("page",equalTo(2))
		   .log().all();
	}
	

	
	//@Test(priority=2)
	void createUsers() {
		
		
		HashMap data=new HashMap();
		data.put("name", "megha");
		data.put("job","IT");
		
		id=given()
		.header("x-api-key", "pub_a2429221cf6512cdc9e05455f388dbafe78bea2b68863931774ce8c562394e1a") 
		.contentType("application/json")
		.body(data)
		
	    .when()
	      .post("https://reqres.in/api/users")
	      .jsonPath().getInt("id");
	      
	
	}	
	    
		
	   // @Test(priority=3)
		void updateUsers() {
			
			
			HashMap data=new HashMap();
			data.put("name", "vinay");
			data.put("job","IT");
			
			given()
			.header("x-api-key", "pub_a2429221cf6512cdc9e05455f388dbafe78bea2b68863931774ce8c562394e1a") 
			.contentType("application/json")
			.body(data)
			
		    .when()
		      .post("https://reqres.in/api/users/"+id)
		      
		    .then()
		      .statusCode(201)
		      .log().all();
		    
		
			
			
			
		
	}
	    
	    @Test(priority=4)
		void deleteuser() {
	    	
	    	given()
			.header("x-api-key", "pub_a2429221cf6512cdc9e05455f388dbafe78bea2b68863931774ce8c562394e1a") 
			
			.when()
			
			 .delete("https://reqres.in/api/users/"+id)
			 
			 .then()
			 
			  .statusCode(204)
			  .log().all();
	    }
	    
	    
	    
	    
	    //query and path parameter
	    

	    @Test(priority=5)
		void pathqueryparam() {
	    	
	    	given()
			.header("x-api-key", "pub_a2429221cf6512cdc9e05455f388dbafe78bea2b68863931774ce8c562394e1a")
			.pathParam("mypath", "users")
			.queryParam("page", 2)
			.queryParam("id", 5)
			
			.when()
			 .get("https://reqres.in/api/{mypath}")
			 
			 .then()
			 .statusCode(200)
			 .log().all();
	    }   
	    
	    
		
		//cookies and headers
	    
	    @Test(priority=6)
		void cookiesTest() {
	    	
	    	Response res=given()
			.header("x-api-key", "pub_a2429221cf6512cdc9e05455f388dbafe78bea2b68863931774ce8c562394e1a")
			.when()
			 .get("https://www.google.com/");
	    	
	    	String Cookies_Val=res.getCookie("AEC");
	    	System.out.print("Cookies_Val");
	    
}	

}
