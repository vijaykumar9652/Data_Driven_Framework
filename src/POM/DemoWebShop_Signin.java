package POM;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoWebShop_Signin {

	public static void main(String[] args)throws InterruptedException, IOException {
		FileInputStream fis=new FileInputStream("./properties/DemoWebshop_data");
		Properties pr=new Properties();
		pr.load(fis);
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		String URL=pr.getProperty("url");
		driver.get(URL);
		Pom_class1 op=new Pom_class1(driver);
		
		String EMAIL=pr.getProperty("Email");
		op.getEmail(EMAIL);
		
		String PASSWORD=pr.getProperty("PassWord");
		op.getPassword(PASSWORD);
		
		op.getLogin();
		
		if(driver.getTitle().contains("Demo Web Shop")) {
			System.out.println("test case is passed");
		}
		else {
			System.out.println("test case is failed");
		}

	}

}
