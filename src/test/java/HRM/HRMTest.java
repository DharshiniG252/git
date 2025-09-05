package HRM;

import org.testng.annotations.Test;

import Automation.DashboardPage;
import Automation.JobTitlesPage;
import Automation.LoginTest;
import utils.BaseTest;


public class HRMTest extends BaseTest {

    @Test
    public void verifyJobTitleAddition() throws InterruptedException {
        LoginTest loginPage = new LoginTest(driver);
        DashboardPage dashboardPage = new DashboardPage(driver);
        JobTitlesPage jobTitlesPage = new JobTitlesPage(driver);

        loginPage.login("Admin", "admin123");

        if (dashboardPage.isDashboardDisplayed()) {
            System.out.println("Dashboard URL verified.");
        } else {
            System.out.println("Dashboard URL not found.");
        }

        dashboardPage.navigateToJobTitles();
        jobTitlesPage.printJobTitles();
        jobTitlesPage.addJobTitle("Automation Tester");

        Thread.sleep(5000); // Optional: Replace with explicit wait
        jobTitlesPage.logout();
    }
}
