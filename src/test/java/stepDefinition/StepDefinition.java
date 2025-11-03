package stepDefinition;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import pojo.SerialBody;
import pojo.SerialLocation;
import resource.APIResources;
import resource.TestDataBuild;
import resource.Utils;

public class StepDefinition extends Utils {
	RequestSpecification request;
	ResponseSpecification resp;
	static String place_id;
	APIResources resourcesAPI;
	TestDataBuild data = new TestDataBuild();
	Response response;

	@Given("Add place payload {string} {string} {string}")
	public void add_place_payload(String name, String language, String address) throws IOException {
		// Write code here that turns the phrase above into concrete actions
		

		request = given().spec(requestSpecification()).body(data.addPlaceData(name, language, address));
	}

	@When("User call {string} using {string} http request")
	public void user_call_using_http_request(String resource, String method) {
		// Constructor will be called with the value of resource which we will pass
		resourcesAPI = APIResources.valueOf(resource);
		System.out.println(resourcesAPI.returnAPI());
		resp = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
		if (method.equalsIgnoreCase("POST")) {
			response = request.when().post(resourcesAPI.returnAPI()).then().spec(resp).extract().response();
		} else if (method.equalsIgnoreCase("get")) {
			response = request.when().get(resourcesAPI.returnAPI()).then().spec(resp).extract().response();
		}
	}

	@Then("the API call is success with status code {int}")
	public void the_api_call_is_success_with_status_code(Integer int1) {
		// Write code here that turns the phrase above into concrete actions
		assertEquals(response.getStatusCode(), 200);
	}

	@Then("{string} in response body is {string}")
	public void in_response_body_is(String KeyValue, String ExpectedValue) {
		// Write code here that turns the phrase above into concrete actions

		assertEquals(getJsonPath(response, KeyValue), ExpectedValue);
	}

	@Then("Verify placeID created map to {string} using {string}")
	public void verify_place_id_created_map_to_using(String expectedName, String resource) throws IOException {
		place_id = getJsonPath(response, "place_id");
		request = given().spec(requestSpecification()).queryParam("place_id", place_id);
		user_call_using_http_request(resource, "get");
		String actualName = getJsonPath(response, "name");
		assertEquals(actualName,expectedName);
	}
	
	@Given("DeletePlace payload")
	public void delete_place_payload() throws IOException {
	    // Write code here that turns the phrase above into concrete actions
		request= given().spec(requestSpecification()).body(data.deletePlaceBody(place_id));
	}
}
