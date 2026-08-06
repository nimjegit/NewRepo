package rahulshettyacademy.tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.github.dockerjava.api.model.Driver;

public class AllLinks {

	@Test
	public void testLinks() {	
		System.setProperty("webdriver.gecko.driver", "C:\\seleniumgeckodriver-v0.37.0-win64\\geckodriver.exe");
		WebDriver driver = new FirefoxDriver();
		driver.get("https://www.google.com");
		String title = driver.getTitle();
		Assert.assertEquals(title,"Google");
		/**
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		List<WebElement> allLinks = driver.findElements(By.tagName("a"));
		int numberoflinks = allLinks.size();
		System.out.println(numberoflinks);
		for(int i=0 ; i<numberoflinks ; i++) {
			allLinks.get(i).click();
			System.out.println(driver.getTitle());
			driver.navigate().back();
			allLinks = driver.findElements(By.tagName("a"));
		} */
		driver.quit();
		}
}