package com.orangehrmlive.qa.api;

import com.orangehrmlive.qa.utils.JsonUtils;
import com.orangehrmlive.qa.utils.TestSessionData;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.apache.log4j.Logger;
public class PersonalDetailsAPI extends ApiBase {
    private static final Logger logger = Logger.getLogger(PersonalDetailsAPI.class);

    @Step("Add Personal Details via API using JSON file: {filePath}")
    public static Response addPersonalDetails(String filePath) {
        String body = JsonUtils.loadJson(filePath).toString();
        String empID = TestSessionData.getEmployeeId();
        String empNumber = TestSessionData.getEmpNumber();

        body = body.replace("{{employeeId}}", empID);
        logger.info("Start Adding Personal Details");

        Response res = request()
                .body(body)
                .put("pim/employees/" + empNumber + "/personal-details");

        logger.info("Response Status: " + res.getStatusCode());

        if (res.statusCode() != 200)
            throw new RuntimeException("Personal details API failed: " + res.asString());

        return res;
    }
}
