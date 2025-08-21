package Selenium_Task3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class WorkingWithWebTable {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com/tables");

        // ===== Locate table1 =====
        WebElement table = driver.findElement(By.id("table1"));

        // ===== Task 1: Print all rows and columns =====
        List<WebElement> rows = table.findElements(By.xpath(".//tbody/tr"));
        for (WebElement row : rows) {
            List<WebElement> cols = row.findElements(By.tagName("td"));
            for (WebElement col : cols) {
                System.out.print(col.getText() + " | ");
            }
            System.out.println();
        }

        // ===== Task 2: Print email IDs =====
        System.out.println("\nEmail IDs:");
        for (WebElement row : rows) {
            String email = row.findElement(By.xpath("./td[3]")).getText();
            System.out.println(email);
        }

        // ===== Task 3: Find due amount of "Smith" =====
        for (WebElement row : rows) {
            String lastName = row.findElement(By.xpath("./td[1]")).getText();
            if (lastName.equalsIgnoreCase("Smith")) {
                String due = row.findElement(By.xpath("./td[4]")).getText();
                System.out.println("\nSmith's Due Amount: " + due);
                break;
            }
        }

        // ===== Task 4: Sort by "Last Name" and verify order =====
        driver.findElement(By.xpath("//table[@id='table1']//span[text()='Last Name']")).click();

        // Collect last names after sorting
        List<WebElement> sortedRows = table.findElements(By.xpath(".//tbody/tr/td[1]"));
        List<String> actualOrder = new ArrayList<>();
        for (WebElement cell : sortedRows) {
            actualOrder.add(cell.getText());
        }

        // Verify sorted order
        List<String> expectedOrder = new ArrayList<>(actualOrder);
        Collections.sort(expectedOrder);
        if (actualOrder.equals(expectedOrder)) {
            System.out.println("\nTable is sorted by Last Name correctly.");
        } else {
            System.out.println("\nSorting failed. Actual order: " + actualOrder);
        }

        driver.quit();
    }
}

