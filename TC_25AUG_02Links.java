package pak1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC_25AUG_02Links {
	public static void main(String args[]) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.myntra.com/");
		
		List<WebElement> allLinks = driver.findElements(By.tagName("a"));
		System.out.println("No of links :"+allLinks.size());
		
		for(WebElement link:allLinks) {
			System.out.println("Link is :"+link.getText());
		}
	}
}
