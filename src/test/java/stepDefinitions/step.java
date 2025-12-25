package stepDefinitions;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.AddCustomerPage;
import pageObjects.LoginPage;

public class step extends BaseClass {

	

	@Given("Launch the browser")
	public void launch_the_browser() {
		System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir") + "\\Drivers\\chromedriver.exe");

	    driver=new ChromeDriver();
	    driver.manage().window().maximize();
	    lp=new LoginPage(driver);
	    ac=new AddCustomerPage(driver);

	}

	@When("User open the url {string}")
	public void user_open_the_url(String url) {
	    driver.get(url);
	}

	@Then("User enter Email as {string} and Password as {string}")
	public void user_enter_email_as_and_password_as(String email, String password) throws Exception {
		Thread.sleep(3000);
		screenShot();
	    lp.enterUserName(email);
	    Thread.sleep(3000);
	    lp.enterPass(password);
	}

	@Then("Click on login button")
	public void click_on_login_button() {
	    lp.clickBtnLogin();
	}

	@Then("page title should be {string}")
	public void page_title_should_be(String expectedTitle) throws Exception {
	    try {
	        // 🔹 Check if any alert is open
	    	screenShot();
	        org.openqa.selenium.Alert alert = driver.switchTo().alert();
	        System.out.println("⚠️ Unexpected alert detected: " + alert.getText());
	        alert.accept(); // Close the alert
	    } catch (org.openqa.selenium.NoAlertPresentException e) {
	        // No alert found — continue normally
	    }

	    // 🔹 Now safely check title or login message
	    try {
	        if (driver.getPageSource().contains("Login was Unsuccessful.")) {
	            Assert.fail("Login failed — 'Login was Unsuccessful' found on page.");
	        } else {
	        	
	            String actualTitle = driver.getTitle();
	            System.out.println("🔹 Expected: " + expectedTitle);
	            System.out.println("🔹 Actual: " + actualTitle);
	            Assert.assertEquals(expectedTitle, actualTitle);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	        Assert.fail("Exception while verifying title: " + e.getMessage());
	    }
	}
	
	@Then("click on logout button")
	public void click_on_logout_button() throws Exception {
		screenShot();
	    lp.clickBtnLogout();
	}

	@Then("close the browser")
	public void close_the_browser() {
	    driver.close();
	}
	
	// Customer features step definition 
	
	@Then("User can view Dashboard")
	public void user_can_view_dashboard() throws Exception {
		
		ac=new AddCustomerPage(driver);
		Thread.sleep(2000);
		Assert.assertEquals("Dashboard / nopCommerce administration", ac.getPageTitle());
	}

	@Then("User click on Customers menu")
	public void user_click_on_customers_menu() throws InterruptedException {
		Thread.sleep(2000);
	    ac.clickOnCustomersMenu();
	}

	@Then("User click on Customer")
	public void user_click_on_customer() throws InterruptedException {
		Thread.sleep(2000);
	    ac.clickOnCustomerlist();
	}

	@Then("User click on Add customer button")
	public void user_click_on_add_customer_button() throws Exception {
		
		Thread.sleep(2000);
	    ac.clickOnAddCustomer();
	}

	@Then("User can view Add a new customer page")
	public void user_can_view_add_a_new_customer_page() throws InterruptedException {
		Thread.sleep(2000);
	    Assert.assertEquals("Add a new customer / nopCommerce administration", ac.getPageTitle());
	}

	@When("Add user info")
	public void add_user_info() throws InterruptedException {
	    String email= randomString()+"@gmail.com";
	    ac.enterEmail(email);
	    
	    Thread.sleep(2000);
	    String password= randomAlphaNumeric();
	    ac.enterPassword(password);
	    
	    Thread.sleep(2000);
	    String firstName= "Sh"+ randomString();
	    ac.enterFirstName(firstName);
	    
	    Thread.sleep(2000);
	    String lastName=  randomString()+"agr";
	    ac.enterLastName(lastName);
	    
	    Thread.sleep(2000);
	    ac.genderSelection();
	    
	    Thread.sleep(2000);
	    ac.enterCompanyName("Huron");
	    
	    Thread.sleep(2000);
	    ac.selectCheckBoxIsTaxExempt();
	    
	    
	    Thread.sleep(2000);
	    ac.clickOnCustomerRoles();
	    
	    Thread.sleep(2000);
	    ac.selectCustomerRoles();
	    
	    Thread.sleep(2000);
	    ac.selectStatusOption();
	    
	    Thread.sleep(2000);
	    ac.writeComment("Checking");
	    
	}

	@Then("save user info")
	public void save_user_info() throws InterruptedException {
		Thread.sleep(2000);
	    ac.clickOnBtnSave();
	    Thread.sleep(2000);
	}

	@Then("user can see confirmation message {string}")
	public void user_can_see_confirmation_message(String msg) {
	    Assert.assertTrue(driver.findElement(By.tagName("Body")).getText().contains("The new customer has been added successfully"));
	}


}
