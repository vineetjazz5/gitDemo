package main.java;

import POJO.LoginRequest;
import POJO.LoginResponse;
import POJO.Order;
import POJO.PlaceOrder;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.*;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;

public class EcommerceApiTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String uri = "https://rahulshettyacademy.com";

		RequestSpecification requests = new RequestSpecBuilder().setBaseUri(uri).setContentType(ContentType.JSON)
				.build();

		LoginRequest loginRequest = new LoginRequest();
		loginRequest.setUserEmail("vineetjazz5@gmail.com");
		loginRequest.setUserPassword("Vineet@1");

		RequestSpecification req_Login = given().spec(requests).body(loginRequest);
		LoginResponse loginresponse = req_Login.when().post("api/ecom/auth/login").then().extract().response()
				.as(LoginResponse.class);

		String token = loginresponse.getToken();
		String UserId = loginresponse.getUserId();

		System.out.println("Token: " + loginresponse.getToken());
		System.out.println("User ID: " + loginresponse.getUserId());

		System.out.println("********Add Product API calling.....");

		String AddProdResp = given().baseUri(uri).header("Authorization", token)
				.header("Content-Type", "multipart/form-data").param("productName", "tshirt")
				.param("productAddedBy", UserId).param("productCategory", "fashion")
				.param("productSubCategory", "shirts").param("productPrice", "1250")
				.param("productDescription", "Addidas original").param("productFor", "women")
				.multiPart("productImage",
						new File("C:\\Users\\vinee\\Pictures\\Screenshots\\Screenshot 2025-07-19 121425.png"))
				.when().post("api/ecom/product/add-product").then().log().all().extract().response().asString();

		JsonPath js = new JsonPath(AddProdResp);

		String prod_id = js.getString("productId");

		System.out.println("********productOrderedId>>>>" + prod_id);

		System.out.println("********Place Product order API calling.....");

		/*
		 * Order order =new Order(); order.setCountry("India");
		 * order.setProductOrderedId(prod_id);
		 * 
		 * List<Order> orderList= new ArrayList<Order>(); orderList.add(order);
		 * 
		 * PlaceOrder placeorder = new PlaceOrder(); placeorder.setOrders(orderList);
		 */

		Order order = new Order();
		order.setCountry("India");
		order.setProductOrderedId(prod_id); // <- this is your dynamic variable

		// Step 2: Add it to a list
		List<Order> orderList = new ArrayList<>();
		orderList.add(order);

		// Step 3: Create the payload object and set the list
		PlaceOrder placeOrder = new PlaceOrder();
		placeOrder.setOrders(orderList);

		System.out.println("" + placeOrder);

		String OrderPlaced_response = given().baseUri(uri).header("Authorization", token)
				.header("Content-Type", "application/json").body(placeOrder).when().log().all()
				.post("/api/ecom/order/create-order").then().extract().response().asString();

		System.out.println("order Details: " + OrderPlaced_response);

		String delete_response = given().baseUri(uri).pathParam("productId", prod_id).header("authorization", token)
				.header("Content-Type", "application/json").when().delete("api/ecom/product/delete-product/{productId}")
				.then().log().all().assertThat().statusCode(200).extract().response().asString();
		System.out.println("delete_response: " + delete_response);
		
		JsonPath js1= new JsonPath(delete_response);
	String msg_delete=	js1.get("message");
	Assert.assertEquals("Product Deleted Successfully",msg_delete);
	}

}
