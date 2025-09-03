package propertiesFile41;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Properties;
import java.util.Set;

public class ReadingPropertiesFile {

	public static void main(String[] args) throws IOException {

	Properties prop= new Properties();

	//location of properties file
	FileInputStream fis= new FileInputStream(System.getProperty("user.dir")+"/ExcelData/config.properties");
	
	//loading properties file
	prop.load(fis);	
	
	//reading data from properties file
	String url=prop.getProperty("url");
	String email=prop.getProperty("email");
	String password=prop.getProperty("pwd");
		
	System.out.println(url+" "+email+" "+password);	
	
	//Reading all the keys from properties file
//	Set<String> keys=prop.stringPropertyNames();
//	System.out.println(keys); 
	
	Set<Object>key=prop.keySet();
	System.out.println(key);
	
	//Reading values from propeties file
	Collection<Object> values=prop.values();
	System.out.println(values);
	
	fis.close();
	
	
	
	}

}
