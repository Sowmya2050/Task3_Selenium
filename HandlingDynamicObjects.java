package Selenium_Task3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.NoSuchElementException;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;

public class HandlingDynamicObjects {
	    public static void main(String[] args) {
	        // Setup
	        WebDriverManager.chromedriver().setup();
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        driver.get("https://the-internet.herokuapp.com/dynamic_loading/2");

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	        try {
	            // ===== Task 1: Click Start and wait until text appears =====
	            WebElement startBtn = driver.findElement(By.xpath("//div[@id='start']/button[contains(text(),'Start')]"));
	            startBtn.click();

	            WebElement finishText = wait.until(
	                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='finish']/h4"))
	            );
	            System.out.println("Text after loading: " + finishText.getText());

	            // ===== Task 2: Locate elements using contains() =====
	            WebElement header = driver.findElement(By.xpath("//div[contains(@id,'content')]/div/h4"));
	            System.out.println("Header located with contains(): " + header.getText());

	        } catch (NoSuchElementException e) {
	            // ===== Task 3: Handle NoSuchElementException =====
	            System.out.println("Element not found: " + e.getMessage());

	        } finally {
	            driver.quit();
	        }
	    }
	}



