package main.java;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

public class DynamicJson {
	
	
	@Test(dataProvider = "BooksData")
	public void Book(String isbn, String isle) {

		RestAssured.baseURI = "https://rahulshettyacademy.com";

		String response = given().header("Content-Type", "application/json").body(payload.AddBook(isbn, isle)).when()
				.post("/Library/Addbook.php").then().assertThat().statusCode(200).extract().response()
				.asString();

		JsonPath js = new JsonPath(response);

		String id = js.getString("ID");
		System.out.println("ID is: " + id);

	}

	@DataProvider(name = "BooksData")
	public Object[][] getData() {

		return new Object[][] { { "HPSS", "3490" }, { "TWSGA", "4432" }, { "GOT", "2311" } };

	}

}
