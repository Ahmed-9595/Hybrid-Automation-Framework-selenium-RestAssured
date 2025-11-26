package testCases.ui;

import base.TestBase;
import com.github.javafaker.Faker;
import com.orangehrmlive.qa.api.EmployeeAPI;
import com.orangehrmlive.qa.pages.ContactDetailsPage;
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

public class ContactDetailsUITest extends TestBase {
    private static final Logger logger =Logger.getLogger(ContactDetailsUITest.class);
    private static Faker faker =new Faker();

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
    public void verifyContactDetailsFlow() {

        ContactDetailsPage contact = new ContactDetailsPage(getDriver());
        String file = FilePaths.CONTACT_DETAILS_PATH;


        String s1 = faker.address().streetAddress();
        String s2 = faker.address().secondaryAddress();
        String city = JsonUtils.getValue(file, "city");
        String state = JsonUtils.getValue(file, "state");
        String zip = JsonUtils.getValue(file, "zip");
        String mobile = JsonUtils.getValue(file, "mobile");
        String email = "test"+System.currentTimeMillis()+"@mail.com";

        logger.info("Start filling Contact info");
        contact
                .openContactTab()
                .fillContact(s1, s2, city, state, zip, mobile, email)
                .save();

        logger.info("Verifying success message");
        Assert.assertTrue(contact.verifySuccess(),"Success message not display");

        contact.uploadFile(FilePaths.FILE_PATH);

        logger.info("Verifying success message");
        Assert.assertTrue(contact.verifySuccess(),"Success message not display");
        Assert.assertEquals(contact.getAttachmentCount(), 1, "Attachment record should be 1");
    }


}
