package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features/",
        glue = "stepdefinitions",
//        tags = "@staging",
//        tags = "@prod",
//        tags = "@bvt",
        tags = "@datatable",
//        tags = "@prod and not @staging",
//        tags = "@prod and @staging",
//        tags = "@prod or @staging and not @bvt",
//        tags = "@prod or @staging or @bvt",
        plugin = {"pretty", "html:target/cucumber-reports/cucumber-html-report.html",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
)
public class RunCucumberTest extends AbstractTestNGCucumberTests {
}
