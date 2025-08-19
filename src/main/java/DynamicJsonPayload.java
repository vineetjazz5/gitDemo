package main.java;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import files.payload1;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
public class DynamicJsonPayload {
	
	@Test(dataProvider="BooksData")
	public void addBook(String isbn, String isle) 
	{
		RestAssured.baseURI ="https://rahulshettyacademy.com";
		
		String res = given().header("Content-Type","application/json").body(payload1.AddBook(isbn,isle))
		.when().post("/Library/Addbook.php")
		.then().assertThat().statusCode(200).extract().response().asString();
		
		JsonPath js = new JsonPath(res);
		String ID = js.getString("ID");
		System.out.println(ID);
	}
	
	@DataProvider(name="BooksData")
	public Object [][] getData()
	{
		
		return new Object[][] {{"isbn1","2233"},{"isbn2","3322"},{"isbn4","5533"},{"isnb5","9087"}};
	}
	


}
