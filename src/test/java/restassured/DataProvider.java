package restassured;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

public class DataProvider {

	// int id, String first_name,String middle_name,String last_name,String date_of_birth
	 @Test(dataProvider = "getData")
	public void multipledataSetsValidationforPostCall(int id, String first_name,String middle_name,String last_name,String date_of_birth) {
		
		RestAssured.baseURI= "https://thetestingworldapi.com/";
		
		Map<String, Object> body = new HashMap<>();
        body.put("id", id);
        body.put("first_name", first_name);
        body.put("middle_name", middle_name);
        body.put("last_name", last_name);
        body.put("date_of_birth", date_of_birth);
        
		given().header("content-Type", "application/Json").log().all().body(body).
		when().post("api/studentsDetails").
		then().statusCode(201).log().all().extract().response().asPrettyString();
	}
	@org.testng.annotations.DataProvider(name = "getData")
	public Object[][] getData() {
		Object[][] data = new Object[3][5];
		// 1st set
		data[0][0]=  1;
		data[0][1]= "kareti";
		data[0][2]= "venkata";
		data[0][3]= "RajaRam";
		data[0][4]= "10/11/2000";
		//2d set
		data[1][0]=  2;
		data[1][1]= "pojaram";
		data[1][2]= "viraboga";
		data[1][3]= "Vasantaraya";
		data[1][4]= "01/12/1998";
		//3d set
		data[2][0]=  3;
		data[2][1]= "alivelu";
		data[2][2]= "ashok";
		data[2][3]= "amani";
		data[2][4]= "21/004/1997";
		return data;
	}
}
