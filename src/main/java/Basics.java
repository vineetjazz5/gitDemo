package main.java;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;

import files.payload1;

public class Basics {

	public static void main(String[] args) {

	

		RestAssured.baseURI = "https://rahulshettyacademy.com/";

		String res = given().header("Content-Type", "application/json").queryParam("key", "click1223")
				.body(payload1.AddPlaces()).when().post("maps/api/place/add/json").then().log().all().assertThat()
				.statusCode(200).body("scope", equalTo("APP")).header("Server", "Apache/2.4.52 (Ubuntu)")
				.header("Content-Type", "application/json;charset=UTF-8").extract().response().asString();

		System.out.println("******************************");
		System.out.println(res);

		JsonPath js = new JsonPath(res);
		
		String PlaceID = js.getString("place_id");
		String NewAddress = "Summer Walk, Africa";
		System.out.println("Place Id is :" + PlaceID);
		System.out.println("*************UPdate Place API Call*****************");
		
		given().header("Content-Type","application/json").queryParam("key","qaclick123")
		.body(payload1.updatePlace(PlaceID,NewAddress)).when()
		.put("maps/api/place/update/json").then().log().all().assertThat().statusCode(200).body("msg", equalTo("Address successfully updated")).extract().response().asString();
		
		System.out.println("*************Get Place API Call*****************");
		
		String response_Get =given().header("Content_type","application/json").queryParam("key", "qaclick123").queryParam("place_id",PlaceID)
		.when().get("maps/api/place/get/json").then().log().all().assertThat().statusCode(200).extract().response().asString();
		
		JsonPath js_getPlace = new JsonPath(response_Get);
		
		String address = js_getPlace.getString("address");
		
		Assert.assertEquals(NewAddress, address);
		
	}

}
