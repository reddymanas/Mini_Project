package test;
import core.BaseTest;
import Pages.*;
import Utils.ExcelUtils;
import org.testng.annotations.Test;

public class E2ECheckoutTest extends BaseTest {

	@Test
	public void fullE2EWorkflow() throws Exception {
	    
	    String user    = ExcelUtils.getTestData(1, 0); 
	    String pass    = ExcelUtils.getTestData(1, 1); 
	    String brand   = ExcelUtils.getTestData(1, 2); 
	    String product = ExcelUtils.getTestData(1, 3); 
	    int totalQty   = (int) Double.parseDouble(ExcelUtils.getTestData(1, 4)); 

	    LoginPage lp = new LoginPage(driver);
	    ProductsPage pp = new ProductsPage(driver);
	    CartPage cp = new CartPage(driver);
	    CheckoutPage checkout = new CheckoutPage(driver);

	    driver.get("https://www.bstackdemo.com/");
	    lp.login(user, pass);

	  
	    pp.applyBrandFilter(brand); 
	    Thread.sleep(2000);

	   
	    pp.addSpecificProduct(product); 

	   
	    cp.updateQuantityAndVerifyPrice(totalQty);
	    cp.proceedToCheckout();
	    checkout.fillShipping();

	    
	    Thread.sleep(5000);
	    if (driver.getCurrentUrl().contains("confirmation")) {
	        System.out.println("SUCCESS: " + product + " order placed!");
	    }
	}
}