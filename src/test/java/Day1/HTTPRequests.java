package Day1;


import org.testng.annotations.Test;
//Static packages which need to be imported manually for the three main methods in every test case
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;
// We are going to use these three main methods
/*
 * given() : in this section we keep pre-requisites like content type, set cookies, add auth , add params , set headers info etc....

* when() : in this section we keep requests like get , put , post , patch

* then(): in this section we keep all validations like valid status code , extract response , extract header cookies and response body....

*/

// These are different sections in our automated test case

//We are going to write test case in TestNg Style

public class HTTPRequests {
	
	String id;
	
	//@test is annotation used in testng
	// getUser() is a test method 
	@Test (priority=1)
	void getUser()
	{
		given()
		//here we do not have pre-requisite so ignoring it
		
		.when()
			.get("https://api.restful-api.dev/objects/7")
		
		.then()
			.statusCode(200)
			.body("id",equalTo("7"))
			.log().all(); // to display response in console window
			
	}
	
//	@Test
//	void createUser()
//	{
//		// Inner JSON object
//	    HashMap<String, Object> data = new HashMap<>();
//	    data.put("year", 2019);
//	    data.put("price", 1849.99);
//	    data.put("CPU model", "Intel Core i9");
//	    data.put("Hard disk size", "1 TB");
//	    
//	    //Outer Json object
//		HashMap payload = new HashMap();
//		payload.put("name", "Apple Iphone");
//		payload.put("data", data);
//		given()
//			.contentType("application/json")
//			.body(payload)
//		
//		.when()
//			.post("https://api.restful-api.dev/objects")
//		
//		.then()
//			.statusCode(200)
//			.log().all();
//	}
	
	
	
	//For getting/fetching id from response while create a new object
	@Test(priority=2)
	void createUser()
	{
		// Inner JSON object
	    HashMap<String, Object> data = new HashMap<>();
	    data.put("year", 2019);
	    data.put("price", 1849.99);
	    data.put("CPU model", "Intel Core i9");
	    data.put("Hard disk size", "1 TB");
	    
	    //Outer Json object
		HashMap payload = new HashMap();
		payload.put("name", "Apple Iphone");
		payload.put("data", data);
		
		id=given()
			.contentType("application/json")
			.body(payload)
		
		.when()
			.post("https://api.restful-api.dev/objects")
			.jsonPath().getString("id");
		
	}
	
	@Test(priority=3)
	void updateUser()
	{
		// Inner JSON object
	    HashMap<String, Object> data = new HashMap<>();
	    data.put("year", 2019);
	    data.put("price", 1849.99);
	    data.put("CPU model", "Intel Core i9");
	    data.put("Hard disk size", "1 TB");
	    
	    //Outer Json object
		HashMap payload = new HashMap();
		payload.put("name", "Apple Iphone 16");
		payload.put("data", data);
		
		given()
			.contentType("application/json")
			.body(payload)
		
		.when()
			.put("https://api.restful-api.dev/objects/"+id)
			
			
		.then()
			.statusCode(200)
			.log().all();
			
		
		
	}
	
	@Test(priority=4)
	void deleteUser() 
	{
		given()
		
		.when()
			.delete("https://api.restful-api.dev/objects"+id)
		
		.then()
			.statusCode(404)
			.log().all();
	}
	
	

}
