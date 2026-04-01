
package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ProductsPage {
    WebDriver driver;
    WebDriverWait wait;

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void applyBrandFilter(String brandName) {
        
        String css = "input[value='" + brandName.trim() + "'] + span";
        WebElement filter = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(css)));
       ((JavascriptExecutor) driver).executeScript("arguments[0].click();", filter);
        System.out.println("Log: Filtered by " + brandName);
    }

    public void addSpecificProduct(String productName) {
        String xpath = "//p[text()='" + productName.trim() + "']/../div[@class='shelf-item__buy-btn']";
        
        try {
            WebElement buyBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
            buyBtn.click();
            System.out.println("Log: Added " + productName + " to cart.");
        } catch (TimeoutException e) {
            System.out.println("Error: Could not find " + productName + ". Ensure it matches the brand filter!");
            throw e;
        }
    }
}