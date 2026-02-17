package day21_DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Properties;
import java.util.Set;

public class ReadingPropertiesFile {

	public static void main(String[] args) throws IOException {

		// location of the properties file
		FileInputStream file = new FileInputStream(System.getProperty("user.dir") + "\\src\\Test data\\config.properties");

		// create an object of Properties class
		Properties propertyobj = new Properties();
		//loading the properties file
		propertyobj.load(file);
		
		//Reading data from properties file
		String url=propertyobj.getProperty("appurl");   //pass key as parameter
		String email=propertyobj.getProperty("email");
		String pas=propertyobj.getProperty("password");
		String orID=propertyobj.getProperty("orderid");
		String cusid=propertyobj.getProperty("customerid");
		
		System.out.println(url+" "+email+" "+pas+" "+orID+" "+cusid);
		
		//Reading all the keys from properties file
		Set<String> keys=propertyobj.stringPropertyNames();
		System.out.println(keys);  //[password, orderid, customerid, appurl, email]
		
		//mtd-2 Reading all the keys from properties file
		Set<Object>keys_1=propertyobj.keySet();
		System.out.println(keys_1);  //[password, orderid, customerid, appurl, email]
		
		//Reading values from properties file
		Collection<Object> values=propertyobj.values();
		System.out.println(values);  //[abcxyz, 123, 1234, https://demo.opencart.com/, abc@gmail.com]
		
		file.close();  //As you opened properties file, you need to close it.
		
		
		

	}

}
