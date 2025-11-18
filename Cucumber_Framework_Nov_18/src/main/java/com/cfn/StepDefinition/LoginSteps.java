package com.cfn.StepDefinition;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {

	WebDriver driver;

	@Given("the user is on the OrangeHRM login page")
	public void theUserIsOnTheOrangeHRMLoginPage() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
	}

	@When("the user enters username and password")
	public void theUserEntersUsernameAndPassword() {
		WebElement usernameField = driver.findElement(By.name("username"));
		WebElement passwordField = driver.findElement(By.name("password"));

		usernameField.sendKeys("Admin");
		passwordField.sendKeys("admin123");
	}

	@When("clicks the login button")
	public void clicksTheLoginButton() {
	    WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));
	    loginButton.click();

	}

	@Then("the user should see the dashboard")
	public void theUserShouldSeeTheDashboard() {
	    WebElement dashboardIcon = driver.findElement(By.xpath("//h6[text()='Dashboard']"));
	    System.out.println(dashboardIcon.isDisplayed());

	}
}
