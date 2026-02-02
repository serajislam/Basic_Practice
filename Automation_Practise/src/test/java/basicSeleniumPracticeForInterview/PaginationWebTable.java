package basicSeleniumPracticeForInterview;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class PaginationWebTable {

	public static void main(String[] args) {
		
		//System.setProperty("webdriver.edge.driver", ".\\Drivers\\msedgedriver.exe");
		WebDriverManager.edgedriver().setup();
		WebDriver driver = new EdgeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().window().maximize();
		
		driver.get("https://testautomationpractice.blogspot.com/#");
/*		
		
		List<WebElement> pages =driver.findElements(By.xpath("//ul[@id='pagination']/li/a"));
		 for(int i=0;i<pages.size();i++) {
			 pages.get(i).click();
			 
			 List<WebElement> rows = driver.findElements(By.xpath("//table[@id='productTable']/tbody/tr"));
			 System.out.println("------Data from page no " +(i+1)+ "---------");
			 for(WebElement row:rows) {
				 List<WebElement> data= row.findElements(By.tagName("td"));
				 for(WebElement allData:data) {
					 System.out.print(allData.getText() + "\t");
				 }
				 System.out.println();
			 }
			 System.out.println();
		 }
		 
*/
		//printing data based on condition. one found stop clicking
		String targetText = "$2.99";
		boolean found =false;
		
		try {
			List<WebElement> pages = driver.findElements(By.xpath("//ul[@id='pagination']/li/a"));
			for(int i=0;i<pages.size();i++) {
				pages.get(i).click();
				//geting text from all the td tag
				List<WebElement> rows = driver.findElements(By.xpath("//table[@id='productTable']/tbody/tr/td"));
				for(WebElement data:rows) {
					if(data.getText().equalsIgnoreCase(targetText)) {
						System.out.println("Text found on page no: " +(i+1) + "  " + data.getText());
						found=true;
						break;
						
					}
									
				}
				if(found) break;
			}
			if(!found) {
				System.out.println("Text does not match");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
