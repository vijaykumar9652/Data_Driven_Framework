package Excel;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class practice2 {

	public static void main(String[] args)throws IOException {
		
		FileInputStream fis=new FileInputStream("./Excel_files/Login_data.xlsx");
		
		Workbook book = WorkbookFactory.create(fis);
		
		String url = book.getSheet("Sheet1").getRow(0).getCell(0).toString();
		System.out.println(url);
		
		String un = book.getSheet("Sheet1").getRow(0).getCell(1).toString();
		System.out.println(un);
		
		String pwd = book.getSheet("Sheet1").getRow(0).getCell(2).toString();
		System.out.println(pwd);
		
		book.close();
		
	}

}
