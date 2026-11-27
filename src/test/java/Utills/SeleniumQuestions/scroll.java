package Utills.SeleniumQuestions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class scroll {


    static void main() {
        WebDriver driver = new ChromeDriver();
        JavascriptExecutor scrollTool = (JavascriptExecutor) driver;

// WAY A: Scroll down the page by a specific amount (like 500 pixels)
// The first number is left/right, the second number is up/down
        scrollTool.executeScript("window.scrollBy(0, 500)");

// WAY B: Scroll down until a specific item shows up on the screen
        WebElement targetItem = driver.findElement(By.id("special-footer"));
        scrollTool.executeScript("arguments[0].scrollIntoView(true);", targetItem);

// WAY C: Scroll all the way to the very bottom of the web page
        // document.body.scrollHeight ---> complete Length of the Body
        scrollTool.executeScript("window.scrollTo(0, document.body.scrollHeight)");
    }

    static void InfinteScroll(WebDriver driver) {
        JavascriptExecutor scrollTool = (JavascriptExecutor) driver;

// 2. Get the starting height of the page
        long lastHeight = (long) scrollTool.executeScript("return document.body.scrollHeight");
        boolean scrollingRequired = true;
// 3. Start a loop that will keep running until we break it
        while (scrollingRequired) {

            // 4. Scroll all the way to the current bottom of the page
            scrollTool.executeScript("window.scrollTo(0, document.body.scrollHeight);");

            // 5. Wait a few seconds for the new items to load (you will need to handle the exception)
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            // 6. Get the new height of the page after waiting
            long newHeight = (long) scrollTool.executeScript("return document.body.scrollHeight");

            // 7. If the height is exactly the same, nothing new loaded. We are at the end!
            if (newHeight == lastHeight) {
                scrollingRequired = false;
//            break; // Stop the loop
            } else {
                lastHeight = newHeight;
                scrollingRequired = true;

            }
            // 8. Otherwise, update our record of the height and loop again

        }
    }


}


