package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CheckoutPage {
    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    public CheckoutPage(WebDriver driver) { 
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.js = (JavascriptExecutor) driver;
    }

    public void fillShipping() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstNameInput"))).sendKeys("Demo");
        
        driver.findElement(By.id("lastNameInput")).sendKeys("User");
        driver.findElement(By.id("addressLine1Input")).sendKeys("123 Main St");
        driver.findElement(By.id("provinceInput")).sendKeys("CA");
        driver.findElement(By.id("postCodeInput")).sendKeys("12345");

       
        WebElement continueBtn = driver.findElement(By.id("checkout-shipping-continue"));
        js.executeScript("arguments[0].click();", continueBtn);
        
        System.out.println("Log: Shipping form submitted successfully via JS Click.");
    }
}