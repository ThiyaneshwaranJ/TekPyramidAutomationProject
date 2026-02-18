package Utility_Files;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class FileUtility {
	public String GetDataFromPropertyFile(String key) throws Exception {
		FileInputStream fis = new FileInputStream("C:\\Users\\Thiyaneshwaran\\Desktop\\MavenFiles\\MyProjectCommondata.properties");
		Properties p =new Properties();
		p.load(fis);
		String property = p.getProperty(key);
		return property;
		
	}

}
