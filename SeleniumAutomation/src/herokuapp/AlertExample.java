package herokuapp;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertExample {

    public static void main(String[] args) throws Throwable {

        WebDriver driver = new ChromeDriver();

        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        
        Thread.sleep(3000);

        
        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
        
        Thread.sleep(3000);

        Alert alert = driver.switchTo().alert();
        System.out.println("Alert Text: " + alert.getText());
        alert.accept();
        
        Thread.sleep(3000);

        
        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();

        Alert confirm = driver.switchTo().alert();
        confirm.dismiss(); 
        
        Thread.sleep(3000);

        
        driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
        
        Thread.sleep(3000);

        Alert prompt = driver.switchTo().alert();
        prompt.sendKeys("Hello Alert!");
        prompt.accept();
        
        Thread.sleep(3000);

        driver.quit();
    }
}
