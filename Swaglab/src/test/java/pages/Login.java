package pages;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;

public class Login {
 
  WebDriver driver=null;
	By Un=By.name("username");
	By pwd=By.name("password");
	@Test
	public void enterUn(String input)
	{
		driver.findElement(Un).sendKeys(input);
	}
	public void enterPW(String input)
	{
		driver.findElement(pwd).sendKeys(input);
	}
	public Login(WebDriver driver)
	{
		this.driver=driver;
	}

  @BeforeTest
  public void beforeTest() {
  }

  @AfterTest
  public void afterTest() {
  }

}
