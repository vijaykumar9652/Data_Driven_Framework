package read_data;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Properties;
import java.util.Set;
public class Read_data {
	public static void main(String[] args) throws IOException{
		FileInputStream fis=new FileInputStream("./Properties/data_properties");
		
		Properties pr=new Properties();
		
		pr.load(fis);
//		to load only values
//		Collection<Object> Values = pr.values();
//		Iterator i=Values.iterator();
//		while(i.hasNext()) {
//			System.out.println(i.next());
//		}
//		to load key and values
		Set<Entry<Object, Object>> values = pr.entrySet();
		Iterator i=values.iterator();
		while(i.hasNext()) {
			System.out.println(i.next());
		}
	}
}