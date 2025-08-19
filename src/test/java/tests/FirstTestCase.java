package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.edge.EdgeDriver;

public class FirstTestCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = (WebDriver) new ChromeDriver();
		// WebDriver driver1 =new EdgeDriver();
		driver.get("https://www.opencart.com/");
		driver.manage().window().maximize();
		String title = driver.getTitle();
		if (title.equals("OpenCart - Open Source Shopping Cart Solution")) {
			System.out.println("Page is valid");
		}
		driver.quit();
	}

	
}
