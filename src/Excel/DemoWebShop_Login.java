package Excel;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoWebShop_Login {

	public static void main(String[] args)throws EncryptedDocumentException, IOException {
			FileInputStream fis=new FileInputStream("./Excel_files/Login_data.xlsx");
			
			Workbook book=WorkbookFactory.create(fis);
			
			String url=book.getSheet("Sheet1").getRow(1).getCell(0).toString();
			System.out.println(url);
			
			String EmailId=book.getSheet("Sheet1").getRow(1).getCell(1).toString();
			System.out.println(EmailId);
			
			String PassWord=book.getSheet("Sheet1").getRow(1).getCell(2).toString();
			System.out.println(PassWord);
			
			book.close();
			
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			driver.get(url);
			driver.findElement(By.id("Email")).sendKeys(EmailId);
			driver.findElement(By.id("Password")).sendKeys(PassWord);
			driver.findElement(By.xpath("(//input[@type='submit'])[2]")).click();
			if(driver.getTitle().contains("Demo Web Shop")) {
				System.out.println("test case is passed");
				driver.close();
			}
			else {
				System.out.println("test case is failed");
				driver.close();
			}
			
	}

}
