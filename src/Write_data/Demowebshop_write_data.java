package Write_data;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demowebshop_write_data {

	public static void main(String[] args) throws IOException{
		FileInputStream fis=new FileInputStream("./properties/demowebshop_register_writedata");
		Properties pr=new Properties();
		pr.load(fis);

		pr.put("URL", "https://demowebshop.tricentis.com/register");
		pr.put("FirstName", "vijay");
		pr.put("LastName", "kumar");
		pr.put("Email", "banothvijaykumar2019@gmail.com");
		pr.put("password", "Vijay@123");
		pr.put("Confirmpassword", "Vijay@123");
		System.out.println(pr.getProperty("URL"));
		System.out.println(pr.getProperty("FirstName"));
		System.out.println(pr.getProperty("LastName"));
		System.out.println(pr.getProperty("Email"));
		System.out.println(pr.getProperty("password"));
		System.out.println(pr.getProperty("Confirmpassword"));
		
		FileOutputStream fos=new FileOutputStream("./properties/demowebshop_register_writedata");
		pr.store(fos, "data is written");
		System.out.println("data is written");
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		String url=pr.getProperty("URL");
		driver.get(url);
		
		WebElement gender=driver.findElement(By.id("gender-male"));
		gender.click();
		
		driver.findElement(By.id("gender-male")).click();
		
		WebElement firstname=driver.findElement(By.id("FirstName"));
		firstname.sendKeys(pr.getProperty("FirstName"));
		
		WebElement lastname=driver.findElement(By.id("LastName"));
		lastname.sendKeys(pr.getProperty("LastName"));
		
		
		WebElement email=driver.findElement(By.id("Email"));
		email.sendKeys(pr.getProperty("Email"));
		
		
		WebElement password=driver.findElement(By.id("Password"));
		password.sendKeys(pr.getProperty("password"));
		
		
		WebElement c_password=driver.findElement(By.id("ConfirmPassword"));
		c_password.sendKeys(pr.getProperty("Confirmpassword"));
		
		WebElement register=driver.findElement(By.id("register-button"));
		register.click();
				
	}

}
