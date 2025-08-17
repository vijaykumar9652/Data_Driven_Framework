package Excel;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Write_data_Excel {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		//step-1
		FileInputStream fis=new FileInputStream("./Excel_files/Login_data.xlsx");
		//step-2
		Workbook book=WorkbookFactory.create(fis);
		//step-3
		book.getSheet("Sheet1").createRow(2).createCell(0).setCellValue("vijay");
		book.getSheet("Sheet1").getRow(2).createCell(1).setCellValue("kumar");
		book.getSheet("Sheet1").getRow(2).createCell(2).setCellValue("banoth");
		//step-4
		FileOutputStream fos=new FileOutputStream("./Excel_files/Login_data.xlsx");
		//step-5
		book.write(fos);
		
		String firstname=book.getSheet("Sheet1").getRow(2).getCell(0).toString();
		System.out.println(firstname);
		String middlename=book.getSheet("Sheet1").getRow(2).getCell(1).toString();
		System.out.println(middlename);
		String lastname=book.getSheet("Sheet1").getRow(2).getCell(2).toString();
		System.out.println(lastname);
		book.close();
	}	
}
