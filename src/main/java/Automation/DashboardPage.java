package Automation;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage {
    WebDriver driver;

    By adminTab = By.xpath("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[1]/a");
    By jobMenu = By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[2]/nav/ul/li[2]");
    By jobTitlesOption = By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[2]/nav/ul/li[2]/ul/li[1]/a");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isDashboardDisplayed() {
        return driver.getCurrentUrl().contains("dashboard");             
    }

    public void navigateToJobTitles() {
        driver.findElement(adminTab).click();
        driver.findElement(jobMenu).click();
        driver.findElement(jobTitlesOption).click();
    }
    System.out.println("Automation");
}

