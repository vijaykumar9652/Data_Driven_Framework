package Excel;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Create_sheet {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("./Excel_files/Login_data.xlsx");
		
		Workbook book=WorkbookFactory.create(fis);
		
		book.createSheet("sample");
		
		FileOutputStream fos=new FileOutputStream("./Excel_files/Login_data.xlsx");
		
		book.write(fos);
				
		System.out.println("sheet is created");
		
	}

}
