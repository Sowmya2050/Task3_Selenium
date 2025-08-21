package selenium_Task3;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingAlertBox {
    public static void main(String[] args) {
        // Set ChromeDriver path if not already in PATH
        System.setProperty("webdriver.chrome.driver", "C:\\path\\to\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Navigate to demo site
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");

        // Click on "Click for JS Alert"
        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();

        // Switch to alert
        Alert alert = driver.switchTo().alert();

        // Print alert text
        System.out.println("Alert Text: " + alert.getText());

        // Accept alert
        alert.accept();

        // Close browser
        driver.quit();
    }
}


