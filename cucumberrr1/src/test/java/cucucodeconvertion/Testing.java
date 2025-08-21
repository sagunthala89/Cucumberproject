package cucucodeconvertion;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class Testing {

	WebDriver driver;
	@Given("User should navigate to the application")
	public void Navigate() throws InterruptedException
	{
		driver=new ChromeDriver();

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(2000);
	}
	
	@And(" User enter the username")
	public void username() throws InterruptedException
	{
		driver.findElement(By.name("username")).sendKeys("Admin");
		Thread.sleep(2000);

	
		
	}
	
	@And("user enter the password")
	public void Password() throws InterruptedException
	{
		driver.findElement(By.name("password")).sendKeys("admin123");
		Thread.sleep(2000);
	}
	
	
	@Then("clik on login button")
	public void login() throws InterruptedException
	{
		driver.findElement(By.xpath("//button[@type='submit']"));
		Thread.sleep(2000);

	}
	
	@Then("login should be success")
	public void loginsuccess()
	{
		System.out.println("Login Successfull");

	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
