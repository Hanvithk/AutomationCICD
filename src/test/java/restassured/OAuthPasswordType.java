package restassured;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

public class OAuthPasswordType {

	public static void main(String[] args) {
	
		//RestAssured.baseURI= "";
		
		String response1 = given().headers("Content-Type", "application/json").headers("x-api-key", "reqres-free-v1").body("{\r\n"
				+ "		    \"email\": \"eve.holt@reqres.in\",\r\n"
				+ "		    \"password\": \"cityslicka\"\r\n"
				+ "		  }").
		when().log().all().post("https://reqres.in/api/login").asString();
		
		System.out.println(response1);
		
		JsonPath js = new JsonPath(response1);
		String token = js.get("token");
		System.out.println(token);
		
		
		String response = given().header("x-api-key", "reqres-free-v1").queryParam("token", token).when().log().all().
		get("https://reqres.in/api/users").asString();
		System.out.println(response);
	}
}
