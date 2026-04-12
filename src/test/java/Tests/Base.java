package Tests;

import Pages.DashboardPage;
import Pages.HomePage;
import Pages.InventoryPurchasePage;
import Pages.LoginPage;
import Utils.BrowserFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class Base {

    protected WebDriver driver;
    protected HomePage homePage;
    protected LoginPage loginPage;
    protected DashboardPage dashboardPage;
    protected InventoryPurchasePage inventoryPurchasePage;

    @BeforeClass
    public void setUp() {
        driver = BrowserFactory.startBrowser("chrome", "https://ndosisimplifiedautomation.vercel.app/");

        homePage = PageFactory.initElements(driver, HomePage.class); //constructor for the session on the home page or instantiation
        loginPage = PageFactory.initElements(driver, LoginPage.class); //constructor for the session on the login page
        dashboardPage = PageFactory.initElements(driver, DashboardPage.class); //constructor for the session on the dashboard page
        inventoryPurchasePage = PageFactory.initElements(driver, InventoryPurchasePage.class); //constructor for the session on the inventory page

    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();

        }
    }
}
