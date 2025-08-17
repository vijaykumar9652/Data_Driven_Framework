package Excel;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class pavan{
public static void main(String[] args) throws IOException  {
	
	//step1
	FileInputStream fis1 = new FileInputStream("./properties/pavanfile");
    
	//step2
	Properties pr=new Properties();
	
	//step3
	pr.load(fis1);
	
	String url=pr.getProperty("URL");
	System.out.println(url);
	
	String un=pr.getProperty("UN");
	System.out.println(un);
	
	String pwd=pr.getProperty("PWD");
	System.out.println(pwd);
	
	//step4
	FileInputStream fis2=new FileInputStream("./Excel_files/Login_data.xlsx");
	
	//step5
	Workbook book=WorkbookFactory.create(fis2);
	
//    book.createSheet("Sheet3");
    
    //step6
    FileOutputStream fos=new FileOutputStream("./Excel_files/Login_data.xlsx");
    
	
	//step7
	book.getSheet("Sheet3").createRow(1).createCell(0).setCellValue(url);
	
	book.getSheet("Sheet3").getRow(1).createCell(1).setCellValue(un);
	
	book.getSheet("Sheet3").getRow(1).createCell(2).setCellValue(pwd);
	
	//step8
	book.write(fos);
	
	}
}