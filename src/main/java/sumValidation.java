package main.java;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;

public class sumValidation {

	@Test
	public void sumofCousrse() {

		System.out.println("Verify if Sum of all Course prices matches with Purchase Amount");

		int prices = 0;
		int copies = 0;
		int total_amount = 0;

		JsonPath js = new JsonPath(payload.CoursePrice());
		int Total_courses = js.getInt("courses.size()");

		for (int i = 0; i < Total_courses; i++) {

			prices = js.getInt("courses[" + i + "].price");
			copies = js.getInt("courses[" + i + "].copies");

			total_amount += prices * copies;

		}

		System.out.println("Total amount of sold copies: " + total_amount);

		int purchaseAmount = js.getInt("dashboard.purchaseAmount");

		System.out.println("purchase amount: " + purchaseAmount);

		if (total_amount == purchaseAmount) {
			System.out.println("Purchase Amount matches Total purchase amount");
		} else {
			System.out.println("Not matching");
		}

		Assert.assertEquals(total_amount, purchaseAmount);
	}

}
