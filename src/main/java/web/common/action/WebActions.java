package web.common.action;

import java.time.*;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import web.common.utils.AgentManager;
import web.common.utils.ElementFinder;
import web.common.utils.RepoReader;

public class WebActions {
	WebDriver driver;

    public WebActions(WebDriver driver) {
        new ElementFinder();
    }
    

    public void click(String agent, String locator) {

        WebDriver driver = AgentManager.getAgent(agent).getDriver();

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            WebElement element = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath(locator))
            );

            element.click();

        } catch (Exception e) {
            throw new RuntimeException(
                "Failed to click element: " + locator + "\nReason: " + e.getMessage()
            );
        }
    }

    public void type(String agent, String elementName, String text) {

        WebDriver driver = AgentManager.getAgent(agent).getDriver();
        String locator = RepoReader.get(elementName);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            WebElement element = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath(locator))
            );

            element.clear();          
            element.sendKeys(text);   

        } catch (StaleElementReferenceException e) {

            WebElement element = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath(locator))
            );

            element.clear();
            element.sendKeys(text);

        } catch (Exception e) {
            throw new RuntimeException(
                "Failed to type in element: " + elementName +
                "\nLocator: " + locator +
                "\nReason: " + e.getMessage()
            );
        }
    }
    
    public void verifyElementIsPresent(String agentName, String elementName) {
    	WebDriver driver = AgentManager.getAgent(agentName).getDriver();

        WebElement element = driver.findElement(By.xpath(elementName));

        if (element.isDisplayed()) {
        	 System.out.println("Element found: " + elementName);
        }
        throw new AssertionError("Element not found: " + elementName);
    }
     
}