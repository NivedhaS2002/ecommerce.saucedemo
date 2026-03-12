package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import utilities.ConfigReader;

public class BaseTest {

public WebDriver driver;

@BeforeMethod

public void setup(){

String url = ConfigReader.getProperty("url");

driver = new ChromeDriver();

driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

driver.get(url);

}

@AfterMethod

public void tearDown(){

driver.quit();

}

}