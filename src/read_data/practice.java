package read_data;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class practice {

	public static void main(String[] args)throws IOException {
		FileInputStream fis=new FileInputStream("./properties/data_properties");
		Properties pr=new Properties();
		pr.load(fis);
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		String URL=pr.getProperty("url");
		driver.get(URL);
		
		WebElement email = driver.findElement(By.id("email"));
		String UN=pr.getProperty("UserName");
		email.sendKeys(UN);
		
		WebElement password = driver.findElement(By.id("pass"));
		String PWD=pr.getProperty("PassWord");
		password.sendKeys(PWD);
		
		driver.findElement(By.xpath("//button[contains(text(),'Log')]")).click();
		
	}

}
