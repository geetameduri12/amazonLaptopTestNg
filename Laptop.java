package amazonLaptopTestNg;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
/*Open Amazon->Search Laptop. Select HP brand. Select 4 Stars & Above. 
 * Verify every displayed product belongs to HP. Write using TestNG push your code to your any new created repo.
 */
public class Laptop extends BaseTestAmazonLaptop
{ 
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	@Test
	  public void amazonLaptop() throws InterruptedException 
	  {
	
		  /*WebElement continueshopping = driver.findElement(By.xpath("//button[text()='Continue shopping']"));
		  wait.until(ExpectedConditions.visibilityOf(continueshopping));
		  continueshopping.click();
		  Thread.sleep(3000);*/
		  
		/*  WebElement signin = driver.findElement(By.xpath("//input[@type='email']"));
			wait.until(ExpectedConditions.visibilityOf(signin));
			  signin.sendKeys("8500448418"+Keys.ENTER);
			  
			  WebElement password = driver.findElement(By.xpath("//input[@type='password']"));
			  wait.until(ExpectedConditions.visibilityOf(password));
			  password.sendKeys("Grps@2007"+Keys.ENTER);*/
		
		WebElement laptop = driver.findElement(By.id("twotabsearchtextbox"));
		wait.until(ExpectedConditions.visibilityOf(laptop));
		laptop.sendKeys("Laptop"+Keys.ENTER);
		
		WebElement hplaptop = driver.findElement(By.xpath("//div[@id='brandsRefinements']/descendant::span[text()='HP']/preceding-sibling::div/label/i"));
		wait.until(ExpectedConditions.elementToBeClickable(hplaptop));
		
		WebElement reviewstarts4 = driver.findElement(By.xpath("//div[@id='reviewsRefinements']/descendant::i/following-sibling::span[text()='& Up']"));
		wait.until(ExpectedConditions.elementToBeClickable(reviewstarts4));
		reviewstarts4 .click();
		
		List<WebElement> products = driver.findElements(By.xpath("//img[@class='s-image']"));

		for (WebElement product : products) 
		{

		    String title = product.getText().trim();
		    System.out.println(title);

		    Assert.assertTrue(title.toUpperCase().contains("HP"),"Non-HP product found: " + title);
		    
		}
		
}
}
