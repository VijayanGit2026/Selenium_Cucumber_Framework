package com.saucedemo.runners;
// Objective: Configure Cucumber execution using TestNG and generate Allure-compatible reports.
import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features",
    glue = {
        "com.saucedemo.stepdefinitions",
        "com.saucedemo.hooks"
    },
    plugin = {
        "pretty",
        "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
    },
    monochrome = true,
    publish = false
)
public class TestRunner extends AbstractTestNGCucumberTests {

    // Enable parallel scenario execution through TestNG
    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}

/*
# Before running TestRunner in Eclipse:
$env:JAVA_HOME = 'D:\Automation\Eclipse\eclipse\plugins\org.eclipse.justj.openjdk.hotspot.jre.full.win32.x86_64_25.0.5.v20261124-1128\jre'
Set-Location D:\Automation\eclipse-workspace\Selenium_Cucumber_Framework
if (-not (Test-Path .\allure-results)) {
    New-Item -ItemType Directory -Path .\allure-results | Out-Null
}
Get-ChildItem .\allure-results -Force | Remove-Item -Recurse -Force
if (Test-Path .\allure-report\history) {
    Copy-Item .\allure-report\history .\allure-results\history -Recurse -Force
}

# Run TestRunner.java in Eclipse: Right-click -> Run As -> TestNG Test

# After TestRunner passes:
allure.cmd generate allure-results -o allure-report --clean
allure.cmd open allure-report
*/
