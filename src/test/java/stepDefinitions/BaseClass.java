package stepDefinitions;

import java.io.File;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.google.common.io.Files;

import pageObjects.AddCustomerPage;
import pageObjects.LoginPage;

public class BaseClass {

	public WebDriver driver;
	public LoginPage lp;
	public AddCustomerPage ac;
	
	public void screenShot() throws Exception {
		File f=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		Files.copy(f, new File("C:\\Users\\Hp\\Desktop\\SS\\"+ driver.getTitle()+ ".png"));
	}
	
	
	public String randomString() {
		String generateString=RandomStringUtils.randomAlphabetic(6);
		return generateString;	
	}
	
	public String randomNumber() {
		String generateString=RandomStringUtils.randomNumeric(10);
		return generateString;	
	}
	
	public String randomAlphaNumeric() {
		String generateAlph=RandomStringUtils.randomAlphabetic(5);
		String generateNum=RandomStringUtils.randomNumeric(5);
		return (generateAlph +generateNum);
	}
}
