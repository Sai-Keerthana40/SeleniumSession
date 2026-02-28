package Test;
//first
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BasicScript {
    public static void main(String[] args) {

        // Set path to ChromeDriver

        // Initialize driver
        WebDriver driver = new ChromeDriver();

        // Open URL
        driver.get("https://www.google.com");

        // Print title
        System.out.println("Page Title: " + driver.getTitle());

        // Find search box
        WebElement searchBox = driver.findElement(By.name("q"));

        // Type text
        searchBox.sendKeys("Selenium Java");

        // Submit
        searchBox.submit();

        // Wait for results
        try { Thread.sleep(3000); } catch (InterruptedException e) { }

        // Close browser
        driver.quit();
    }
}
