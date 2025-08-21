package Selenium_Task3;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class HandlingIframe {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/iframe");

        // ===== Switch to iframe =====
        driver.switchTo().frame("mce_0_ifr");
        WebElement editor = driver.findElement(By.id("tinymce"));

        // Task 1: Type "Hello Selenium"
        editor.sendKeys(Keys.CONTROL + "a");
        editor.sendKeys(Keys.DELETE);
        editor.sendKeys("Hello Selenium");
        Thread.sleep(1000);

        // Task 2: Clear text and type full name
        editor.sendKeys(Keys.CONTROL + "a");
        editor.sendKeys(Keys.DELETE);
        editor.sendKeys("Sowmya Kundeti");
        Thread.sleep(1000);

        // Task 3: Switch back to default content and verify header
        driver.switchTo().defaultContent();
        WebElement header = driver.findElement(By.tagName("h3"));
        if (header.isDisplayed()) {
            System.out.println("Header visible: " + header.getText());
        } else {
            System.out.println("Header not visible!");
        }

        driver.quit();
    }
}
