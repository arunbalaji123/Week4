package stepDefinition;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class StepDefinition_Pet {

	//Create
	Response response;
	 static long petId;
	
	@Given("Base URI is set")
	public void Creatingpet() {
		RestAssured.baseURI=("https://petstore.swagger.io/v2");
		
	}
	
	@When("I send POST request with name scooby")
	public void CreateApet() {
		   petId = System.currentTimeMillis();
		String body= ("{\r\n"
				+ "  \"id\":"+petId+" ,\r\n"
				+ "  \"category\": {\r\n"
				+ "    \"id\": 0,\r\n"
				+ "    \"name\": \"Arun\"\r\n"
				+ "  },\r\n"
				+ "  \"name\": \"doggie\",\r\n"
				+ "  \"photoUrls\": [\r\n"
				+ "    \"string\"\r\n"
				+ "  ],\r\n"
				+ "  \"tags\": [\r\n"
				+ "    {\r\n"
				+ "      \"id\": 0,\r\n"
				+ "      \"name\": \"keerthi\"\r\n"
				+ "    }\r\n"
				+ "  ],\r\n"
				+ "  \"status\": \"available\"\r\n"
				+ "}");
		response=RestAssured.given()
				.contentType(ContentType.JSON)
				.body(body)
				.when()
				.post("/pet");
		petId = response.jsonPath().getLong("id");
        System.out.println("Created Pet ID: " + petId);
		
	}
	@Then("response status should be 200")
	public void GetStatusCode() {
		response.then().statusCode(200);	
		
	}
	
	//Fetching
	
	
	@When("I send GET request for created pet")
	public void GetApet() {
		
		response=RestAssured.given()
				
				  .pathParam("petId", petId)
				.when()
				.get("/pet/{petId}");
		
	}

	
	//Updating
	
	
	@When("I send PUT request for created pet")
	public void UpdateeApet() {
		String body= ("{\r\n"
				+ "  \"id\": " + petId+",\r\n"
				+ "  \"category\": {\r\n"
				+ "    \"id\": 0,\r\n"
				+ "    \"name\": \"Arun31\"\r\n"
				+ "  },\r\n"
				+ "  \"name\": \"doggie\",\r\n"
				+ "  \"photoUrls\": [\r\n"
				+ "    \"string\"\r\n"
				+ "  ],\r\n"
				+ "  \"tags\": [\r\n"
				+ "    {\r\n"
				+ "      \"id\": 0,\r\n"
				+ "      \"name\": \"keerthi\"\r\n"
				+ "    }\r\n"
				+ "  ],\r\n"
				+ "  \"status\": \"available\"\r\n"
				+ "}");
		response=RestAssured.given()
				.contentType(ContentType.JSON)
				.body(body)
				.when()
				.put("/pet");
		
	}
	
	
	//deleting
	
	
	
	@When("I send DELETE request for created pet")
	public void DelteApet() {
		
		response=RestAssured.given()
				   .pathParam("petId", petId)
		
				.when()
				.delete("/pet/{petId}");
		
	}
	@Then("response status should be 204")
	public void DelValidation() {
		response.then().statusCode(204);	
	}
	
	
	
}
