package restassured;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import groovy.util.logging.Log;

public class OAuthmechanisum {

	public static void main(String[] args) {
		
		
		String response = given().formParams("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
		.formParams("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
		.formParams("grant_type", "client_credentials")
		.formParams("scope", "trust")
		.when().log().all()
		.post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token").asString();
		
		System.out.println(response);
		
		JsonPath js = new JsonPath(response);
		String accesstoken =js.getString("access_token");
		
		String response2 = given().queryParam("access_token", accesstoken)
		.when().get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").asString();
		System.out.println(response2);
		
	}

}
