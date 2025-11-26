package com.cfn.runner;

import org.testng.annotations.BeforeSuite;

import com.cfn.base.BaseClass;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.CucumberOptions.SnippetType;

@CucumberOptions(
		features = "src/main/resources/com.cfn.Feature",
		snippets = SnippetType.CAMELCASE,
		glue = {"com.cfn.StepDefinition","com.cfn.Hooks"},
		dryRun = !true,
		tags = "@smoke or @sanity or @regression",
		plugin = {
				"pretty",
				"html:reports/index.html",
				"json:reports/index.json",
				"junit:reports/index.xml",
				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
		}
		)
public class LoginRun extends AbstractTestNGCucumberTests{

	
	@BeforeSuite
	public void beforeTest()
	{
		BaseClass base=new BaseClass();
		base.createWebdriver();
	}

}
  