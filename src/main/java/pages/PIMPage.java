package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class PIMPage {
    WebDriver driver;
    WebDriverWait wait;

    // --- Add Employee Locators ---
    @FindBy(xpath = "//a[text()='Add Employee']")
    private WebElement btn_add;

    @FindBy(name = "firstName")
    private WebElement txt_firstName;

    @FindBy(name = "lastName")
    private WebElement txt_lastName;

    @FindBy(xpath = "//span[contains(@class, 'oxd-switch-input')]")
    private WebElement chk_loginDetails;

    @FindBy(xpath = "//label[text()='Username']/../../div[2]/input")
    private WebElement txt_userName;

    @FindBy(xpath = "//label[text()='Password']/../../div[2]/input")
    private WebElement txt_password;

    @FindBy(xpath = "//label[text()='Confirm Password']/../../div[2]/input")
    private WebElement txt_confirmPass;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement btn_saveAdd;

    // --- Edit Personal Details Locators ---
    @FindBy(xpath = "//label[text()='Nationality']/../../div[2]//div[@class='oxd-select-text-input']")
    private WebElement dd_nationality;

    @FindBy(xpath = "//label[text()='Marital Status']/../../div[2]//div[@class='oxd-select-text-input']")
    private WebElement dd_marital;

    @FindBy(xpath = "//span[text()='Single']")
    private WebElement opt_single;

    @FindBy(xpath = "//label[text()='Female']/span")
    private WebElement radio_female;

    @FindBy(xpath = "(//button[@type='submit'])[1]")
    private WebElement btn_saveEdit;

    public PIMPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        // This line is critical for @FindBy to work
        PageFactory.initElements(driver, this);
    }

    // Helper Method to handle clicks robustly using WebElements
    private void safeClick(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element)).click();
        } catch (Exception e) {
            // JS fallback if element is obscured
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    public void addEmployee(String fname, String lname, String user, String pass) {
        safeClick(btn_add);
        txt_firstName.sendKeys(fname);
        txt_lastName.sendKeys(lname);
        
        safeClick(chk_loginDetails);
        
        wait.until(ExpectedConditions.visibilityOf(txt_userName)).sendKeys(user);
        txt_password.sendKeys(pass);
        txt_confirmPass.sendKeys(pass);
        
        safeClick(btn_saveAdd);
    }

    public void editPersonalDetails() throws InterruptedException {
        // Wait for page to refresh to 'Personal Details' view
        wait.until(ExpectedConditions.visibilityOf(dd_nationality));
        Thread.sleep(2000);
        

        // Marital Status dropdown
        safeClick(dd_marital);
        safeClick(opt_single);

        // Gender Radio
        safeClick(radio_female);

        // Final Save for Personal Details
        safeClick(btn_saveEdit);
    }
}