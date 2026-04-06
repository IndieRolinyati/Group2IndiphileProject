package Utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

public class BrowserFactory {

    static WebDriver driver;

        //parameter that has the choice of browser and url used
        public static WebDriver startBrowser(String browserChoice, String url) {

            if (browserChoice.equalsIgnoreCase("chrome")) {
                driver = new ChromeDriver();
            } else if (browserChoice.equalsIgnoreCase("firefox")) {
                driver = new FirefoxDriver();
            } else if (browserChoice.equalsIgnoreCase("edge")) {
                driver = new EdgeDriver();
            } else {
                driver= new InternetExplorerDriver(); //default to internet explorer if the user does not specify a browser or specifies an invalid browser
            }

            driver.manage().window().maximize();
            driver.get(url);
            return driver;
        }
}
