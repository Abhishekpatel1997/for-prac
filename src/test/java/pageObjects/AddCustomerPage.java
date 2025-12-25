package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddCustomerPage {

	public WebDriver ldriver;
	
	 public AddCustomerPage(WebDriver rdriver){
		ldriver=rdriver;
		PageFactory.initElements(rdriver, this);
	 }
	 
	 @FindBy(xpath="(//li[@class='nav-item has-treeview'])[4]") WebElement lnkCustomersMenu;
	 @FindBy(xpath="//a[@href='/Admin/Customer/List']//p[contains(text(),'Customers')]") WebElement lnkCustomeritem;
	 @FindBy(xpath="//a[@href='/Admin/Customer/Create']") WebElement btnAddCustomer;
	 @FindBy(xpath="//input[@id='Email']") WebElement txtEmail;
	 @FindBy(xpath="//input[@id='Password']") WebElement  txtPassword ;
	 @FindBy(xpath="//input[@id='FirstName']") WebElement txtFirstName  ;
	 @FindBy(xpath="//input[@id='LastName']") WebElement txtLastName;
	 @FindBy(xpath="//input[@id='Gender_Male']") WebElement genderSelection  ;
	 @FindBy(xpath="//input[@id='Company']") WebElement  txtCompanyName ;
	 @FindBy(xpath="//input[@id='IsTaxExempt']") WebElement CheckBoxIsTaxExempt  ;
	 @FindBy(xpath="//span[@class='select2 select2-container select2-container--default select2-container--below']//ul[@class='select2-selection__rendered']") WebElement selectNewsLetter;
	 @FindBy(xpath="//div[@class='input-group-append']//input[@role='searchbox']") WebElement lnkNewsPaper   ;
	 @FindBy(xpath="//span[@class='select2 select2-container select2-container--default select2-container--above']//ul[@class='select2-selection__rendered']") WebElement clickOnCustomerRole;
	 @FindBy(xpath="//li[@id='select2-SelectedCustomerRoleIds-result-uk1d-3']") WebElement selectCustomerRole  ;
	 @FindBy(xpath="//input[@id='Active']") WebElement  checkActiveStatus ;
	 @FindBy(xpath="//textarea[@id='AdminComment']") WebElement txtAddComment;
	 @FindBy(xpath="//button[normalize-space()='Save and Continue Edit']") WebElement btnSave;
	 
	 
	 public String getPageTitle() {
		 return ldriver.getTitle();
	 }
	 
	 public void clickOnCustomersMenu() {
		 lnkCustomersMenu.click();
	 }
	 
	 public void clickOnCustomerlist() {
		 lnkCustomeritem.click();
	 }
	 
	 public void clickOnAddCustomer() {
		 btnAddCustomer.click();
	 }
	 
	 public void enterEmail(String email) {
	        txtEmail.clear();
	        txtEmail.sendKeys(email);
	    }

	    public void enterPassword(String password) {
	        txtPassword.clear();
	        txtPassword.sendKeys(password);
	    }

	    public void enterFirstName(String firstName) {
	        txtFirstName.clear();
	        txtFirstName.sendKeys(firstName);
	    }

	    public void enterLastName(String lastName) {
	        txtLastName.clear();
	        txtLastName.sendKeys(lastName);
	    }
	    
	    public void genderSelection() {
	    	genderSelection.click();
	    }
	    
	    public void enterCompanyName(String company) {
	        txtCompanyName.clear();
	        txtCompanyName.sendKeys(company);
	    }
	    
	    public void selectCheckBoxIsTaxExempt() {
	    	CheckBoxIsTaxExempt.click();
	    }
	    
	    public void clickOnNewLetter() {
	    	lnkNewsPaper.click();
	    }
	    public void selectNewsLetterOption() {
	    	selectNewsLetter.click();
	    }
	    
	    public void clickOnCustomerRoles() {
	    	clickOnCustomerRole.click();
	    }
	    
	    public void selectCustomerRoles() {
	    	selectCustomerRole.click();
	    }
	   
	    
	    public void selectStatusOption() {
	    	checkActiveStatus.click();
	    }
	    
	    public void writeComment(String comment) {
	    	txtAddComment.clear();
	    	txtAddComment.click();
	    }
	    
	    public void clickOnBtnSave() {
	    	btnSave.click();
	    }
}
