package main.java;

import static io.restassured.RestAssured.given;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import java.util.List;
import java.util.logging.Logger;

import java.util.stream.Collectors;

import POJO.Api;
import POJO.GetCourse;
import POJO.Mobile;
import POJO.WebAutomation;

public class OAuthTests_POJO {

	public static void main(String[] args) {
		Logger logger = Logger.getLogger(Demo_oAuthTest.class.getName());
		logger.info("Token API initiated");

		RestAssured.baseURI = "https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token";
		String Response = given()
				.formParams("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
				.formParam("client_secret", "erZOWM9g3UtwNRj340YYaK_W").formParam("grant_type", "client_credentials")
				.formParam("scope", "trust").when().post().then().log().all().assertThat().statusCode(200).extract()
				.asString();

		JsonPath js = new JsonPath(Response);
		String token = js.getString("access_token");

		Logger logger2 = Logger.getLogger(Demo_oAuthTest.class.getName());
		logger2.info("Get Course API initiated");

		System.out.println(token);

		RestAssured.baseURI = "https://rahulshettyacademy.com/oauthapi/getCourseDetails";

		GetCourse gs = given().queryParam("access_token", token).when().get().then().assertThat().statusCode(401)
				.extract().as(GetCourse.class);

		String linkedIn = gs.getLinkedIn();
		System.out.println("LinkedIn Url: " + linkedIn);

		// Find out Soap UI price from the courses
		System.out.println("Find out Soap UI price from the courses");

		System.out.println(gs.getCourses().getApi().get(1).getCourseTitle());

		List<Api> API_Courses = gs.getCourses().getApi();
		System.out.println(API_Courses.size());

		for (int i = 0; i < API_Courses.size(); i++) {

			if ((API_Courses.get(i).getCourseTitle()).equalsIgnoreCase("Rest Assured Automation using Java")) {

				System.out.println(API_Courses.get(i).getCourseTitle());
			}
		}

		System.out.println("WebAutomation Validation started>>>>>");

		List<WebAutomation> WebAuto_course = gs.getCourses().getWebAutomation().stream().collect(Collectors.toList());
		
		WebAuto_course.forEach(course->{
			
			System.out.println(course.getCourseTitle());
			System.out.println(course.getPrice());
		});

		for(WebAutomation course_2: WebAuto_course){
			System.out.println("Course title: "+course_2.getCourseTitle());
			System.out.println("Course Price: " + course_2.getPrice());
		}
		
		
		List<WebAutomation> cs=gs.getCourses().getWebAutomation().stream()
		//.filter(course -> course.getPrice().equals("40"))
		.collect(Collectors.toList());
		
		for(WebAutomation all_cousre: cs) {
			System.out.println("Cousrse with price rs 40:" +all_cousre.getCourseTitle());
		}
		
		List<Mobile> mobileItems=gs.getCourses().getMobile().stream()
				.filter(m -> m.getCourseTitle().equalsIgnoreCase("Appium-Mobile Automation using Java"))
				.collect(Collectors.toList());
		System.out.println("Mobile lists");
		for(Mobile m: mobileItems) {
			System.out.println("Cousrse with price rs 40:" +m.getCourseTitle());
			System.out.println("Cousrse with price rs 40:" +m.getPrice());
			
		}
		
				
		
	}

}
