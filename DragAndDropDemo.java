package Selenium_Task3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import io.github.bonigarcia.wdm.WebDriverManager;

public class DragAndDropDemo {
	    public static void main(String[] args) throws InterruptedException {
	        // Setup driver
	        WebDriverManager.chromedriver().setup();
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        driver.get("https://the-internet.herokuapp.com/drag_and_drop");

	        WebElement columnA = driver.findElement(By.id("column-a"));
	        WebElement columnB = driver.findElement(By.id("column-b"));
	        Actions actions = new Actions(driver);

	        // ===== Task 1: Drag A to B using dragAndDrop() =====
	        actions.dragAndDrop(columnA, columnB).perform();
	        Thread.sleep(1000);
	        String textA = driver.findElement(By.xpath("//div[@id='column-a']/header")).getText();
	        String textB = driver.findElement(By.xpath("//div[@id='column-b']/header")).getText();
	        System.out.println("After A->B: Column A = " + textA + ", Column B = " + textB);

	        // ===== Task 2: Drag B to A using dragAndDrop() =====
	        actions.dragAndDrop(columnB, columnA).perform();
	        Thread.sleep(1000);
	        textA = driver.findElement(By.xpath("//div[@id='column-a']/header")).getText();
	        textB = driver.findElement(By.xpath("//div[@id='column-b']/header")).getText();
	        System.out.println("After B->A: Column A = " + textA + ", Column B = " + textB);

	        // ===== Task 3: Click-Hold-Move-Release sequence =====
	        actions.clickAndHold(columnA)
	               .moveToElement(columnB)
	               .release()
	               .perform();
	        Thread.sleep(1000);
	        textA = driver.findElement(By.xpath("//div[@id='column-a']/header")).getText();
	        textB = driver.findElement(By.xpath("//div[@id='column-b']/header")).getText();
	        System.out.println("After Click-Hold-Move: Column A = " + textA + ", Column B = " + textB);

	        driver.quit();
	    }
	}



