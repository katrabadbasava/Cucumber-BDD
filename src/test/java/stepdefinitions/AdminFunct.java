package stepdefinitions;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AdminFunct {
	
	public static WebDriver driver;
	@Given("i open browser with url {string}")
	public void i_open_browser_with_url(String url) throws Throwable {
	    
	System.setProperty("webdriver.chrome.driver", "D:\\chro143\\chromedriver-win64\\chromedriver.exe");	
		
	driver = new ChromeDriver();
	
	Thread.sleep(500);
	
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
	driver.get(url);
	
	}
	@Then("i should see login page")
	public void i_should_see_login_page() {
		
		
		if(driver.findElement(By.xpath("//button[@type='submit']")).isDisplayed())
			
		{
			System.out.println("Login page is displayed");
			
		}
	    
	}
	@When("i enter username as {string}")
	public void i_enter_username_as(String username) throws Throwable {
	    
		driver.findElement(By.xpath("//input[@placeholder='Username']")).click();
		
	
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys(username);
		
		Thread.sleep(500);
		
	}
	@When("i enter password as {string}")
	public void i_enter_password_as(String password) throws Throwable {
		driver.findElement(By.xpath("//input[@placeholder='Password']")).click();
		Thread.sleep(500);
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(password);
	}
	@When("i click login")
	public void i_click_login() {
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	}
	@Then("i should see admin page")
	public void i_should_see_admin_page() {
	    
		String exp= " Dashboard";
		
		if(driver.findElement(By.xpath("//span[text()='Dashboard']")).equals(exp))
		{
	       System.out.println("Login success");
		}
		
	}
	@When("i click logout")
	public void i_click_logout() {
	    
		driver.findElement(By.xpath("//i[@class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']")).click();
		
		driver.findElement(By.xpath("//a[text()='Logout']")).click();
		
	}
	@When("i close browser")
	public void i_close_browser() {
	    
		driver.close();
	}

	


	
}
