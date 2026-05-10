package web.common.runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "feature",
        glue = "web.common.glue",
        plugin = {"pretty", "html:target/report.html"},
        tags="@Master3"
)
public class RunCucumberTest {
}
