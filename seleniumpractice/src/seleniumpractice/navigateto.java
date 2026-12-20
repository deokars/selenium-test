package seleniumpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class navigateto {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://para.testar.org/parabank/about.htm");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		driver.navigate().back();
		Thread.sleep(2000);
		driver.navigate().forward();
		driver.navigate().refresh();
		driver.findElement(By.name("username")).sendKeys("Rohit");
		driver.findElement(By.name("password")).sendKeys("Rohit@123");
		Thread.sleep(2000);
		driver.findElement(By.className("button")).click();
		driver.close();
	}

}
