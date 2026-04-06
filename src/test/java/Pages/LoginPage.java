package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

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

    //page actions
    public void VerifyLoginPageIsDisplayed(){
        verifyLoginHeading.isDisplayed(); }

    public void enterEmail(String email){
        emailField.sendKeys("indiphilerolinyati@gmail.com"); }

    public void enterPassword(String password){
        passwordField.sendKeys("#Zizibusiso2"); }

    public void clickLoginButton(){
        submitButton.click(); } }

}