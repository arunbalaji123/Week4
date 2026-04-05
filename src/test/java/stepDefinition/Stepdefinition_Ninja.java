package stepDefinition;

import static io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.cucumber.java.en.*;
import static org.hamcrest.Matchers.*;

public class Stepdefinition_Ninja {

    Response response;
    static String projectId; 
    static String projectName;

    @Given("Base URI is set for Ninja HRM")
    public void setBaseURI() {
        baseURI = "http://49.249.28.218:8091";
    }

    @When("I send POST request to create project with name {string}")
    public void createProject(String name) {

        projectName = name + System.currentTimeMillis(); // ✅ UNIQUE

        String requestBody = "{\n" +
                "  \"createdBy\": \"arun\",\n" +
                "  \"projectName\": \"" + projectName + "\",\n" +
                "  \"status\": \"Created\",\n" +
                "  \"teamSize\": 0\n" +
                "}";

        response = given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post("/addProject");

        response.then().log().all(); // ✅ DEBUG

        projectId = response.jsonPath().get("projectId");
    }

    @When("I send GET request for the created project")
    public void getProject() {
        response = given()
                .when()
                .get("/project/" + projectId);

        response.then().log().all(); // ✅ DEBUG
    }

    @Then("the project name should be {string}")
    public void validateProjectName(String expectedName) {
        response.then().body("projectName", containsString(expectedName));
    }

    @When("I update the project status to {string}")
    public void updateProject(String newStatus) {

        String updateBody = "{\n" +
                "  \"createdBy\": \"arun31\",\n" +
                "  \"projectName\": \"" + projectName + "\",\n" +
                "  \"status\": \"" + newStatus + "\",\n" +
                "  \"teamSize\": 0\n" +
                "}";

        response = given()
                .contentType(ContentType.JSON)
                .body(updateBody)
                .when()
                .put("/project/" + projectId);

        response.then().log().all(); // ✅ DEBUG
    }

    @When("I send DELETE request for the project")
    public void deleteProject() {
        response = given()
                .when()
                .delete("/project/" + projectId);

        response.then().log().all(); // ✅ DEBUG
    }

    @Then("the Ninja status code should be {int}")
    public void validateNinjaStatus(int statusCode) {
        response.then().statusCode(statusCode);
    }
}