package stepDefinition;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.*;

public class StepDefinition_FakeRestApi {

	Response response;
	int bookId = (int)(Math.random() * 1000);
	//Creating
	 @Given("Base URI is set for FakeRestApi")
	public void CreatingBookId() {
		 
		RestAssured.baseURI=("https://fakerestapi.azurewebsites.net");		 
	}
	
	 @When("I send POST request with body")
	 public void CreateAId() {
		 String body=("{\r\n"
		 		+ "  \"id\": "+ bookId+",\r\n"
		 		+ "  \"title\": \"arun\",\r\n"
		 		+ "  \"description\": \"arunbook\",\r\n"
		 		+ "  \"pageCount\": 10,\r\n"
		 		+ "  \"excerpt\": \"string\",\r\n"
		 		+ "  \"publishDate\": \"2026-03-24T07:45:55.535Z\"\r\n"
		 		+ "}");
		 response=RestAssured.given()
				 .contentType(ContentType.JSON)
				 .body(body)
				 .when()
				 .post("/api/v1/Books");
			 bookId=response.jsonPath().getInt("id");
		 System.out.println("Created bookId:" + bookId);
	 }
	 @Then("response status should be 200 for fakeApi")
	 public void GetStatusCode() {
		 response.then().statusCode(200);
	 }
	 
	 //put
	 
	 @When("I send GET request for created bookId")
	 public void GetABookId() {
		 response = RestAssured.given()
				 .pathParam("id", 1)
				 .when()
				 .get("/api/v1/Books/{id}");
		 
	 }
	 
	 //Updating
	 
	 @When("I send PUT request for created bookId")
	public void UpdateAId() {
		 String body=("{\r\n"
			 		+ "  \"id\": "+bookId +",\r\n"
			 		+ "  \"title\": \"arun\",\r\n"
			 		+ "  \"description\": \"arunbook\",\r\n"
			 		+ "  \"pageCount\": 10,\r\n"
			 		+ "  \"excerpt\": \"string\",\r\n"
			 		+ "  \"publishDate\": \"2026-03-24T07:45:55.535Z\"\r\n"
			 		+ "}");
		 response=RestAssured.given()
				 .contentType(ContentType.JSON)
				 .body(body)
				 .pathParam("id", bookId)
				 .when()
				 .put("/api/v1/Books/{id}");
	 }
	 
	 @When("I send DELETE request for created bookId")
		public void DeletingApet() {
			
			response=RestAssured.given()
					   .pathParam("id", bookId)
			
					.when()
					.delete("/api/v1/Books/{id}");
			
		}
		
		
		
		
	
}
