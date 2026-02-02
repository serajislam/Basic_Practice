package basicSeleniumPracticeForInterview;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class StaticWebTablesInterview {

	public static void main(String[] args) {

		System.setProperty("webdriver.edge.driver", ".\\Drivers\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().window().maximize();
		
		driver.get("https://play2.automationcamp.ir/");

/*
		//getting colums size, get xpath till th tag
		
		List<WebElement> rows = driver.findElements(By.xpath("//div[@class='main']//fieldset//table/tbody/tr/th"));
		
		System.out.println(rows.size());
		
*/
		
/*
		//printing header only by tag nane th
		List<WebElement> rows = driver.findElements(By.xpath("//div[@class='main']//fieldset//table/tbody/tr"));
		
		List<WebElement> header = rows.get(0).findElements(By.tagName("th"));
		for(WebElement headers:header) {
			
			System.out.print(headers.getText() + " | ");
		}
		System.out.println();
		
*/
		
/*

	  //printing  table data only by tag nane td without header 
		
		List<WebElement> rows = driver.findElements(By.xpath("//div[@class='main']//fieldset//table/tbody/tr"));
		for(int i=1;i<rows.size();i++) {
			List<WebElement> data = rows.get(i).findElements(By.tagName("td"));
			for(WebElement allData:data) {
				System.out.print(allData.getText() + " | ");
			}
			System.out.println();
			
		}
		
*/
		
		
/*
		//printing all table data including header
		
		List<WebElement> rows=driver.findElements(By.xpath("//div[@class='main']//fieldset//table/tbody/tr"));
		List<WebElement> col=rows.get(0).findElements(By.tagName("th"));
		for(WebElement header:col) {
			System.out.print(header.getText() + " | ");
		}
		System.out.println();
		
		for(int i=1;i<rows.size();i++) {
			List<WebElement> data=rows.get(i).findElements(By.tagName("td"));		
			for(WebElement allData:data) {
				System.out.print(allData.getText() + " | ");
			}
			System.out.println();
		}
*/
		
		//printing based on condition
		String expTxt = "Personal Shopper123";
		boolean found = false;
		List<WebElement> rows = driver.findElements(By.xpath("//div[@class='main']//fieldset//table/tbody/tr"));
		for(int i=1;i<rows.size();i++) {
			List<WebElement> data = rows.get(i).findElements(By.tagName("td"));
			for(WebElement allData: data) {
				if(allData.getText().equals(expTxt)) {
					System.out.println("Text match: " + allData.getText());
					found=true;
					break;
				}
				
			}
			
		}
		if(!found) {
			System.out.println("No text found");
		}
		
		

	}

}
