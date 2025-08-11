import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = {"src/main/resources/Feature/Login.feature",
//                    "src/main/resources/Feature/Login.Featues2"
                      "src/main/resources/Feature/HomePage.feature"
                    }
        ,glue = {"stepdefinitionfiles"}
        ,monochrome = true
)

public class TestRunner {




}
