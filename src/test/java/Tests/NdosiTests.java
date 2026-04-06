package Tests;

import Pages.LoginPage;
import org.testng.annotations.Test;

@Test
public class NdosiTests extends Base {

    public void verifyHomePageIsDisplayed() {
        homePage.verifyHomePageIsDisplayed();
    }
    @Test(dependsOnMethods = "verifyHomePageIsDisplayed")
    public void clickLoginButton() {
        homePage.clickLoginButton();

    }

    @Test(dependsOnMethods = "cickLoginButton")
    public void userEnterEmail() {
        LoginPage.enterEmail();

    }
    @Test(dependsOnMethods = "verifyHomePageIsDisplayed")
    public void userEnterPassword() {
        LoginPage.enterPasswowrd();
    }
    @Test (dependsOnMethods = "userEnterPassword")
    public void clickSubmitButton() {
        homePage.clickSubmitButton();





}
