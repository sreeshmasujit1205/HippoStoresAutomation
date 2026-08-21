package utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	
	static Properties properties;
	
	public static void loadConfig(){
		
		try {
			
			properties = new Properties();

            // Open config.properties file
            FileInputStream fis =
                    new FileInputStream("src/test/resources/config.properties");

            // Load all properties
            properties.load(fis);

            // Close file
            fis.close();
			
		}
		
		catch(IOException e){
			
			e.printStackTrace();
		}
		
		
	}
	
	
	public static String getProperty(String key) {

        // Return value for the given key
        return properties.getProperty(key);
    }
	

}
