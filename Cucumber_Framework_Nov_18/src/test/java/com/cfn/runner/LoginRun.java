package com.cfn.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.CucumberOptions.SnippetType;

@CucumberOptions(
		features = "src/main/resources/com.cfn.Feature",
		snippets = SnippetType.CAMELCASE,
		glue = "com.cfn.StepDefinition",
		dryRun = !true,
		plugin = {
				"pretty",
				"html:reports/index.html"
				
		}
		)
public class LoginRun extends AbstractTestNGCucumberTests{

	
}
