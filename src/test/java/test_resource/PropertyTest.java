package test_resource;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class PropertyTest {

	@Test
	public static String getORvalue(String key) throws IOException {

		File f1 = new File("C:\\Users\\tomag\\Documents\\Eclipse_Workspace\\Tomato\\or.properties");
		try {
		    System.out.println(f1.getCanonicalPath());
		} catch (IOException e) {
		    e.printStackTrace();
		}
		FileInputStream fis = new FileInputStream(f1);
		Properties prop = new Properties();
		prop.load(fis);
		String data = prop.getProperty(key);
		return data;
	}

}
