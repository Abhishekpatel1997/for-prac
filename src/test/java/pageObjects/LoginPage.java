package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	public WebDriver ldriver;
	
	 public LoginPage(WebDriver rdriver){
		ldriver=rdriver;
		PageFactory.initElements(rdriver, this);
	}
	
	@FindBy(xpath="//input[@value='admin@yourstore.com']") WebElement txtEmail;
	@FindBy(xpath="//input[@class='password']") WebElement txtPass;
	@FindBy(xpath="//button[@type='submit']") WebElement btnLogin;
	@FindBy(xpath="//a[text()='Logout']") WebElement btnLogout;
	
	
	public void enterUserName(String useremail) {
		txtEmail.clear();
		txtEmail.sendKeys(useremail);
	}
	
	public void enterPass(String pass) {
		txtPass.clear();
		txtPass.sendKeys(pass);
	}
	
	public void clickBtnLogin() {
		btnLogin.click();
	}
	
	public void clickBtnLogout() {
		btnLogout.click();
	}

}
