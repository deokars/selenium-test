package seleniumpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class swaglab {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =  new ChromeDriver();
		String Url="https://www.saucedemo.com/";
		driver.get(Url);
		driver.manage().window().maximize();
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		Thread.sleep(2000);
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		Thread.sleep(2000);
		driver.findElement(By.id("login-button")).click();
		Thread.sleep(7000);
		driver.findElement(By.className("shopping_cart_link")).click();
		Thread.sleep(1000);
		driver.navigate().back();
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
        Thread.sleep(3000);
        driver.navigate().forward();
        driver.findElement(By.name("remove-sauce-labs-bike-light")).click();
        Thread.sleep(3000);
        driver.navigate().back();
        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
        Thread.sleep(3000);
        driver.navigate().forward();
        String expectedurl="https://www.saucedemo.com/cart.html";
        String actualurl=driver.getCurrentUrl();	
        
        if(expectedurl.equalsIgnoreCase(actualurl)) {
        	System.out.println("passed");
        }
        else {
        	System.out.println("failed");
        }
        driver.findElement(By.id("checkout")).click();
        Thread.sleep(2000);
        driver.navigate().back();
        Thread.sleep(2000);
        driver.navigate().forward();
        driver.findElement(By.id("first-name")).sendKeys("rohit");
        driver.findElement(By.id("last-name")).sendKeys("palve");
        driver.findElement(By.id("postal-code")).sendKeys("421201");
        driver.findElement(By.id("continue")).click();
        
        String checkouturl=driver.getCurrentUrl();
        System.out.println(checkouturl);
        ((JavascriptExecutor) driver).executeScript("window.scrollBy(0, 500)");
        driver.findElement(By.id("finish")).click();
        
        }
	

}
