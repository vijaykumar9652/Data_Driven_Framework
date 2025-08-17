package POM;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoWebShop_SignUp {

	public static void main(String[] args) throws IOException {
		FileInputStream fis=new FileInputStream("./properties/DemoWebShop_SignUp_data");
		Properties pr=new Properties();
		pr.load(fis);
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		String URL=pr.getProperty("url");
		driver.get(URL);
		Pom_class2 op=new Pom_class2(driver);
		op.getGender();
		
		String FNAME=pr.getProperty("FirstName");
		op.getF_Name(FNAME);
		
		String LNAME=pr.getProperty("LastName");
		op.getL_Name(LNAME);
		
		String EMAIL=pr.getProperty("Email");
		op.getEmail(EMAIL);
		
		String PASSWORD=pr.getProperty("Password");
		op.getpassword(PASSWORD);
		
		String CPASSWORD=pr.getProperty("ConfirmPassword");
		op.getC_password(CPASSWORD);
		
		op.getRegister();
		
		if(driver.getTitle().contains("Demo Web Shop. Register")) {
			System.out.println("test case is passed");
		}
		else {
			System.out.println("test case is failed");
		}
	}

}
