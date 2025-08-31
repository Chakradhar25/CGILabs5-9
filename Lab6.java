package pak2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Lab6 {
	public static void main(String Args[]) throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		Thread.sleep(3000);
		
		WebElement loginEmail = driver.findElement(By.id("input-email"));
		loginEmail.sendKeys("reddychakradhar99@gmail.com");
		
		WebElement loginPasssword = driver.findElement(By.id("input-password"));
		loginPasssword.sendKeys("Chakri@22");
		
		WebElement loginBtn = driver.findElement(By.xpath("//input[@value='Login']"));
		loginBtn.click();
		
	    driver.findElement(By.linkText("Components")).click();
		
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//a[@href='https://tutorialsninja.com/demo/index.php?route=product/category&path=25_28']")).click();
		
		WebElement showDropdown = driver.findElement(By.id("input-limit"));
		Select showDropdownEl = new Select(showDropdown);
		showDropdownEl.selectByVisibleText("25");
		
		WebElement addToCart = driver.findElement(By.xpath("//button[@onclick=\"cart.add('42', '2');\"]"));
		addToCart.click();
		
		Thread.sleep(2000);
		
		WebElement specification = driver.findElement(By.xpath("//a[@href='#tab-specification']"));
		specification.click();

		WebElement addToWishList = driver.findElement(By.xpath("//button[@data-original-title=\"Add to Wish List\"]"));
		addToWishList.click();
		
		Thread.sleep(3000);
		
		String wishmsg = driver.findElement(By.cssSelector(".alert.alert-success")).getText();
		System.out.println(wishmsg);
		
		String wishMsg = driver.findElement(By.xpath("//div[contains(@class,'alert-success')]")).getText();
		System.out.println(wishMsg);

		
		WebElement search = driver.findElement(By.name("search"));
		search.sendKeys("Mobile");
		
		WebElement searchIcon = driver.findElement(By.xpath("//button[@class=\"btn btn-default btn-lg\"]"));
		searchIcon.click();
		
		WebElement checkBox = driver.findElement(By.id("description"));
		checkBox.click();
		
		
		WebElement search1 = driver.findElement(By.id("button-search"));
		search1.click();
		
		Thread.sleep(2000);
		
		WebElement HTC = driver.findElement(By.linkText("HTC Touch HD"));
		HTC.click();
		
		WebElement qty = driver.findElement(By.id("input-quantity"));
		qty.clear();
		qty.sendKeys("3");
		
		WebElement addToCart1 = driver.findElement(By.id("button-cart"));
		addToCart1.click();
		
		Thread.sleep(3000);
		String cartMsg = driver.findElement(By.cssSelector(".alert.alert-success")).getText();
		System.out.println(cartMsg);

	
		WebElement viewCart = driver.findElement(By.xpath("//button[@class='btn btn-inverse btn-block btn-lg dropdown-toggle']"));
		viewCart.click();
		
		Thread.sleep(3000);
		
		String verifyMobileName = driver.findElement(By.xpath("//h1[contains(text(),'HTC Touch HD']")).getText();
		System.out.println(verifyMobileName);
		
		WebElement checkOut = driver.findElement(By.xpath("(//a[@href='https://tutorialsninja.com/demo/index.php?route=checkout/cart'])[2]"));
		checkOut.click();
		
		WebElement myAccount = driver.findElement(By.xpath("(//a[@href='https://tutorialsninja.com/demo/index.php?route=account/account'])[1]"));
		myAccount.click();
		
		Thread.sleep(3000);
		
		WebElement Logout = driver.findElement(By.linkText("Logout"));
		Logout.click();
		
		String logout = driver.findElement(By.xpath("//h1[contains(text(),'Account Logout')]")).getText();
		System.out.println(logout);
		
		driver.findElement(By.linkText("Continue")).click();
	}
	
}
