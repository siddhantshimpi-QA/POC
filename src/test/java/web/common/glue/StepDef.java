package web.common.glue;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import web.common.action.WebActions;
import web.common.utils.AgentManager;
import web.common.utils.PageResolver;
import web.common.utils.RepoReader;

public class StepDef {
	WebDriver driver;
	WebActions action = new WebActions(driver);


    @Given("^(\\w+) open \"([^\"]*)\"$")
    public void open(String agent, String url) {
        web.common.utils.AgentManager.getAgent(agent).open(url);
    }

    @Then("^(\\w+) click on (.+)$")
    public void click(String agent, String element) {
    	String locator = RepoReader.get(element);
        action.click(agent, locator);
    }
    
    @Then("^(\\w+) enter (.+) \"([^\"]*)\"$")
    public void enterText(String agent, String elementName, String value) {
        WebActions action = new WebActions(driver);
        action.type(agent, elementName, value);
    }
        
    @Then("^(\\w+) is on \"([^\"]*)\"$")
    	public void validatePage(String agent, String expectedPage) {
    	WebDriver driver = AgentManager.getAgent(agent).getDriver();
    	PageResolver resolver = new PageResolver(driver);
    	    String actualPage = resolver.getCurrentPage();

    	    if (!actualPage.equals(expectedPage)) {
    	        throw new RuntimeException(
    	            " Expected: " + expectedPage + " but found: " + actualPage
    	        );
    	    }
    	}

   
    @Then("Wait {int} seconds")
    public void waitSeconds(int seconds) throws InterruptedException {
        Thread.sleep(seconds * 1000);
    }
    @Then("^(\\w+) close browser")
    public void closeBrowser(String agent) {

        try {
            AgentManager.getAgent(agent).getDriver().quit();
        } catch (Exception e) {
            throw new RuntimeException(
                " Failed to close browser for agent: " + agent, e
            );
        }
    }
    
    @Then("^(\\w+) verfies (.+) is present$")
    public void verifyElementIsPresent(String agent, String element) {
    	String locator = RepoReader.get(element);
        action.click(agent, locator);
    }
    
}
