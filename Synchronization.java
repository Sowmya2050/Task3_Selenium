package Selenium_Task3;


import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
import java.util.NoSuchElementException;

public class Synchronization {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/dynamic_controls");

        // Task 1: Thread.sleep() - Wait for "It's gone!" message
        WebElement removeButton = driver.findElement(By.xpath("//button[contains(text(),'Remove')]"));
        removeButton.click();
        Thread.sleep(5000);
        System.out.println("Task 1: Message - " + driver.findElement(By.id("message")).getText());

        // Task 2: Implicit Wait - check if input box is enabled
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebElement enableButton = driver.findElement(By.xpath("//button[contains(text(),'Enable')]"));
        enableButton.click();
        WebElement inputBox = driver.findElement(By.xpath("//input[@type='text']"));
        System.out.println("Task 2: Input box enabled? " + inputBox.isEnabled());

        // Task 3: Explicit Wait - wait until button is clickable
        WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement disableButton = explicitWait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Disable')]")));
        System.out.println("Task 3: Button text is now - " + disableButton.getText());

        // Task 4: Fluent Wait with polling - wait for message element
        Wait<WebDriver> fluentWait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofMillis(500))
                .ignoring(NoSuchElementException.class);

        WebElement message = fluentWait.until(d -> d.findElement(By.id("message")));
        System.out.println("Task 4: Fluent Wait message - " + message.getText());

        driver.quit();
    }
}

