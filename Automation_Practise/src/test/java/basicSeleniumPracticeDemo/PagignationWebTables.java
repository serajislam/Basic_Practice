package basicSeleniumPracticeDemo;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PagignationWebTables {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", ".\\Drivers\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(50));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));

		driver.get("https://testautomationpractice.blogspot.com/#");
	
/*
		//finding number of page
		List<WebElement> pages = driver.findElements(By.xpath("//ul[@id='pagination']//a"));
		System.out.println(pages.size());
		
		//clicking each pages
		for(int i=0;i<pages.size();i++) {
			pages.get(i).click();
			
			//reading data from each pages & printing
			List<WebElement> tableData = driver.findElements(By.xpath("//table[@id='productTable']//tbody//tr"));
			
			System.out.println("--- Data from Page " + (i + 1) + " ---");
			
			for(WebElement data:tableData) {
				List<WebElement> tableData1 =data.findElements(By.tagName("td"));
				for(WebElement cell:tableData1) {
					System.out.print(cell.getText() + "\t");
				}
				System.out.println();
			}
			System.out.println();
			
		}
		
		
*/
		
		// reading data from each page & compare. once found stop checking
		
		String tagetTxt = "Gaming Console";
		boolean found = false;
		List<WebElement> pages= driver.findElements(By.xpath("//ul[@id='pagination']//a"));
		
		for(int i=0;i<pages.size();i++) {
			pages.get(i).click();
			
			List<WebElement> rows= driver.findElements(By.xpath("//table[@id='productTable']//tr//td"));
			for(WebElement row:rows) {
				if(row.getText().equalsIgnoreCase(tagetTxt)) {
					System.out.println("Text found on page no: " + (+i+1));
					found = true;
					break;
				}
			}
			if(found)break;
			
		}
		
		if(!found) {
			System.out.println("not found in any page");
		}
		
	}

}
