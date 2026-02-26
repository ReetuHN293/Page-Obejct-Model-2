package testRunners;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;

//to run in Junit
//@RunWith(Cucumber.class)

//to run with TestNG
@io.cucumber.testng.CucumberOptions
(
features = "FeatureFiles/AssetRequest.feature",
glue =  "stepDefinitions",
dryRun = false,
tags = "@AssetRequest",
plugin = { "pretty" , "html:Test Reports/CucumberReport.html"}


)

public class TestCaseAR extends AbstractTestNGCucumberTests {	

}