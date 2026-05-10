package web.common.glue;

import java.io.IOException;
import java.sql.Timestamp;
import java.time.Duration;
import java.time.Instant;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Then;
import web.common.agents.WebBrowserAgent;
import web.common.utils.AgentManager;
import web.common.utils.ScreenShotsUtil;

public class CustomizedCommonStepDefs {

    
    public static Timestamp timeBefore, timeAfter;
    public Scenario scenario;

    @Before
    public void beforeHook(Scenario scenario) {
        System.out.println("@Before Scenario: " + scenario.getName());

        timeBefore = new Timestamp(System.currentTimeMillis());
        this.scenario = scenario;
    }

    @After
    public void afterHook(Scenario scenario)
            throws IOException, ClassNotFoundException {


        timeAfter = new Timestamp(System.currentTimeMillis());


        Instant start = timeBefore.toInstant();
        Instant end = timeAfter.toInstant();
        int seconds = (int) Duration.between(start, end).getSeconds();

       

        WebBrowserAgent agent = AgentManager.getAgent("WebChromeAgent");

        ScreenShotsUtil util = new ScreenShotsUtil(agent.getDriver());

        util.saveScreenshotsToExcel(
                scenario.getName(),
                seconds,
                scenario.getStatus().toString()
        );
      
   

     
    }

    @Then("^([^\\s]+) capture screenshot$")
    public void captureScreenshot(String agentName) throws Exception {

        WebBrowserAgent agent = AgentManager.getAgent(agentName);

        ScreenShotsUtil util = new ScreenShotsUtil(agent.getDriver());

        util.captureScreenshot(scenario.getId());
    }
}