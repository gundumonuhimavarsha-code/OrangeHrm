package tests;
import base.BaseTest;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.DashboardPage;
import pages.PIMPage;
import utils.ConfigReader;

public class EmployeeTest extends BaseTest { 

    @Test
    public void testAddEditEmployee() throws InterruptedException {
        LoginPage lp = new LoginPage(driver);
        DashboardPage dp = new DashboardPage(driver);
        PIMPage pim = new PIMPage(driver); 

        // 1. Login
        lp.login(ConfigReader.getProperty("username"), ConfigReader.getProperty("password"));

        // 2. Navigate to PIM
        dp.clickPIM();
        
        // 3. Add Employee
        pim.addEmployee("HimaVarsha", "Gundumonu", "Varsha_33", "Varsha@123");

        // 4. Edit Details (Assuming redirect to Personal Details after Save)
        pim.editPersonalDetails();
    }
}