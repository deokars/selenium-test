package seleniumpractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class firststprogram {

	public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();	
	String url = "https://para.testar.org/parabank/about.htm";
	driver.get(url);
	driver.manage().window().maximize();
	String currenturl = driver.getCurrentUrl();
	String expectedurl = "www.google.com";
	
	String actualtitle = driver.getTitle();
	System.out.println(actualtitle);
	
	String expectedtitle= "www.google.com";
	
	if(actualtitle.equalsIgnoreCase(expectedtitle)) {
		System.out.println("passed");
	}
	else {
		System.out.println("failed");
	}
	if(currenturl.equalsIgnoreCase(expectedurl)) {
		System.out.println("passed");}
	else {
		System.out.println("Failed");
	}
	}

	}


