package Utills.SeleniumQuestions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class Pratice {

    static void main() {


        WebDriver driver = new ChromeDriver();
        Wait<WebDriver> wait = new WebDriverWait(driver, Duration.ofSeconds(3));

        String xpath = "//div[@id ='nav-al-wishlist']//ul//a";

        List<WebElement> webElementList = driver.findElements(By.xpath(xpath));
        webElementList.getFirst();
        wait.until(ExpectedConditions.visibilityOf(webElementList.getFirst()));
        List<WebElement> y = wait.until(ExpectedConditions.visibilityOfAllElements(webElementList));

     for(WebElement eachWeb : webElementList)
     {
         System.out.println(eachWeb.getText());
     }
        WebElement x = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));









    }
}
