package main.java;

import java.util.List;
import java.util.Map;

import io.restassured.path.json.JsonPath;

public class complexJsonParse {

	public static void main(String[] args) {
		
		JsonPath js = new JsonPath(payload.CoursePrice());
		
		int No_of_Courses  = js.getInt("courses.size()");
		
		System.out.println(No_of_Courses);
		//print purchase amount
		
		String Purchase_amount = js.getString("dashboard.purchaseAmount");
		System.out.println("Purchase_amount: "+Purchase_amount);
		
		//Print title of the Second Course
		
		String second_title = js.getString("courses[1].title");
		System.out.println(second_title);
		
		String title_3 = js.getString("courses[3].title");
		System.out.println(title_3);
		
		
		//Print all titles and their prices
		
		List<Map<String, Object>> course_list  = js.getList("courses");
		
		for(Map<String, Object> course: course_list) 
		{
			System.out.println(course.get("title")+":"+ course.get("price"));
		}
		
		//OR
		
		for(int i=0; i < No_of_Courses;i++) 
		{
			System.out.println(	js.getString("courses["+i+"].title") +" price "+ js.getString("courses["+i+"].price"));
		}
		
		//No of Copies sold by RPA
		System.out.println("**No of Copies sold by RPA**");
		
		for(int i=0;i<No_of_Courses; i++) 
		{
			String title = js.getString("courses["+i+"].title");
			
			if(title.equalsIgnoreCase("RPA")) 
			{
			String	RPA_price = js.getString("courses["+i+"].price");
				System.out.println(RPA_price);
			}
		}
		System.out.println("**No of Copies sold for Appium**");
		for(int j= 0;j<No_of_Courses;j++) 
		{
			String ttl = js.getString("courses["+j+"].title");
			
			if(ttl.equalsIgnoreCase("appium")) 
			{
				String price2=js.getString("courses["+j+"].price");
				System.out.println("appium : "+ price2);
				
			}
		}
		
		//Verify if sum of all the courses matches the purchase amount
		
		int grand_total=0;
		int total_purchase=0 ;
		for (int i=0;i<No_of_Courses;i++) 
		{
			int copies = js.getInt("courses["+i+"].copies");
			int prices = js.getInt("courses["+i+"].price");
			
			 total_purchase += copies*prices;
			
			System.out.println("totla purchase "+total_purchase);
			
		
		//grand_total += total_purchase;
		System.out.println(grand_total);
		}
	}

}
