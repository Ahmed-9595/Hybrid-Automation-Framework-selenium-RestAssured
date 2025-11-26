package testCases.api;

import base.TestBase;
import com.orangehrmlive.qa.api.EmployeeAPI;
import com.orangehrmlive.qa.api.PersonalDetailsAPI;
import com.orangehrmlive.qa.pages.LoginPage;
import com.orangehrmlive.qa.utils.ConfigUtils;
import com.orangehrmlive.qa.utils.FilePaths;
import com.orangehrmlive.qa.utils.TestSessionData;
import org.apache.log4j.Logger;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;

public class PersonalDetailsAPITest extends TestBase {
    private static final Logger logger =Logger.getLogger(PersonalDetailsAPITest.class);

    @BeforeClass
    public void setup() {
        getDriver().get(ConfigUtils.getInstance().getUrl("loginUrl"));
        LoginPage login = new LoginPage(getDriver());
        login.login("Admin", "admin123");
        login.captureSessionCookie();
        logger.info("Logged in via UI - Session cookie captured");

    }
    @BeforeMethod
    public void createEmployeeBeforeTest() {
        String employeeFilePath = FilePaths.EMPLOYEE_PATH;
        EmployeeAPI.createEmployee(employeeFilePath);

        logger.info("Employee created with number: " + TestSessionData.getEmpNumber());
    }

    @Test(priority = 1)
    public void testAddPersonalDetails() {

        String filePath = FilePaths.PERSONAL_DETAILS_PATH;
        String empNumberBefore = TestSessionData.getEmpNumber();


        PersonalDetailsAPI.addPersonalDetails(filePath);


        String empNumberAfter = TestSessionData.getEmpNumber();

        assertNotNull(empNumberBefore, "Employee number should exist before adding details");
        assertNotNull(empNumberAfter, "Employee number should exist after adding details");
        assertEquals(empNumberBefore, empNumberAfter, "Employee number should remain the same");

        logger.info("Personal details added successfully for employee: " + empNumberAfter);
    }
}
