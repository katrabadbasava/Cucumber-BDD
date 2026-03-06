package testrunners;

import org.junit.runner.RunWith;

import io.cucumber.junit.CucumberOptions;


import io.cucumber.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(features="featurefiles/Adminhrmline.feature",glue="stepdefinitions",dryRun=false)

public class TestAdmin {

}
