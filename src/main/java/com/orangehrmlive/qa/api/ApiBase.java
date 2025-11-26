package com.orangehrmlive.qa.api;

import com.orangehrmlive.qa.utils.ConfigUtils;
import com.orangehrmlive.qa.utils.TestSessionData;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;

public class ApiBase {
    public static RequestSpecification request() {
        return RestAssured.given()
                .baseUri(ConfigUtils.getInstance().getUrl("ApiBaseUrl"))
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("Cookie", "orangehrm=" + TestSessionData.getSessionCookie());
    }

}
