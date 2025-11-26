package com.orangehrmlive.qa.api;

import com.github.javafaker.Faker;
import com.orangehrmlive.qa.utils.JsonUtils;
import com.orangehrmlive.qa.utils.TestSessionData;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.apache.log4j.Logger;
public class EmployeeAPI extends ApiBase {
    private static Faker faker = new Faker();
    private static final Logger logger = Logger.getLogger(EmployeeAPI.class);

    @Step("Create Employee via API using JSON file: {filePath}")
    public static Response createEmployee(String filePath) {
        String jsonBody = JsonUtils.loadJson(filePath).toString();
        String empId = faker.number().digits(5);
        jsonBody = jsonBody.replace("{{employeeId}}", empId);
        logger.info("Start create employee via API");

        Response res = request()
                .body(jsonBody)
                .post("pim/employees");

        logger.info("Response Status: " + res.getStatusCode());

        if (res.statusCode() != 200)
            throw new RuntimeException("Create Employee API failed: " + res.asString());

        String empNumber = res.jsonPath().getString("data.empNumber");
        String employeeId = res.jsonPath().getString("data.employeeId");

        TestSessionData.setEmpNumber(empNumber);
        TestSessionData.setEmployeeId(employeeId);

        return res;
    }
}
