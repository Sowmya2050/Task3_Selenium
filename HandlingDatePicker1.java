package Selenium_Task3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;
import java.time.LocalDate;
import java.util.concurrent.TimeUnit;
public class HandlingDatePicker1 {
    public static void main(String[] args) throws InterruptedException {
        // Setup
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(5000));

        driver.manage().window().maximize();

        // Open datepicker demo page
        driver.get("https://jqueryui.com/datepicker/");
        driver.switchTo().frame(driver.findElement(By.className("demo-frame")));

        WebElement dateInput = driver.findElement(By.id("datepicker"));
        dateInput.click();

        // ===== Task 1: Select 15th of current month =====
        driver.findElement(By.xpath("//a[text()='15']")).click();
        Thread.sleep(1000);

        // Clear and reopen the datepicker for next task
        dateInput.clear();
        dateInput.click();

        // ===== Task 2: Select a date 2 months ahead =====
        for (int i = 0; i < 2; i++) {
            driver.findElement(By.xpath("//a[@title='Next']")).click();
            Thread.sleep(500);
        }
        driver.findElement(By.xpath("//a[text()='15']")).click();
        Thread.sleep(1000);

        // Clear and reopen again for dynamic date
        dateInput.clear();
        dateInput.click();

        // ===== Task 3: Select today's date dynamically =====
        LocalDate today = LocalDate.now();
        int day = today.getDayOfMonth();

        driver.findElement(By.xpath("//a[text()='" + day + "']")).click();
        Thread.sleep(1000);

        // Close browser
        driver.quit();
    }
}
