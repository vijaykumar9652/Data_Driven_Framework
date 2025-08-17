package read_data;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Properties;
import java.util.Set;

public class read_key_value {

	public static void main(String[] args) throws IOException{
		FileInputStream fis=new FileInputStream("./properties/data_properties");
		Properties pr=new Properties();
		pr.load(fis);
		Set<Entry<Object, Object>> values = pr.entrySet();
		Iterator<Entry<Object, Object>> i = values.iterator();
		while(i.hasNext()){
			System.out.println(i.next());
		}
	}
}
