package com.BaseTest;

import org.testng.annotations.BeforeClass;

import io.restassured.RestAssured;

public class B01BaseURI {

	@BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";
    }
}
