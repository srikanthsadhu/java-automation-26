package com.automation.stepdefinitions;

import com.automation.utils.APIHelper;
import com.automation.utils.ConfigReader;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import net.serenitybdd.core.Serenity;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class APITestSteps {
    private APIHelper apiHelper;
    private Response response;
    private Map<String, String> requestBodyMap;
    private Gson gson;

    @Before
    public void setup() {
        apiHelper = new APIHelper();
        requestBodyMap = new HashMap<>();
        gson = new Gson();
    }

    @Given("the API base URL is set")
    public void theAPIBaseURLIsSet() {
        Serenity.recordReportData().withTitle("Setting API Base URL");
        String baseUrl = ConfigReader.getApiBaseUrl();
        apiHelper.setBaseUrl(baseUrl);
        Serenity.recordReportData().withTitle("API Base URL").andContents(baseUrl);
    }

    @Given("I set the authentication token")
    public void iSetTheAuthenticationToken() {
        Serenity.recordReportData().withTitle("Setting Authentication Token");
        String token = ConfigReader.getCredential("api.auth.token");
        apiHelper.setAuthToken(token);
    }

    @Given("I set custom header {string} with value {string}")
    public void iSetCustomHeaderWithValue(String headerKey, String headerValue) {
        Serenity.recordReportData().withTitle("Setting Custom Header");
        apiHelper.setHeader(headerKey, headerValue);
        Serenity.recordReportData()
                .withTitle("Header Added")
                .andContents(headerKey + ": " + headerValue);
    }

    @Given("I have a JSON request body with:")
    public void iHaveAJSONRequestBodyWith(io.cucumber.datatable.DataTable dataTable) {
        Serenity.recordReportData().withTitle("Creating JSON Request Body");
        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);
        
        requestBodyMap.clear();
        for (Map<String, String> row : rows) {
            String key = row.keySet().iterator().next();
            String value = row.get(key);
            requestBodyMap.put(key, value);
        }
        
        String jsonBody = gson.toJson(requestBodyMap);
        apiHelper.setRequestBody(jsonBody);
        Serenity.recordReportData().withTitle("Request Body").andContents(jsonBody);
    }

    @When("I send a GET request to {string}")
    public void iSendAGETRequestTo(String endpoint) {
        Serenity.recordReportData().withTitle("Sending GET Request");
        response = apiHelper.sendGetRequest(endpoint);
        Serenity.recordReportData()
                .withTitle("GET Request")
                .andContents("Endpoint: " + endpoint);
    }

    @When("I send a GET request to {string} with headers")
    public void iSendAGETRequestToWithHeaders(String endpoint) {
        Serenity.recordReportData().withTitle("Sending GET Request with Headers");
        response = apiHelper.sendGetRequest(endpoint);
        Serenity.recordReportData()
                .withTitle("GET Request with Headers")
                .andContents("Endpoint: " + endpoint);
    }

    @When("I send a POST request to {string}")
    public void iSendAPOSTRequestTo(String endpoint) {
        Serenity.recordReportData().withTitle("Sending POST Request");
        apiHelper.setHeader("Content-Type", "application/json");
        response = apiHelper.sendPostRequest(endpoint);
        Serenity.recordReportData()
                .withTitle("POST Request")
                .andContents("Endpoint: " + endpoint);
    }

    @When("I send a POST request to {string} with all headers")
    public void iSendAPOSTRequestToWithAllHeaders(String endpoint) {
        Serenity.recordReportData().withTitle("Sending POST Request with All Headers");
        response = apiHelper.sendPostRequest(endpoint);
        Serenity.recordReportData()
                .withTitle("POST Request with Headers")
                .andContents("Endpoint: " + endpoint);
    }

    @When("I send a DELETE request to {string}")
    public void iSendADELETERequestTo(String endpoint) {
        Serenity.recordReportData().withTitle("Sending DELETE Request");
        response = apiHelper.sendDeleteRequest(endpoint);
        Serenity.recordReportData()
                .withTitle("DELETE Request")
                .andContents("Endpoint: " + endpoint);
    }

    @When("I send a DELETE request to {string} with headers")
    public void iSendADELETERequestToWithHeaders(String endpoint) {
        Serenity.recordReportData().withTitle("Sending DELETE Request with Headers");
        response = apiHelper.sendDeleteRequest(endpoint);
        Serenity.recordReportData()
                .withTitle("DELETE Request with Headers")
                .andContents("Endpoint: " + endpoint);
    }

    @Then("the response status code should be {int}")
    public void theResponseStatusCodeShouldBe(int expectedStatusCode) {
        Serenity.recordReportData().withTitle("Verifying Response Status Code");
        int actualStatusCode = response.getStatusCode();
        Serenity.recordReportData()
                .withTitle("Status Code")
                .andContents("Expected: " + expectedStatusCode + ", Actual: " + actualStatusCode);
        
        assertThat(actualStatusCode)
                .as("Response status code should be " + expectedStatusCode)
                .isEqualTo(expectedStatusCode);
    }

    @Then("the response should contain a list of posts")
    public void theResponseShouldContainAListOfPosts() {
        Serenity.recordReportData().withTitle("Verifying Response Contains Posts");
        String responseBody = response.getBody().asString();
        
        assertThat(responseBody)
                .as("Response should not be empty")
                .isNotEmpty();
        
        assertThat(responseBody)
                .as("Response should be a JSON array")
                .startsWith("[");
        
        Serenity.recordReportData()
                .withTitle("Response Preview")
                .andContents(responseBody.substring(0, Math.min(200, responseBody.length())));
    }

    @Then("the response should contain post data")
    public void theResponseShouldContainPostData() {
        Serenity.recordReportData().withTitle("Verifying Response Contains Post Data");
        String responseBody = response.getBody().asString();
        
        assertThat(responseBody)
                .as("Response should not be empty")
                .isNotEmpty();
        
        assertThat(responseBody)
                .as("Response should contain 'id' field")
                .contains("id");
        
        Serenity.recordReportData()
                .withTitle("Response Body")
                .andContents(responseBody);
    }

    @Then("the response should contain the created post data")
    public void theResponseShouldContainTheCreatedPostData() {
        Serenity.recordReportData().withTitle("Verifying Created Post Data");
        String responseBody = response.getBody().asString();
        
        assertThat(responseBody)
                .as("Response should not be empty")
                .isNotEmpty();
        
        assertThat(responseBody)
                .as("Response should contain 'id' field")
                .contains("id");
        
        Serenity.recordReportData()
                .withTitle("Created Post Response")
                .andContents(responseBody);
    }

    @Then("the response should contain field {string}")
    public void theResponseShouldContainField(String fieldName) {
        Serenity.recordReportData().withTitle("Verifying Response Field: " + fieldName);
        String responseBody = response.getBody().asString();
        
        assertThat(responseBody)
                .as("Response should contain field: " + fieldName)
                .contains("\"" + fieldName + "\"");
        
        // Parse JSON and verify field exists
        JsonObject jsonObject = gson.fromJson(responseBody, JsonObject.class);
        assertThat(jsonObject.has(fieldName))
                .as("JSON should have field: " + fieldName)
                .isTrue();
    }
}
