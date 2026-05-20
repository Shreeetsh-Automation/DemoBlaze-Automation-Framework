package utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
	Properties p;
	
	public  ConfigReader()
	{
		p=new Properties();
		
		try
		{
			FileInputStream fis=new FileInputStream("src/test/resources/config/config.properties");
			p.load(fis);
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public String getPropertyValue(String key)
	{
		return p.getProperty(key);
	}

}
