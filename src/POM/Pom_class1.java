package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Pom_class1 {
	
	@FindBy(id="Email")
	private WebElement email;
	
	@FindBy(id="Password")
	private WebElement password;
	
	@FindBy(xpath="(//input[@type='submit'])[2]")
	private WebElement login;
	
	public Pom_class1(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void getEmail(String data) {
		email.sendKeys(data);
	}
	public void getPassword(String data) {
		password.sendKeys(data);
	}
	
	public void getLogin() {
		login.click();
}
}