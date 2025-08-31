package pak1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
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
import org.testng.annotations.Test;

public class Lab8a {
  WebDriver driver;	
  @Test(dataProvider = "dp")
  public void f(Integer n, String s) throws InterruptedException {
	  driver.get("https://tutorialsninja.com/demo/index.php?");
		
		WebElement Desktop = driver.findElement(By.linkText("Desktops"));
		Desktop.click();
		Thread.sleep(2000);
		
		WebElement Mac = driver.findElement(By.linkText("Mac (1)"));
		Mac.click();
		
		WebElement dropdownId = driver.findElement(By.id("input-sort"));
		Select dropdownEl = new Select(dropdownId);
		dropdownEl.selectByVisibleText("Name (A - Z)");
		
		WebElement addToCart = driver.findElement(By.xpath("//button[@onclick=\"cart.add('41', '1');\"]"));
		addToCart.click();
  }
  @BeforeMethod
  public void beforeMethod() {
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
