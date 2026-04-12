package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf;

public class LoginPage {

    WebDriver driver;

    @FindBy(xpath = "//*[@id=\"login-heading\"]/span")
    WebElement verifyLoginHeading;
    //page factory will wait for the element to be visible before proceeding with the test execution,
    // ensuring that the test does not fail due to timing issues related to element visibility.
    @FindBy(id = "login-email")
    WebElement emailField;

    @FindBy(id = "login-password")
    WebElement passwordField;

    @FindBy(id = "login-submit")
    WebElement submitButton;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    //page actions
    public void verifyLoginPageIsDisplayed(){
        new WebDriverWait(driver, Duration.ofSeconds(15)).until(visibilityOf(verifyLoginHeading));
        verifyLoginHeading.isDisplayed(); }

    public void enterEmail(String email){
        emailField.sendKeys(email); }

    public void enterPassword(String password){
        passwordField.sendKeys(password); }

    public void clickLoginButton(){
        submitButton.click(); }




}