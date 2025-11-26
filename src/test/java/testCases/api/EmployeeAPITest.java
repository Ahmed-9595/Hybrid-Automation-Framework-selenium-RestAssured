package testCases.api;

import base.TestBase;
import com.orangehrmlive.qa.api.EmployeeAPI;
import com.orangehrmlive.qa.pages.LoginPage;
import com.orangehrmlive.qa.utils.ConfigUtils;
import com.orangehrmlive.qa.utils.FilePaths;
import com.orangehrmlive.qa.utils.TestSessionData;
import org.apache.log4j.Logger;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotNull;

public class EmployeeAPITest extends TestBase {
    private static final Logger logger =Logger.getLogger(EmployeeAPITest.class);

    @BeforeClass
    public void setup() {
        getDriver().get(ConfigUtils.getInstance().getUrl("loginUrl"));
        LoginPage login = new LoginPage(getDriver());
        login.login("Admin", "admin123");
        login.captureSessionCookie();
        logger.info("Logged in via UI - Session cookie captured");

    }

    @Test(priority = 1)
    public void testCreateEmployee() {

        String employeeFilePath = FilePaths.EMPLOYEE_PATH;


        EmployeeAPI.createEmployee(employeeFilePath);


        String empNumber = TestSessionData.getEmpNumber();
        String employeeId = TestSessionData.getEmployeeId();

        assertNotNull(empNumber, "Employee Number should not be null");
        assertNotNull(employeeId, "Employee ID should not be null");
        assertFalse(empNumber.isEmpty(), "Employee Number should not be empty");
        assertFalse(employeeId.isEmpty(), "Employee ID should not be empty");

        logger.info("Employee created successfully!");
        logger.info("Employee Number: " + empNumber);
        logger.info("Employee ID: " + employeeId);
    }


}
