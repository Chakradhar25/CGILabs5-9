package pak1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Lab9b {
	WebDriver driver;
  @Test(dataProvider = "dp")
  public void f(Integer n, String s) throws InterruptedException {
	  driver.get("https://tutorialsninja.com/demo/index.php?");
		WebElement Desktop = driver.findElement(By.linkText("Desktops"));
		Desktop.click();
		Thread.sleep(2000);
		
		String title = driver.getTitle();
		if (title.contains("Your Store")) {
			System.out.println("Title verified!");
		} else {
			System.out.println("Verfication failed!");
		}
		
		WebElement Mac = driver.findElement(By.linkText("Mac (1)"));
		Mac.click();
		
		WebElement dropdownId = driver.findElement(By.id("input-sort"));
		Select dropdownEl = new Select(dropdownId);
		dropdownEl.selectByVisibleText("Name (A - Z)");
		
		WebElement addToCart = driver.findElement(By.xpath("//button[@onclick=\"cart.add('41', '1');\"]"));
		addToCart.click();
		
		WebElement search = driver.findElement(By.name("search"));
		search.sendKeys("Mobile");
		
		WebElement searchBtn = driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']"));
		searchBtn.click();
				
		WebElement checkbox = driver.findElement(By.name("description"));
		checkbox.click();
		
		WebElement searchBtn1 = driver.findElement(By.id("button-search"));
		searchBtn1.click();
  }
  
  @Parameters("browser")
  @BeforeMethod
  public void beforeMethod(String brow) {
	  if(brow.equalsIgnoreCase("chrome"))
	  {
	  WebDriverManager.chromedriver().setup();
		 driver=new ChromeDriver();
	  }
	  if(brow.equalsIgnoreCase("edge"))
	  {
	  WebDriverManager.edgedriver().setup();
		 driver=new EdgeDriver();
	  }
	  if(brow.equalsIgnoreCase("firefox"))
	  {
	  WebDriverManager.firefoxdriver().setup();
		 driver=new FirefoxDriver();
	  }

	  
	  driver.manage().window().maximize();
  }
	  
  @AfterMethod
  public void afterMethod() {
  }


  @DataProvider
  public Object[][] dp() {
    return new Object[][] {
      new Object[] { 1, "a" },
      new Object[] { 2, "b" },
    };
  }
  @BeforeClass
  public void beforeClass() {
  }

  @AfterClass
  public void afterClass() {
  }

  @BeforeTest
  public void beforeTest() {
  }

  @AfterTest
  public void afterTest() {
  }

  @BeforeSuite
  public void beforeSuite() {
  }

  @AfterSuite
  public void afterSuite() {
  }

}
