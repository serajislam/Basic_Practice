package basicSeleniumPractice;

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

		// find total number of page
		// click every page
		// read data from each page
		List<WebElement> pages = driver.findElements(By.xpath("//ul[@id='pagination']//a"));
		int pageSize = pages.size();

		System.out.println(pages.size());

		// String tagetTxt = "Portable Charger";
		String tagetTxt = "Wireless Mouse 20";

		boolean found = false;

		for (int i = 0; i < pageSize; i++) {
			pages.get(i).click();

			// reading data from each page & compare
			List<WebElement> tableData = driver.findElements(By.xpath("//table[@id='productTable']//tr//td"));
			for (WebElement el : tableData) {
				if (el.getText().equalsIgnoreCase(tagetTxt)) {
					System.out.println("Text found on page : " + (+i + 1) + ". text is:  " + el.getText());
					found = true;
					break;
				}
			}

			if (found)break;
			System.out.println("Not found on page : " + (+i + 1));

		}

		if (!found) {
			System.out.println("Not found in any page. total page : " + pageSize);
		}

	}

}
