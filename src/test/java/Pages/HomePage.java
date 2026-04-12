package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage {

    WebDriver driver;
    //verify that the Homepage is displayed
    @FindBy(id = "overview-hero")
    WebElement verify_homePage;

    @FindBy(xpath = "//*[@id=\"app-root\"]/nav/div[1]/div[3]/button/span[2]")
    WebElement loginButton;

    public HomePage(WebDriver driver){ this.driver = driver;} //constructor holds a session on the Base class

    public void clickLoginButton(){ loginButton.click();} //method created

    public void verifyHomePageIsDisplayed(){

        verify_homePage.isDisplayed();}

}
