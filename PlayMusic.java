package youtube;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class PlayMusic {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.youtube.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//*[@id=\"center\"]/yt-searchbox/div[1]/form/input")).isDisplayed();
		driver.findElement(By.xpath("//*[@id=\"center\"]/yt-searchbox/div[1]/form/input")).click();
		driver.findElement(By.xpath("//*[@id=\"center\"]/yt-searchbox/div[1]/form/input"))
	      .sendKeys("Pushpa" + Keys.ENTER);
		Thread.sleep(5000);		
		

//		
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	     WebElement videoLink = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//yt-formatted-string[contains(text(), 'Pushpa Pushpa (Lyrical)-Pushpa 2 The Rule')]")));
         videoLink.click();
         Thread.sleep(30000);	


		driver.quit(); 
	}

}
