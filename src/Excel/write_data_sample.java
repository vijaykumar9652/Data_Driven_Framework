package Excel;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class write_data_sample {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		FileInputStream fis=new FileInputStream("./Excel_files/Login_data.xlsx");
		
		Workbook book=WorkbookFactory.create(fis);
		
		book.getSheet("Sample").createRow(0).createCell(0).setCellValue("java");
		book.getSheet("Sample").getRow(0).createCell(1).setCellValue("selenium");
		book.getSheet("Sample").getRow(0).createCell(2).setCellValue("manual");
		book.getSheet("Sample").getRow(0).createCell(3).setCellValue("sql");
		book.getSheet("Sample").getRow(0).createCell(4).setCellValue("api");
		
		FileOutputStream fos=new FileOutputStream("./Excel_files/Login_data.xlsx");
		
		book.write(fos);
		
		String subject1 = book.getSheet("Sample").getRow(0).getCell(0).toString();
		System.out.println(subject1);
		String subject2 = book.getSheet("Sample").getRow(0).getCell(1).toString();
		System.out.println(subject2);
		String subject3 = book.getSheet("Sample").getRow(0).getCell(2).toString();
		System.out.println(subject3);
		String subject4 = book.getSheet("Sample").getRow(0).getCell(3).toString();
		System.out.println(subject4);
		String subject5 = book.getSheet("Sample").getRow(0).getCell(4).toString();
		System.out.println(subject5);	
	}
}
