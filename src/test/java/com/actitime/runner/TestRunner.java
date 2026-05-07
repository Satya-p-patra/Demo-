package com.actitime.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = {"src/test/resources/features"},
		glue = {"com.actitime.stepdefinitions", "com.actitime.hooks"},
		plugin = {"pretty", "html:target/cucumber_reports/CucumberReport.html"}
)
public class TestRunner extends AbstractTestNGCucumberTests{
}