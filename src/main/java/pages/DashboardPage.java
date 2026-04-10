package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class DashboardPage {
    WebDriver driver;
    WebDriverWait wait;

    // Locator using @FindBy 
    @FindBy(xpath = "//span[text()='PIM']")
    private WebElement menuPIM;

    public DashboardPage(WebDriver driver) {
        this.driver = driver; 
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // This line is essential to initialize the @FindBy elements
        PageFactory.initElements(driver, this);
    }

    public void clickPIM() {
        // Wait until the PIM menu is visible before clicking
        wait.until(ExpectedConditions.visibilityOf(menuPIM)).click();
    }
   
}