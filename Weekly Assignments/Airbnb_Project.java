package selday5;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Airbnb_Project {
	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver dr = new ChromeDriver();
		dr.manage().window().maximize();
		dr.get("https://www.airbnb.co.in/");
		Thread.sleep(5000);
		try {
			dr.findElement(By.xpath("//div//button[text()='Got it']")).click();
		}
		catch(Exception e) {
			System.out.println("Exception Handled..!");
		}
		
		System.out.println("TC verify the first ten property prices not > 10k");
		WebElement where = dr.findElement(By.xpath("//div//div//input[@type='search']"));
		where.click();
		where.sendKeys("Lonavala");
		
		WebElement dates = dr.findElement(By.xpath("//div//div[text()='Add dates']"));
		dates.click();
		Thread.sleep(3000);

		dr.findElement(By.cssSelector("div button[tabindex='0'][aria-label*='1, Friday, January']")).click();
		dr.findElement(By.cssSelector("div button[aria-label*='4, Monday, January']")).click();
		
		dr.findElement(By.xpath("//div//div[text()='Add guests']")).click();
		Thread.sleep(2000);
		
		WebElement adult = dr.findElement(By.xpath("//div//button//span/following::button"));
		adult.click();
		adult.click();
		Thread.sleep(2000);
		
		
		WebElement child = dr.findElement(By.xpath("//div//button//span/following::button[5]"));
		child.click();
		child.click();
		Thread.sleep(2000);
		
		WebElement search = dr.findElement(By.xpath("//div//div[text()='Search']"));
		search.click();
		Thread.sleep(1000);
		
		try {
			dr.findElement(By.xpath("//div//button[text()='Got it']")).click();
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
		List<WebElement> priceList = dr.findElements(By.xpath
		("//span[contains(@class,'uesosmo atm_7l_8m3bwy atm_cs_uvf8uy atm_rd_14k51in')]"));
		for(int i=0; i<10; i++) {
			Thread.sleep(500);
			String price = priceList.get(i).getText();
			String listedPrice ="";
			int actualPrice = Integer.parseInt(price.replaceAll("[^0-9]", ""));
			if(actualPrice > 10000) {
				System.out.println(" TC Failed");
				listedPrice = priceList.get(i).getText();
				System.out.println(listedPrice);
			}
			else {
				System.out.println(" TC Passed");
				System.out.println(listedPrice);
			}
		}
		
		Thread.sleep(2000);
		dr.quit();
	}
}