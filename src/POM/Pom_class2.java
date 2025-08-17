package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Pom_class2 {
	@FindBy(id="gender-male")
	private WebElement gender;
	
	@FindBy(id="FirstName")
	private WebElement F_name;
	
	@FindBy(id="LastName")
	private WebElement L_name;
	
	@FindBy(id="Email")
	private WebElement email;
	
	@FindBy(id="Password")
	private WebElement password ;
	
	@FindBy(id="ConfirmPassword")
	private WebElement C_Password ;
	
	@FindBy(id="register-button")
	private WebElement R_button ;
	
	public Pom_class2(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void getGender() {
		gender.click();
	}
	public void getF_Name(String data) {
		F_name.sendKeys(data);
	}
	public void getL_Name(String data) {
		L_name.sendKeys(data);
	}
	public void getEmail(String data) {
		email.sendKeys(data);
	}
	public void getpassword(String data) {
		password.sendKeys(data);
	}
	public void getC_password(String data) {
		C_Password.sendKeys(data);
	}
	public void getRegister() {
		R_button.click();
	}
}
