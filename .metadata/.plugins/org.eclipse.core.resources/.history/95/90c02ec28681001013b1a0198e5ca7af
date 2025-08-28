package Test;

import org.testng.annotations.Test;

import pages.LoginorangeHRM;

import org.testng.annotations.BeforeTest;

import java.io.FileReader;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;

public class TestGoogle {
  @Test
  public void f() throws Exception {
	  FileReader fr=new FileReader("D:\\MavenProject\\Swaglab\\Utility\\Data.Properties");
	  Properties pr=new Properties();
	  pr.load(fr);
	  
	  WebDriver driver=new ChromeDriver();
		driver.get(pr.getProperty("url"));
		
		LoginorangeHRM l=new LoginorangeHRM(driver);
		
		Thread.sleep(10000);
		l.enterUn(pr.getProperty("un"));
		l.enterPW(pr.getProperty("pw"));
  }
  @BeforeTest
  public void beforeTest() {
  }

  @AfterTest
  public void afterTest() {
  }

}
