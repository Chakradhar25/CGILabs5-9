package pak1;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
 
import io.github.bonigarcia.wdm.WebDriverManager;

public class TC_25AUG_01Navigation {
	public static void main(String[] args) {

		// TODO Auto-generated method stub

		WebDriverManager.chromedriver().setup();

		WebDriver driver=new ChromeDriver();

		driver.get("https://www.google.com");

		System.out.println("title is:"+driver.getTitle());

		driver.navigate().to("https://www.myntra.com/");
		
		System.out.println("title is:"+driver.getTitle());
		
		driver.navigate().back();
		
		System.out.println("title is:"+driver.getTitle());
		
		driver.navigate().forward();
		
		System.out.println("title is:"+driver.getTitle());
		
		driver.navigate().back();

	}

}




 

 