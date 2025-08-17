package read_data;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Properties;
import java.util.Set;
public class Write_data {
	public static void main(String[] args)throws IOException {
		FileInputStream fis=new FileInputStream("./Properties/data_properties");
		Properties pr=new Properties();
		pr.load(fis);
		
		pr.put("name", "vijaykumar");
		pr.put("first", "vijay");
		pr.put("last", "kumar");
		
		FileOutputStream fos=new FileOutputStream("./Properties/data_properties");
		
		pr.store(fos, "hi");//command will be first stored in properties file
		
		Set<Entry<Object, Object>> all = pr.entrySet();//entrySet will print key and values
		Iterator i=all.iterator();
		while(i.hasNext()) {
			System.out.println(i.next());
		}
	}
}
