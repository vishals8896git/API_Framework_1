package steps;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.hamcrest.Matchers;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;

public class EmployeeSteps {
	private RequestSpecification requestSpec;
	private Response response;
	private ValidatableResponse validatableResponse;
	private static String id;
	
	@Given("Set Base URI")
	public void set_base_uri() {
		RestAssured.baseURI="http://localhost:3000/";   
	}

	
	@Given("get request specification object")
	public void get_request_specification_object() {
		requestSpec= RestAssured.given();
	}

	@Then("User set {string} base path")
	public void user_set_base_path(String basePath) {
		//RestAssured.basePath= "";				-->Another approach for base path
		requestSpec.basePath(basePath); 
	}

	@Then("User add {string} and {string} header")
	public void user_add_and_header(String key, String value) {
		requestSpec.header(key, value); 
	}

	@Then("User add employee POST request payload")
	public void user_add_employee_post_request_payload() throws IOException {
	   String jsonPath= System.getProperty("user.dir")+ "\\src\\test\\resources\\requestPayload\\employeePOSTRequestPayload.json";	    
	   byte[] byteReqPayload= Files.readAllBytes(Paths.get(jsonPath));  //For not using Jackson dependency
	   																	//When request payload changes continuously
	   String requestPayload= new String(byteReqPayload);		//De-serialization
	   requestSpec.body(requestPayload);
	
	}

	@Then("User select POST request")
	public void user_select_post_request() {
		response= requestSpec.post();	    
	}

	@Then("Get validatable response object")
	public void get_validatable_response_object() {
		validatableResponse= response.then().assertThat();    
	}

	@Then("Verify status code should be {int}")
	public void verify_status_code_should_be(Integer code) {
		validatableResponse.statusCode(Matchers.equalTo(code));	    
	}

	@Then("Verify status line should be {string}")
	public void verify_status_line_should_be(String statusLine) {
		validatableResponse.statusLine(Matchers.containsString(statusLine));   
	}

	@Then("Verify response time to be below {int} millseconds")
	public void verify_response_time_to_be_below_millseconds(Integer time) {
		validatableResponse.time(Matchers.lessThan((long)time));    
	}

	@Then("Verify first name should not be null")
	public void verify_first_name_should_not_be_null() {
		validatableResponse.body("firstName", Matchers.notNullValue());	    
	}

	@Then("Verify email contains {string} value")
	public void verify_email_contains_value(String domainName) {
		validatableResponse.body("email", Matchers.containsString(domainName));	    
	}

	@Then("Verify mobile number should be present")
	public void verify_mobile_number_should_be_present() {
		validatableResponse.body("", Matchers.hasKey("mobileNumber"));
		//1st Argument as Blank since it is root key
	}

	@Then("Verify {string} and {string} key present")
	public void verify_and_key_present(String key, String value) {
		validatableResponse.header(key, Matchers.containsString(value));
	    
	}

	@Then("Get employee id from response payload")
	public void get_employee_id_from_response_payload() {
	   String id= response.body().jsonPath().getString("id");	    
	}
	
	@Then("Generate response logs")
	public void generate_response_logs() {
		validatableResponse.log().all();
	}
	
	@Then("User add path parameter")
	public void user_add_path_parameter() {
		requestSpec.pathParam("id", id);
	}
	
	@Then("User select GET request")
	public void user_select_get_request() {
		response= requestSpec.get("{id}");
	}
	
	@Then("User add employee PUT request payload")
	public void user_add_employee_put_request_payload() throws IOException {
	    String jsonPayload= System.getProperty("user.dir")+"src/test/resources/requestPayload/employeePUTRequestPayload.json";
	    
	    byte[] byteJsonArray= Files.readAllBytes(Paths.get(jsonPayload));
	    String requestPayload= new String(byteJsonArray);
	    
	    requestSpec.body(requestPayload);
	}
	
	@Then("User select PUT request")
	public void user_select_put_request() {
		response= requestSpec.put("{id}");
	}

	@Then("User add employee PATCH request payload")
	public void user_add_employee_patch_request_payload() throws IOException {
	   String jsonPath= System.getProperty("user.dir")+"/src/test/resources/requestPayload/employeePATCHRequestPayload.json"; 
	   byte [] bytejsonArray= Files.readAllBytes(Paths.get(jsonPath));
	   
	   String requestPayload= new String(bytejsonArray);
	   requestSpec.body(bytejsonArray);
	}
	
	@Then("User select PATCH request")
	public void user_select_patch_request() {
		response= requestSpec.patch("{id}");
	}

	@Then("User select DELETE request")
	public void user_select_delete_request() {
	    response= requestSpec.delete("{id}");
	}

}
