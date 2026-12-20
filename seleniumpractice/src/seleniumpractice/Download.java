package seleniumpractice;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Download {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/upload-download");
		driver.findElement(By.linkText("Download")).click();
		Thread.sleep(2000);
		File file = new File("C:\\Users\\rohit\\Downloads\\Company.pdf");
		driver.findElement(By.xpath("//input[@label=\"Select a File\"]")).sendKeys(file.getAbsolutePath());
		

	}

}
