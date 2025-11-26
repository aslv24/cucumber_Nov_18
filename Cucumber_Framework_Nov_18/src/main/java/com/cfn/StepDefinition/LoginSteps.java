package com.cfn.StepDefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.cfn.base.BaseClass;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps extends BaseClass{
	
	
	@Then("the user should see page title")
	public void theUserShouldSeePageTitle() {
		System.out.println(driver.getTitle());
	}
	@Then("the user should see page URL")
	public void theUserShouldSeePageURL() {
		System.out.println(driver.getCurrentUrl());
	}
	
	@When("the user enters username as {string} and password as {string}")
	public void theUserEntersUsernameAsAndPasswordAs(String username, String password) {
		WebElement usernameField = driver.findElement(By.name("username"));
		WebElement passwordField = driver.findElement(By.name("password"));

		usernameField.sendKeys(username);
		passwordField.sendKeys(password);
	}


	@When("clicks the login button")
	public void clicksTheLoginButton() {
	    WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));
	    loginButton.click();

	}

	@Then("the user should see the dashboard")
	public void theUserShouldSeeTheDashboard() {
	    WebElement dashboardIcon = driver.findElement(By.xpath("//u6[text()='Dashboard']"));
	    System.out.println(dashboardIcon.isDisplayed());

	}
}
