package com.APIScenarios;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.BaseTest.B01BaseURI;
import com.TestPojo.*;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class CurdOperations extends B01BaseURI  {
	
	String id;
	String tokenvalue;
	
  @Test(priority = 1)
  public void CreateBooking() {
	  
	  //PayLoad
	  NestedBooking nest = new NestedBooking();
	   nest.setCheckin("2025-09-09");
	   nest.setCheckout("2025-09-10");
	  
	  PojoCreateBooking payload = new PojoCreateBooking();
	    
	  payload.setFirstname("Aditya");
	  payload.setLastname("Kalura");
	  payload.setTotalprice(1000);
	  payload.setDepositpaid(true);
	  payload.setBookingdates(nest);
	  payload.setAdditionalneeds("Breakfast");
	  
	     Response res = given()
	      .header("Content-Type" , "application/json")
	      .body(payload)
	      .when().post("/booking");
	      
	      res.then().log().all();
	      
	       id = res.jsonPath().getString("bookingid");
	     System.out.println("Booking id is :" + id);
	     
	   int Code =  res.statusCode();
	     Assert.assertEquals(Code, 200);
	     System.out.println("Statuscode Matched : "+ res.getStatusCode());
	     
  }
  
  @Test(priority = 2)
  
     public void getBooking() {
	  
	       Response res =  given()
	           
	                      .when().get("/booking/"+ id);
	           		
	                      res.then().log().body();
	                      
	            String expName =  res.jsonPath().getString("firstname");
	            String ActualName = "Aditya";
	            Assert.assertEquals(expName, ActualName);
	            System.out.println("Name Matched !!!");
	                    	   
	 
  }
    @Test(priority = 3)
    public void CreateToken() {
    	
    	TokenGen auth = new TokenGen();
    	
    	auth.setUsername("admin");
    	auth.setPassword("password123");
    	
    	Response res =  given()
    			        .header("Content-Type" , "application/json")
    			        .body(auth)
    	               .when().post("/auth");
    	                res.then().log().body();
    	
    	tokenvalue =  res.jsonPath().getString("token");
    	System.out.println("TokenValue : " + tokenvalue);
    	
    	
    	
    }
    
    @Test (priority = 4)
    public void UpdateBooking() {
    	
    	//PayLoad
  	  NestedBooking nest = new NestedBooking();
  	   nest.setCheckin("2025-10-25");
  	   nest.setCheckout("2025-11-28");
  	  
  	  PojoCreateBooking payload = new PojoCreateBooking();
  	    
  	  payload.setFirstname("Adiii");
  	  payload.setLastname("Kalura");
  	  payload.setTotalprice(1500);
  	  payload.setDepositpaid(true);
  	  payload.setBookingdates(nest);
  	  payload.setAdditionalneeds("dinner");
    	
    	
  Response res = given()
    	   .header("Content-Type" , "application/json")
    	   .header("Accept" ,  "application/json")
    	   .header("Cookie" ,  "token=" + tokenvalue)
    	   .body(payload)
    	   .when().put("/booking/" + id);
    	   
        res.then().log().body();
        
      String expName =  res.jsonPath().getString("firstname");
      String ActualName = "Adiii";
        Assert.assertEquals(expName, ActualName);
        System.out.println("Name Matched !!!");
    	   
    	
    }
    
    @Test(priority = 5)
    public void delete() {
    	
           Response res =  given()
                .header("Content-Type" , "application/json")
                .header("Cookie" ,  "token=" + tokenvalue)
                .when().delete("/booking" + id);
                
           res.then().log().body();
           
           int Code = res.getStatusCode();
           Assert.assertEquals(Code,res.getStatusCode() , "Not Matched");
           System.out.println("Status Code  : " + res.getStatusCode());
                
    	
    }
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
}
