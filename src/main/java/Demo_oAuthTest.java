package main.java;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import java.util.logging.Logger;

public class Demo_oAuthTest {

	String token;

	@Test(priority = 1)
	public void tokenAPI() {

		Logger logger = Logger.getLogger(Demo_oAuthTest.class.getName());
		logger.info("Token API initiated");
		
		RestAssured.baseURI = "https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token";
		String Response = given()
				.formParams("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
				.formParam("client_secret", "erZOWM9g3UtwNRj340YYaK_W").formParam("grant_type", "client_credentials")
				.formParam("scope", "trust").when().post().then().log().all().assertThat().statusCode(200).extract()
				.asString();

		JsonPath js = new JsonPath(Response);
		token = js.getString("access_token");

	}
	
	@Test(priority=2)
	public void getCourse() {
		Logger logger= Logger.getLogger(Demo_oAuthTest.class.getName());
		logger.info("Get Course API initiated");
		
		System.out.println(token);
		
		RestAssured.baseURI ="https://rahulshettyacademy.com/oauthapi/getCourseDetails";
		
		given().queryParam("access_token",token)
		.when().get().then()
		.log().all().assertThat().statusCode(401);
		
	}

}
