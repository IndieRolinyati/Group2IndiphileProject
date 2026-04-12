package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DashboardPage {
    WebDriver driver;

    @FindBy(xpath = "//*[@id=\"app-root\"]/div/div[1]/div[1]/div[2]/div/div[1]/h2")
    WebElement verifyDashboardHeading;

    @FindBy(xpath = "//*[@id=\"app-root\"]/nav/div[1]/div[2]/div[1]/button/span[2]")
    WebElement clickOnLearnButton;

    @FindBy(xpath = "//*[@id=\"app-root\"]/nav/div[1]/div[2]/div[1]/div/button[2]/span[2]")
    WebElement clickOnLearningMaterial;

    @FindBy(id = "tab-btn-web")
    WebElement clickAutomationAdvance;

    @FindBy(xpath = "//*[@id=\"assessment-instructions\"]/summary")
    WebElement clickInventoryFormRequirements;



    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    public void verifyDashboardPageIsDisplayed(){ verifyDashboardHeading.isDisplayed(); }
    public void clickOnLearnButton(){ clickOnLearnButton.click(); }
    public void setClickOnLearningMaterial() { clickOnLearningMaterial.click(); }
    public void clickAutomationAdvance() { clickAutomationAdvance.click();}
    public void clickInventoryFormRequirements() { clickInventoryFormRequirements.click();}







}
