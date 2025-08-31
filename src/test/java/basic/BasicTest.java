package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BasicTest {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
//		driver.get("https://www.google.com/");
		driver.get("https://in.bookmyshow.com/");

		driver.findElement(By.xpath("//p[text()='Delhi-NCR']")).click();
		driver.findElement(By.xpath("//*[@id=\"super-container\"]/div[1]/div[1]/div/div/div/div[2]/div[2]/div[1]/div")).click();
		driver.findElement(By.cssSelector("input#userMobileNumber")).sendKeys("9999999999");
		driver.findElement(By.xpath("//div[text()='Continue']")).click();
	}

}
