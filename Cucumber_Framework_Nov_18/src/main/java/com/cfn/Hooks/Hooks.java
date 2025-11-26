package com.cfn.Hooks;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.cfn.base.BaseClass;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks extends BaseClass {

	
	@Before
	public void before(Scenario scenario)
	{
		String id = scenario.getId();
		
		Integer line = scenario.getLine();
		
		String name = scenario.getName();
		
		System.out.println(id);
		
		System.out.println(line);
		
		System.out.println(name);
	}
	
	@After
	public void after(Scenario scenario)
	{
		boolean failed = scenario.isFailed();
		
		if(failed)
		{
			TakesScreenshot	screen=(TakesScreenshot)driver;
			byte[] screenshotAs = screen.getScreenshotAs(OutputType.BYTES);
			scenario.attach(screenshotAs, "image/png", "Failed screenshot attached...");
		}
	}
}
