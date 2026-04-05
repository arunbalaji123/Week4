package stepDefinition;

import static io.restassured.RestAssured.baseURI;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.*;
import pojoClass_ForNinjaTask.TaskNinja_UsingPojoClass;

public class StepDefinition_taskNinja {

	
	Response response;
   @Given("Base URI is set for NinjaTask")
   public void CreatingProject() {
	   
       baseURI = "http://49.249.28.218:8091";
      

   }
   @When("User creates project with {string} {string} {string} {string}")
   public void createProject(String createdBy, String projectName, String status, String teamSize) {
	   int team = Integer.parseInt(teamSize);

	    // Create POJO object
	   TaskNinja_UsingPojoClass pojo = new TaskNinja_UsingPojoClass(createdBy, projectName, status, team);

       response = RestAssured
               .given()
               .contentType(ContentType.JSON)
              .body(pojo)
               .when()
               .post("/addProject");
       response.prettyPrint();
   }
   @Then("response status should be 201 for NinjaTask")
   public void TaskStatusCode() {
	   response.then().statusCode(201);
   }
   

}
