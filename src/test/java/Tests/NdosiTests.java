package Tests;

import Utils.ReadFromFile;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class NdosiTests extends Base {
    @Test
    public void verifyHomePageIsDisplayed() {
        homePage.verifyHomePageIsDisplayed();
    }
    @Test(dependsOnMethods = "verifyHomePageIsDisplayed")
    public void clickLoginButton() {
        homePage.clickLoginButton();
    }
    @Test(dependsOnMethods = "clickLoginButton")
    public void loginPageIsDisplayed(){
        loginPage.verifyLoginPageIsDisplayed();
    }
    @Test(dependsOnMethods = "loginPageIsDisplayed")
    public void userEnterEmail() {
        loginPage.enterEmail(ReadFromFile.email);
    }
    @Test(dependsOnMethods = "userEnterEmail")
    public void userEnterPassword() {
        loginPage.enterPassword(ReadFromFile.password);
    }
    @Test(dependsOnMethods = "userEnterPassword")
    public void userClickLoginButton() {
        loginPage.clickLoginButton();
    }
    @Test(dependsOnMethods = "userClickLoginButton")
    public void dashboardPageIsDisplayed(){
        dashboardPage.verifyDashboardPageIsDisplayed();
    }
    @Test(dependsOnMethods = "dashboardPageIsDisplayed")
    public void userClickOnLearnButton() {
        dashboardPage.clickOnLearnButton();
    }
    @Test(dependsOnMethods = "userClickOnLearnButton")
    public void userClickOnLearningMaterial() {
        dashboardPage.setClickOnLearningMaterial();
    }
    @Test(dependsOnMethods = "userClickOnLearningMaterial")
    public void userClickAutomationAdvance() {
        dashboardPage.clickAutomationAdvance();
    }
    @Test(dependsOnMethods = "userClickAutomationAdvance")
    public void clickInventoryFormRequirements() {
        dashboardPage.clickInventoryFormRequirements();
    }
    @Test(dependsOnMethods = "clickInventoryFormRequirements")
    public void clickDeviceType() {
        inventoryPurchasePage.clickDeviceType();
    }
    @Test(dependsOnMethods = "clickDeviceType")
    public void clickPhone() {
        inventoryPurchasePage.clickPhone();
    }
    @Test(dependsOnMethods = "clickPhone")
    public void clickBrand() {
        inventoryPurchasePage.clickBrand();
    }
    @Test(dependsOnMethods = "clickBrand")
    public void clickApple() {
        inventoryPurchasePage.clickApple();
    }
    @Test(dependsOnMethods = "clickApple")
    public void select128GB() {
        inventoryPurchasePage.select128GB();
    }
    @Test(dependsOnMethods = "select128GB")
    public void clickColor() {
        inventoryPurchasePage.clickColor();
    }
    @Test(dependsOnMethods = "clickColor")
    public void selectBlue() {
        inventoryPurchasePage.selectBlue();
    }
    @Test(dependsOnMethods = "selectBlue")
    public void userEnterQuantity() {
        inventoryPurchasePage.enterQuantity(ReadFromFile.quantity);
    }
    @Test(dependsOnMethods = "userEnterQuantity")
    public void userEnterAddress() {
        inventoryPurchasePage.enterAddress(ReadFromFile.address);
    }
    @Test(dependsOnMethods = "userEnterAddress")
    public void userClickNext() {
        inventoryPurchasePage.clickNext();
    }
    @Test(dependsOnMethods = "userClickNext")
    public void userclickExpressShipping() {
        inventoryPurchasePage.clickExpressShipping();
    }
    @Test(dependsOnMethods = "userclickExpressShipping")
    public void userclick1yrWarranty() {
        inventoryPurchasePage.click1yrWarranty();
    }
    @Test(dependsOnMethods = "userclick1yrWarranty")
    public void userEnterDiscount() {
        inventoryPurchasePage.enterDiscountCode(ReadFromFile.discountCode);
    }
    @Test(dependsOnMethods = "userEnterDiscount")
    public void userClickApplyButton() {
        inventoryPurchasePage.clickApplyButton();
    }
    @Test(dependsOnMethods = "userClickApplyButton")
    public void userClickConfirmPurchase() {
        inventoryPurchasePage.clickConfirmPurchase();
    }

    @AfterTest //annotation after all the tests have run, it will execute this method to close the browser
    public void closeBrowser() {
        driver.quit();
    }





}
