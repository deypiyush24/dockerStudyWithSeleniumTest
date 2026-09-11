package Utills;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.function.Function;

public class demo {

    static void main() {
        System.out.println("Hello World");
        ChromeOptions options = new ChromeOptions();

        WebDriver webDriver = new ChromeDriver();
        ThreadLocal<WebDriver> driver = new ThreadLocal<>();
        driver.set(webDriver);
        WebDriver driver2 = driver.get();
        driver2.get("https://www.amazon.in/");
        driver2.manage().window().fullscreen();
        Wait<WebDriver> webDriverWait = new WebDriverWait(driver2, Duration.ofSeconds(2));
        By searchBox  = By.cssSelector("[id='twotabsearchtextbox']");
        webDriverWait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        driver2.findElement(searchBox).sendKeys("iphone");
        driver2.findElement(By.id("nav-search-submit-button")).click();

        final String xpath = "//div[@data-cy ='title-recipe']//h2";








        driver2.quit();


    }
}
