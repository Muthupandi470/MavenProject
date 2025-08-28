package Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pages.LoginorangeHRM;
public class GoogleSearchPage{
	private static WebDriver driver=null;
	public static void runpara() throws Exception
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		LoginorangeHRM l=new LoginorangeHRM(driver);
		
		Thread.sleep(10000);
		l.enterUn("Admin");
		l.enterPW("admin123");
	}
	public static void main(String[] args) throws Exception {
		runpara();
	}

	

}
