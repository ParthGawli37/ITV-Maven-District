package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
	private static Properties prop;
	
	static {
		try {
			prop = new Properties();
			FileInputStream fis = new FileInputStream("config.properties");
			prop.load(fis);
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
	
	public static String get(String key) {
		//a value given on the command line (-Dkey=value) wins over the file
		return System.getProperty(key, prop.getProperty(key));
	}
	
}