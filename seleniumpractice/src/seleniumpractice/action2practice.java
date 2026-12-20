package seleniumpractice;

import java.awt.Window;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class action2practice {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/droppable");
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.facebook.com/");
		
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://wpsgp.in/");
		
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://demo-qa-app.azurewebsites.net/alerts");
		
		driver.get("https://demo-qa-app.azurewebsites.net/links");
		driver.findElement(By.id("simpleLink")).click();
		Set<String> windowhandles = driver.getWindowHandles();
		Iterator<String> it = windowhandles.iterator();
		String parentid = it.next();
		String childid =it.next();
		Thread.sleep(2000);
		driver.switchTo().window(parentid);
		
		
		
		
	}

	
}
