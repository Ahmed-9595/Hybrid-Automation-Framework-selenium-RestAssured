package testCases.ui;

import base.TestBase;
import com.orangehrmlive.qa.api.EmployeeAPI;
import com.orangehrmlive.qa.pages.JobDetailsPage;
import com.orangehrmlive.qa.pages.LoginPage;
import com.orangehrmlive.qa.pages.PIMPage;
import com.orangehrmlive.qa.utils.ConfigUtils;
import com.orangehrmlive.qa.utils.FilePaths;
import com.orangehrmlive.qa.utils.JsonUtils;
import com.orangehrmlive.qa.utils.TestSessionData;
import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class JobDetailsUITest extends TestBase {
    private static final Logger logger =Logger.getLogger(JobDetailsUITest.class);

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
        PIMPage pim = new PIMPage(getDriver());
        pim
                .openPIM()
                .searchEmployee(TestSessionData.getEmployeeId())
                .openEmployeeDetails();

    }

    @Test
    public void verifyJobDetailsFlow() {
        JobDetailsPage job = new JobDetailsPage(getDriver());
        // setup Data
        String file = FilePaths.JOB_DETAILS_PATH;
        String joinDate = JsonUtils.getValue(file, "joinedDate");
        String jobTitle = JsonUtils.getValue(file, "jobTitle");
        String status = JsonUtils.getValue(file, "employmentStatus");
        String unit = JsonUtils.getValue(file, "subUnit");
        String location = JsonUtils.getValue(file, "location");

        // Execution
        job
                .openJobTab()
                .fillJobDetails(joinDate,jobTitle,status,unit,location)
                .clickSave();
        //Assertion
        Assert.assertTrue(job.verifySuccessMessage(), "Job details saved successfully");
    }
}
