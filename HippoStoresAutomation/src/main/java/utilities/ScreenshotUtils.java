package utilities;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;




public class ScreenshotUtils {
	
	
	public static String captureScreenshot(WebDriver driver,String testName) {
		
		
		String screenshotPath= "screenshots/"+ testName + ".png";
		
		TakesScreenshot ts =(TakesScreenshot)driver;
		
		File source= ts.getScreenshotAs(OutputType.FILE);
		
		try {

            Path destination = Paths.get(screenshotPath);

            Files.createDirectories(destination.getParent());

            Files.copy(
                    source.toPath(),
                    destination,
                    java.nio.file.StandardCopyOption.REPLACE_EXISTING
            );
		  } catch (IOException e) {

	            e.printStackTrace();
	        }
		
		return screenshotPath;
	}

}
