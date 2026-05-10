package web.common.utils;

import java.util.Map;

public class ElementFinder {

    public static String getElement(String page, String element) {

        Map<String, Object> repo = RepoReader.getRepo();

        Object pageObj = repo.get(page);

        if (!(pageObj instanceof Map)) {
            throw new RuntimeException("Invalid page: " + page);
        }

        Map<?, ?> pageMap = (Map<?, ?>) pageObj;

        Object locator = pageMap.get(element);

        if (locator == null) {
            throw new RuntimeException("Element not found: " + element);
        }

        return locator.toString();
    }
}