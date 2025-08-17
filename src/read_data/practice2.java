package read_data;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class practice2 {

	public static void main(String[] args)throws IOException {
		FileInputStream fis=new FileInputStream("./properties/sign_up");
		Properties pr=new Properties();
		pr.load(fis);
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		String URL=pr.getProperty("url");
		String fname=pr.getProperty("FirstName");
		String sname=pr.getProperty("SurName");
		String mno=pr.getProperty("MobileNo");
		String pwd=pr.getProperty("NewPassword");
//		getProperty(Date);
//		String month=pr.getProperty("Month");
//		String year=pr.getProperty("Year");
		driver.get(URL);
		driver.findElement(By.name("firstname")).sendKeys(fname);
		driver.findElement(By.name("lastname")).sendKeys(sname);
		driver.findElement(By.name("reg_email__")).sendKeys(mno);
		driver.findElement(By.name("reg_passwd__")).sendKeys(pwd);
		WebElement Day = driver.findElement(By.id("day"));
		Select s1=new Select(Day);
		s1.selectByIndex(21);
		WebElement Month = driver.findElement(By.id("month"));
		Select s2=new Select(Month);
		s2.selectByVisibleText("Feb");
		WebElement Year = driver.findElement(By.id("year"));
		Select s3=new Select(Year);
		s3.selectByValue("2022");
		//driver.findElement(By.xpath("(//input[@type='radio'][2]")).click();
		driver.findElement(By.xpath("(//button[contains(text(),'Sign')])[1]")).click();

	}

}
