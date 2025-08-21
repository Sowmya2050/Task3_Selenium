package Selenium_Task3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.util.Set;

public class HandlingMultipleTabs {
	    public static void main(String[] args) throws InterruptedException {
	        // Setup Chrome
	        WebDriverManager.chromedriver().setup();
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        // Open URL
	        driver.get("https://the-internet.herokuapp.com/windows");

	        // Store parent window ID
	        String parentWindow = driver.getWindowHandle();

	        // ===== Task 1: Click "Click Here" and switch to new tab =====
	        driver.findElement(By.linkText("Click Here")).click();

	        // Get all windows and switch to child
	        Set<String> allWindows = driver.getWindowHandles();
	        for (String win : allWindows) {
	            if (!win.equals(parentWindow)) {
	                driver.switchTo().window(win);
	                break;
	            }
	        }

	        // Print title of child window
	        System.out.println("Child window title: " + driver.getTitle());

	        // ===== Task 2: Close child window and switch back =====
	        driver.close(); // closes child
	        driver.switchTo().window(parentWindow);

	        // ===== Task 3: Verify parent page text =====
	        WebElement text = driver.findElement(By.xpath("//h3[text()='Opening a new window']"));
	        if (text.isDisplayed()) {
	            System.out.println("Parent page text is visible: " + text.getText());
	        } else {
	            System.out.println("Parent page text is NOT visible.");
	        }

	        // Close browser
	        driver.quit();
	    }
	}


