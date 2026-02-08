package utility;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class ConfigFileReader {
	
	Properties pro;
	public ConfigFileReader() {
		try {
			File src = new File("./Configuration/config.properties");
			FileInputStream fis = new FileInputStream(src);
			pro = new Properties();
			pro.load(fis);
		} catch (Exception e) {
			System.out.println("Exception is...." + e.getMessage());
		}
	}
	
	public String getBrowser() {
		String path = pro.getProperty("Browser");
		return path;
	}
	public String getAppURL() {
		String Url = pro.getProperty("AppUrl");
		return Url;
	}
//	public String UName() {
//		String uname = pro.getProperty("Uname");
//		return uname;
//	}
//	public String PWord() {
//		String Pswd = pro.getProperty("Psd");
//		return Pswd;
//	}
//	public String SigInButton() {
//		String button = pro.getProperty("SignIn");
//		return button;
//	}
	
	
}