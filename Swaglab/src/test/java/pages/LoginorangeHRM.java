package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginorangeHRM {
	WebDriver driver=null;
	By Un=By.name("username");
	By pwd=By.name("password");
	public void enterUn(String input)
	{
		driver.findElement(Un).sendKeys(input);
	}
	public void enterPW(String input)
	{
		driver.findElement(pwd).sendKeys(input);
	}
	public LoginorangeHRM(WebDriver driver)
	{
		this.driver=driver;
	}
	

}
