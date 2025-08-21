package Selenium_Task3;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

public class ExceptionHandlingDemo {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        try {
            driver.get("https://the-internet.herokuapp.com/");

            // Task 1: Handle NoSuchElementException
            try {
                WebElement missingElement = driver.findElement(By.id("nonExistingElement"));
                System.out.println("Found element: " + missingElement.getText());
            } catch (NoSuchElementException e) {
                System.out.println("Task 1: NoSuchElementException - Element not found!");
            }

            // Task 2: Handle TimeoutException
            try {
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("stillNotThere")));
            } catch (TimeoutException e) {
                System.out.println("Task 2: TimeoutException - Element didn't load in time!");
            }

        } finally {
            // Task 3: Always close browser
            driver.quit();
            System.out.println("Task 3: Browser closed in finally block.");
        }
    }
}
