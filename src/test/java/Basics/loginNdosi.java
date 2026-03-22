package Basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class loginNdosi {

    WebDriver driver;

    @Test
    public void loginWithValidDetails() throws InterruptedException {

        driver= new ChromeDriver();
        driver.get("https://ndosisimplifiedautomation.vercel.app/#practice");
        Thread.sleep(3000);
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//*[@id=\"app-root\"]/nav/div[1]/div[3]/button/span[2]")).click();
        Thread.sleep(3000);
        driver.findElement(By.id("login-email")).sendKeys("indiphilerolinyati@gmail.com");
        driver.findElement(By.id("login-password")).sendKeys("#Zizibusiso2");
        driver.findElement(By.xpath("//*[@id=\"login-submit\"]")).click();
        Thread.sleep(5000);
        driver.findElement(By.xpath("//*[@id=\"app-main-content\"]/section/div[1]/h2")).isDisplayed();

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
        driver.findElement(By.id("submit-btn")).click();
        Thread.sleep(5000);
        driver.findElement(By.xpath("//*[@id=\"practice-section\"]/div[3]/div")).isDisplayed();
        driver.findElement(By.id("submissions-toggle-btn")).click();
        driver.findElement((By.id("view-submission-0"))).click();

        driver.quit();
    }
}
