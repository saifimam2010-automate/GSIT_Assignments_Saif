package selday5;
import java.util.List;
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
		System.out.println("TC verify the first five property prices not > 10k");
		System.out.println("If price > 10k, TC failed and If price < 10k, TC passed");
		List<WebElement> priceList = dr.findElements(By.xpath
		("//span[contains(@class,'uesosmo atm_7l_8m3bwy atm_cs_uvf8uy atm_rd_14k51in')]"));
		for(int i=0; i<5; i++) {
			String price = priceList.get(i).getText();
			int actualPrice = Integer.parseInt(price.replaceAll("[^0-9]", ""));
			if(actualPrice >= 10000) {
				System.out.println("TC Failed");
			}
			else
				System.out.println("TC Passed");
		}
	}
}