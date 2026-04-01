package Pages;

import org.openqa.selenium.*;

public class CartPage {
    WebDriver driver;
    JavascriptExecutor js;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.js = (JavascriptExecutor) driver;
    }

    	public void updateQuantityAndVerifyPrice(int targetQty) throws InterruptedException {
        Thread.sleep(5000); 
        double unitPrice = getPriceFromUI(".shelf-item__price p");
        double expectedTotal = unitPrice * targetQty;
        
        System.out.println("Log: Unit Price: $" + unitPrice + " | Target Qty: " + targetQty);

        for (int i = 1; i < targetQty; i++) {
            clickPlusButton();
            Thread.sleep(3000); 
        }

        double actualTotal = getPriceFromUI(".sub-price__val");
        validatePrice(expectedTotal, actualTotal);
    }

    private double getPriceFromUI(String cssSelector) {
        Object result = js.executeScript(
            "var el = document.querySelector('" + cssSelector + "');" +
            "return el ? el.innerText : '$0';"
        );
        return Double.parseDouble(result.toString().replace("$", "").trim());
    }

    private void clickPlusButton() {
        js.executeScript(
            "var btns = document.querySelectorAll('button');" +
            "for (var b of btns) { if (b.innerText === '+') { b.click(); break; } }"
        );
    }

    private void validatePrice(double expected, double actual) {
        if (Math.abs(actual - expected) < 0.01) {
            System.out.println("Log: SUCCESS! Total matches: $" + actual);
        } else {
            System.out.println("Log: ERROR! Price mismatch. Expected: " + expected + " Actual: " + actual);
        }
    }

    public void proceedToCheckout() throws InterruptedException {
        WebElement checkoutBtn = driver.findElement(By.className("buy-btn"));
        js.executeScript("arguments[0].click();", checkoutBtn);
        Thread.sleep(2000);
    }
}