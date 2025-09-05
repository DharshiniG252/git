package Automation;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class JobTitlesPage {
    WebDriver driver;

    By jobList = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/div[3]/div/div[2]/div");
    By addButton = By.cssSelector("button.oxd-button--secondary");
    By jobTitleInput = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div[2]/input");
    By saveButton = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[5]/button[2]");
    By profileDropdown = By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[3]/ul/li/span");
    By logoutLink = By.xpath("//a[text()='Logout']");

    public JobTitlesPage(WebDriver driver) {
        this.driver = driver;
    }

    public void printJobTitles() {
        List<WebElement> jobs = driver.findElements(jobList);
        for (WebElement job : jobs) {
            System.out.println(job.getText());
            System.out.println("");
        }
    }
    

    public void addJobTitle(String title) {
        driver.findElement(addButton).click();
        driver.findElement(jobTitleInput).sendKeys(title);
        driver.findElement(saveButton).click();
    }

    public void logout() {
        driver.findElement(profileDropdown).click();
        driver.findElement(logoutLink).click();
    }
}
