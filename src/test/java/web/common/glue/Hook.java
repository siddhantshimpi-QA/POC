package web.common.glue;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
	import io.cucumber.java.Before;
	import io.cucumber.java.Scenario;
import web.common.utils.AgentManager;
import web.common.utils.RepoReader;

	public class Hook {

	    @Before
	    public void setup() {
	    	RepoReader.loadAll("repos/PageRepo");
	    }


	  
	    @After
	    public void afterScenario(Scenario scenario) {

	        if (scenario.isFailed()) {

	            WebDriver driver = AgentManager.getAgent("WebChromeAgent").getDriver();
	            
	            byte[] screenshot = ((TakesScreenshot) driver)
	                    .getScreenshotAs(OutputType.BYTES);

	            scenario.attach(screenshot, "image/png", "Failure Screenshot");
	            driver.close();
	        }
	    }
	    
	}

