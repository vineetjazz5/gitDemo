package main.java;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;

import POJO.AddPlace;
import POJO.Location;

public class SerializeTest {

	public static void main(String[] args) {
		
		AddPlace p=new AddPlace();
		p.setAccuracy(50);
		p.setAddress("291 sector 40");
		p.setLanguage("French");
		p.setPhone_number("7899977715");
		p.setName("Vineet");
		p.setWebsite("http://google.com");
		List<String> typelist= new ArrayList<String>();
		typelist.add("shoe park");
		typelist.add("shop");
		p.setTypes(typelist);
		Location l =new Location();
		l.setLat(-38.383494);
		l.setLng(33.427362);
		p.setLocation(l);
		
		
		RestAssured.baseURI ="https://rahulshettyacademy.com";
		String response= given().queryParam("key","qaclick123")
		.header("Content-Type","application/json")
		.body(p)
		.post("/maps/api/place/add/json").then().extract().response().asString();
	
System.out.println(response);

JsonPath js=new JsonPath(response);

String placeid = js.getString("place_id");
System.out.println(placeid);

	}

}
