package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Flipkart {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();

		driver.findElement(By.xpath("//input[@class='Pke_EE']")).sendKeys("hairoil");

		Actions action = new Actions(driver);
		action.sendKeys(Keys.ENTER).build().perform();

		driver.findElement(
				By.xpath("//a[@title='EMAMI 7 Oils In One Hair Oil Makes Hair 20X Stronger And Manageable. Hair Oil']"))
				.click();
		
	}

}
