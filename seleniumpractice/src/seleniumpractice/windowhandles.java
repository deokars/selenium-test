package seleniumpractice;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowhandles {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo-qa-app.azurewebsites.net/links");
		driver.findElement(By.id("simpleLink")).click();
		Set<String> windowhandles = driver.getWindowHandles();
		Iterator<String> it = windowhandles.iterator();
		String parentid = it.next();
		String childid =it.next();
		Thread.sleep(2000);
		driver.switchTo().window(parentid);
		driver.findElement(By.id("dynamicLink")).click();
		driver.switchTo().window(childid);
		driver.findElement(By.xpath("//img[@class=\"banner-image\"]")).click();
		driver.switchTo().window(parentid);

	}

}
