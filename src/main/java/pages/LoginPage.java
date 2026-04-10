package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    WebDriver driver;
    
    public LoginPage(WebDriver driver) {
        this.driver = driver;  
        // Initializing elements with PageFactory
        PageFactory.initElements(driver, this);
    }

    // Locators using @FindBy
    @FindBy(name = "username")
    private WebElement txtUsername; 

    @FindBy(name = "password")
    private WebElement txtPassword;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement btnLogin;

   

    public void login(String user, String pass) {
        txtUsername.sendKeys(user);
        txtPassword.sendKeys(pass);
        btnLogin.click();
    }
}