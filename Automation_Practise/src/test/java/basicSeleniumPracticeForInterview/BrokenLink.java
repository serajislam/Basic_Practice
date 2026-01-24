package basicSeleniumPracticeForInterview;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class BrokenLink {

	public static void main(String[] args){
		
		System.setProperty("webdriver.edge.driver", ".\\Drivers\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();

		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().window().maximize();
		
		driver.get("https://testautomationpractice.blogspot.com/#");
		
		int brokenCount=0;
		int validCount=0;
		
		List<WebElement> links =driver.findElements(By.tagName("a"));
		System.out.println("Total link: " + links.size());
		
		for(WebElement totalLink:links) {
			String linksWithHttp =totalLink.getAttribute("href");
			if(linksWithHttp ==null ||linksWithHttp.isEmpty()) {
				continue;
			}
			
			//System.out.println(linksWithHttp);
			try {
				URL url = new URI(linksWithHttp).toURL();
				HttpURLConnection conection = (HttpURLConnection) url.openConnection();
				
				int resCode =conection.getResponseCode();
				if(resCode>=400) {
					//System.out.println("Broken url: " + resCode);
					brokenCount++;
				}
				else {
					//System.out.println("Valid url: " + resCode);
					validCount++;
				}
				conection.disconnect();
				
			} catch (MalformedURLException e) {
				
				e.printStackTrace();
				System.out.println("Exception for MalformedURLException: " + linksWithHttp + ">" + e.getMessage());
				
			} 
			catch (URISyntaxException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				System.out.println("Exception for URISyntaxException: " + linksWithHttp + ">" +  e.getMessage());
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				System.out.println("Exception for IOException: " + linksWithHttp + ">" +  e.getMessage());
			}
							
		}
		System.out.println("Total broken link: " +brokenCount);
		System.out.println("Total valid link: " +validCount);
		
	}
	
}

