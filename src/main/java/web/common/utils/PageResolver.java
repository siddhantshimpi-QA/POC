package web.common.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.Map;

public class PageResolver {

    private WebDriver driver;
    private Map<String, Object> repo;

    public PageResolver(WebDriver driver) {
        this.driver = driver;
        this.repo = RepoReader.getRepo();  // 
        
          }

    public String getCurrentPage() {

        for (String page : repo.keySet()) {

            Object pageObj = repo.get(page);

            if (!(pageObj instanceof Map)) continue;

            Map<?, ?> pageMap = (Map<?, ?>) pageObj;

            Object traitObj = pageMap.get("trait");

            if (traitObj == null) continue;

            String traitXpath = traitObj.toString();

            if (!driver.findElements(By.xpath(traitXpath)).isEmpty()) {
                return page;
            }
        }

        throw new RuntimeException("No matching page found using trait");
    }
}