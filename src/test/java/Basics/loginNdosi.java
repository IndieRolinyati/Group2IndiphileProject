package Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class loginNdosi {

    WebDriver driver;

    @Test
    public void loginWithValidDetails() throws InterruptedException {
        driver = new ChromeDriver();
        Thread.sleep(3000);
        driver.manage().window().maximize();
        driver.get("https://ndosisimplifiedautomation.vercel.app/"); //Homepage
        driver.findElement(By.xpath("//*[@id=\"app-root\"]/nav/div[1]/div[3]/button/span[2]")).click();
        Thread.sleep(3000);
        driver.findElement(By.id("login-email")).sendKeys("indiphilerolinyati@gmail.com"); //login page
        driver.findElement(By.id("login-password")).sendKeys("#Zizibusiso2");
        driver.findElement(By.xpath("//*[@id=\"login-submit\"]")).click();
        Thread.sleep(5000);
        driver.findElement(By.xpath("//*[@id=\"app-main-content\"]/section/div[1]/h2")).isDisplayed(); //Dashboard page
        driver.findElement(By.xpath("//*[@id=\"app-root\"]/nav/div[1]/div[2]/div[1]/button")).click();
        Thread.sleep(1000);
        driver.findElement(By.xpath("//*[@id=\"app-root\"]/nav/div[1]/div[2]/div[1]/div/button[2]/span[2]")).click();
        Thread.sleep(1000);
        driver.findElement(By.xpath("//*[@id=\"tab-btn-password\"]/span[2]")).click();
        Thread.sleep(1000);
        driver.findElement(By.id("name")).sendKeys("Indiphile");
        driver.findElement(By.id("email")).sendKeys("indiphilerolinyati@gmail.com");
        driver.findElement(By.id("age")).sendKeys("22");
        driver.findElement(By.id("gender")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[@id=\"gender\"]/option[3]")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("country")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[@id=\"country\"]/option[5]")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("experience")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[@id=\"experience\"]/option[2]")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("skill-selenium")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("comments")).sendKeys("I am stil learning");
        Thread.sleep(2000);
        driver.findElement(By.id("newsletter")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("terms")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("validate-btn")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("submit-btn")).click();
        Thread.sleep(5000);

        driver.quit();
    }

    @Test(priority = 1)
    public void LoginWithValidDetails() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://ndosisimplifiedautomation.vercel.app/");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[@id=\"app-root\"]/nav/div[1]/div[3]/button/span[1]")).click();
        Thread.sleep(2000);
        driver.findElement(By.id("login-email")).sendKeys("indiphilerolinyati@gmail.com");
        driver.findElement(By.id("login-password")).sendKeys("#Zizibusiso2");
        driver.findElement(By.xpath("//*[@id=\"login-submit\"]")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//*[@id=\"app-main-content\"]/section/div[1]/h2")).isDisplayed();//ended hear
        Thread.sleep(3000);
        driver.findElement(By.xpath("//*[@id=\"app-root\"]/nav/div[1]/div[2]/div[1]/button")).click();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//*[@id=\"app-root\"]/nav/div[1]/div[2]/div[1]/div/button[2]/span[2]")).click();
        Thread.sleep(3000);
        driver.findElement(By.id("tab-btn-web")).click();
        driver.findElement(By.xpath("//*[@id=\"assessment-instructions\"]/summary")).click();
        driver.findElement(By.id("deviceType")).click();
        driver.findElement(By.xpath("//*[@id=\"deviceType\"]/option[2]")).click();
        driver.findElement(By.id("brand")).click();
        driver.findElement(By.xpath("//*[@id=\"brand\"]/option[2]")).click();
        driver.findElement(By.id("storage-128GB")).click();
        driver.findElement(By.id("color")).click();
        driver.findElement(By.xpath("//*[@id=\"color\"]/option[4]")).click();
        driver.findElement(By.id("quantity")).sendKeys("2");
        driver.findElement(By.id("address")).sendKeys("123 Test Street");
        driver.findElement(By.id("inventory-next-btn")).click();
        driver.findElement(By.id("shipping-express")).click();
        driver.findElement(By.id("warranty-1yr")).click();
        driver.findElement(By.id("discount-code")).sendKeys("SAVE10");
        driver.findElement(By.id("apply-discount-btn")).click();
        driver.findElement(By.id("purchase-device-btn")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//*[@id=\"assessment-instructions\"]/summary")).click();
        driver.findElement(By.xpath("//*[@id=\"purchase-success-toast\"]/div[1]")).isDisplayed();
        driver.findElement(By.xpath("//*[@id=\"view-history-btn\"]")).click();
        driver.findElement(By.id("inventory-form")).isDisplayed();

    }
}