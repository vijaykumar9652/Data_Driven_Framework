package read_data;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class read_values {

	public static void main(String[] args) throws IOException{
	FileInputStream fis=new FileInputStream("./properties/data_properties");
	Properties pr=new Properties();
	pr.load(fis);
	String URL=pr.getProperty("url");
	System.out.println(URL);
	String UN=pr.getProperty("UserName");
	System.out.println(UN);
	String PWD=pr.getProperty("PassWord");
	System.out.println(PWD);
	
	}

}
