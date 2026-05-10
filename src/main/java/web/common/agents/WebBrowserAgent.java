package web.common.agents;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebBrowserAgent {
    private WebDriver driver;

    public void start() {
        driver = new ChromeDriver();
    }

    public WebDriver getDriver() {
        return driver;
    }

    public void open(String url) {
        driver.get(url);
    }
}
