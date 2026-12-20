package seleniumpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class example {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		String url="https://proposalfinder.com/create-wedding-profile";
		driver.get(url);
		driver.manage().window().maximize();
		Select select = new Select(driver.findElement(By.id("register-gender")));
		select.selectByVisibleText("Male");
		driver.findElement(By.id("reg-fname")).sendKeys("Rohit");
		driver.findElement(By.id("reg-lname")).sendKeys("palve");
		Select select1 = new Select(driver.findElement(By.xpath("(//select[@id=\"cp-religion\"])[1]")));
		Thread.sleep(2000);
		select1.selectByValue("Hindu");
		

	}

}
