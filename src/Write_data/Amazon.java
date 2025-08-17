package Write_data;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class Amazon {

	public static void main(String[] args) throws IOException{
		FileInputStream fis=new FileInputStream("./properties/write_data");
		Properties pr=new Properties();
		pr.load(fis);
		
		pr.put("URL","https://www.amazon.in/");
		pr.put("UserName", "Vijay");
		pr.put("PassWord", "Vijay@123");
		System.out.println(pr.getProperty("URL"));
		System.out.println(pr.getProperty("UserName"));
		System.out.println(pr.getProperty("PassWord"));
		
		FileOutputStream fos=new FileOutputStream("./properties/write_data");
		pr.store(fos, "Data is written");
		System.out.println("data is written");

	}

}
