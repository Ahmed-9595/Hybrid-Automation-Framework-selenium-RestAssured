package testCases.ui;

import base.TestBase;
import com.orangehrmlive.qa.api.EmployeeAPI;
import com.orangehrmlive.qa.pages.LoginPage;
import com.orangehrmlive.qa.pages.PIMPage;
import com.orangehrmlive.qa.utils.ConfigUtils;
import com.orangehrmlive.qa.utils.FilePaths;
import com.orangehrmlive.qa.utils.TestSessionData;
import org.apache.log4j.Logger;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class PIMPageTest extends TestBase {
    private static final Logger logger =Logger.getLogger(PIMPageTest.class);
    @BeforeMethod
    public void createEmp(){
        logger.info("navigate to login page");
        getDriver().get(ConfigUtils.getInstance().getUrl("loginUrl"));
        LoginPage login = new LoginPage(getDriver());
        login.login("Admin", "admin123");
        login.captureSessionCookie();
        logger.info("Logged in via UI - Session cookie captured");

        String employeeFilePath = FilePaths.EMPLOYEE_PATH;
        EmployeeAPI.createEmployee(employeeFilePath);
        logger.info("Employee created with number: " + TestSessionData.getEmpNumber());

    }
    @Test
    public void verifySearchAndOpenDetailsPage() {
        // Search and open employee in PIM
        PIMPage pim = new PIMPage(getDriver());
        pim
                .openPIM()
                .searchEmployee(TestSessionData.getEmployeeId())
                .openEmployeeDetails();

        // Verify navigation to details page
        assertTrue(getDriver().getCurrentUrl().contains("viewPersonalDetails") ||
                        getDriver().getCurrentUrl().contains(TestSessionData.getEmpNumber()),
                "Should navigate to employee details page");

        logger.info(" Search and open Employee Details Page completed successfully!");
    }



}
