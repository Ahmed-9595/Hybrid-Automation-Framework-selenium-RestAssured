package testCases.ui;

import base.TestBase;
import com.github.javafaker.Faker;
import com.orangehrmlive.qa.api.EmployeeAPI;
import com.orangehrmlive.qa.api.PersonalDetailsAPI;
import com.orangehrmlive.qa.pages.*;
import com.orangehrmlive.qa.utils.*;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static org.testng.Assert.*;
@Feature("Employee Management")
public class FullEmployeeFlowTest extends TestBase {

    private static final Logger logger = Logger.getLogger(FullEmployeeFlowTest.class);
    private static Faker faker =new Faker();

    // -----------------------------
    // Test Data Fields
    // -----------------------------
    private String street1, street2, city, state, zip, mobile;
    private String joinedDate, jobTitle, employmentStatus, subUnit, location;
    private String contactEmail;

    @BeforeClass
    public void setupTestData() {
        logger.info("Loading test data from JSON files");

        // Contact data
        String contactFile = FilePaths.CONTACT_DETAILS_PATH;
        street1 = faker.address().streetAddress();
        street2 = faker.address().secondaryAddress();
        city = JsonUtils.getValue(contactFile, "city");
        state = JsonUtils.getValue(contactFile, "state");
        zip = JsonUtils.getValue(contactFile, "zip");
        mobile = JsonUtils.getValue(contactFile, "mobile");
        contactEmail = "test" + System.currentTimeMillis() + "@mail.com";

        // Job details data
        String jobFile = FilePaths.JOB_DETAILS_PATH;
        joinedDate = JsonUtils.getValue(jobFile, "joinedDate");
        jobTitle = JsonUtils.getValue(jobFile, "jobTitle");
        employmentStatus = JsonUtils.getValue(jobFile, "employmentStatus");
        subUnit = JsonUtils.getValue(jobFile, "subUnit");
        location = JsonUtils.getValue(jobFile, "location");

        logger.info("All test data loaded successfully");
    }
    @Story("Run the full employee flow ")
    @Test
    public void testFullEmployeeCreationFlow() {

        // -----------------------------
        // Step 1: Login (UI)
        // -----------------------------
        logger.info("Navigating to login page");
        getDriver().get(ConfigUtils.getInstance().getUrl("loginUrl"));

        LoginPage login = new LoginPage(getDriver());
        login.login("Admin", "admin123");
        login.captureSessionCookie();
        logger.info("Logged in successfully - Session cookie captured");

        // -----------------------------
        // Step 2: Create Employee (API)
        // -----------------------------
        logger.info("Creating employee via API");

        EmployeeAPI.createEmployee(FilePaths.EMPLOYEE_PATH);

        String employeeId = TestSessionData.getEmployeeId();
        String empNumber = TestSessionData.getEmpNumber();

        assertNotNull(employeeId, "Employee ID must not be null");
        logger.info("Employee created successfully:number " + empNumber);
        // -----------------------------
        // Step 3: Add Personal Details (API)
        // -----------------------------

        String empNumberBefore = TestSessionData.getEmpNumber();

        PersonalDetailsAPI.addPersonalDetails(FilePaths.PERSONAL_DETAILS_PATH);

        String empNumberAfter = TestSessionData.getEmpNumber();
        assertNotNull(empNumberBefore, "Employee number should exist before adding details");
        assertNotNull(empNumberAfter, "Employee number should exist after adding details");
        assertEquals(empNumberBefore, empNumberAfter, "Employee number should remain the same");

        logger.info("Personal details added successfully for employee: " + empNumberAfter);

        // -----------------------------
        // Step 4: Search and Open Details Page in UI
        // -----------------------------
        logger.info("Searching employee in UI");

        PIMPage pim = new PIMPage(getDriver());
        pim.openPIM()
                .searchEmployee(employeeId)
                .openEmployeeDetails();

        assertTrue(
                getDriver().getCurrentUrl().contains("viewPersonalDetails") ||
                        getDriver().getCurrentUrl().contains(empNumber),
                "Should be on personal details page"
        );

        logger.info("Employee details page opened successfully");

        // -----------------------------
        // Step 5: Fill Contact Details (UI)
        // -----------------------------
        logger.info("Filling contact details");

        ContactDetailsPage contactPage = new ContactDetailsPage(getDriver());
        contactPage.openContactTab()
                .fillContact(street1, street2, city, state, zip, mobile, contactEmail)
                .save();

        Assert.assertTrue(contactPage.verifySuccess(), "Success message not displayed");

        contactPage.uploadFile(FilePaths.FILE_PATH);

        Assert.assertTrue(contactPage.verifySuccess(), "Upload success message not displayed");
        Assert.assertEquals(contactPage.getAttachmentCount(), 1);

        logger.info("Contact details and file upload verified");

        // -----------------------------
        // Step 6: Fill Job Details (UI)
        // -----------------------------
        logger.info("Filling job details");

        JobDetailsPage jobPage = new JobDetailsPage(getDriver());
        jobPage.openJobTab()
                .fillJobDetails(joinedDate, jobTitle, employmentStatus, subUnit, location)
                .clickSave();

        Assert.assertTrue(jobPage.verifySuccessMessage(), "Job details not saved");

        logger.info("Job details saved successfully");
    }
}
