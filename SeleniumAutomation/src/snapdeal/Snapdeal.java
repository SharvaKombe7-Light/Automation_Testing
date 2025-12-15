package snapdeal;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;

public class Snapdeal {

	public static void main(String[] args) throws Throwable {

		WebDriver driver = new EdgeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));

		TakesScreenshot ts = (TakesScreenshot) driver;

		File source = ts.getScreenshotAs(OutputType.FILE);

		File target = new File("./Screenshot/Snapdeal_browser.png");

		FileHandler.copy(source, target);

		driver.get("https://www.snapdeal.com/");

		System.out.println(driver.getTitle());

		TakesScreenshot ts1 = (TakesScreenshot) driver;

		File source1 = ts1.getScreenshotAs(OutputType.FILE);

		File target1 = new File("./Screenshot/Snapdeal_browser.png");

		FileHandler.copy(source1, target1);

		WebElement search = driver.findElement(By.cssSelector("input#search-box-input"));
		search.click();

		search.sendKeys("Shoes");

		String Projectpath = System.getProperty("user.dir");

		System.out.println(Projectpath);

		Actions action = new Actions(driver);

		action.sendKeys(Keys.ENTER).build().perform();

	}

}
