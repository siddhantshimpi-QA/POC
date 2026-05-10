package web.common.utils;


import org.yaml.snakeyaml.Yaml;
import java.io.FileInputStream;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class RepoReader {

    private static final Map<String, Object> repo = new HashMap<>();
    private static final Map<String, String> elementIndex = new HashMap<>();

    public static void loadAll(String folderPath) {

        File folder = new File(folderPath);
        Yaml yaml = new Yaml();

        for (File file : folder.listFiles()) {

            if (file.isFile() && file.getName().endsWith(".yml")) {

                try (FileInputStream fis = new FileInputStream(file)) {

                    Map<String, Object> data = yaml.load(fis);

                    if (data != null) {
                        merge(data);
                        indexElements(data);
                    }

                } catch (Exception e) {
                    throw new RuntimeException("Error loading: " + file.getName(), e);
                }
            }
        }
    }

    private static void merge(Map<String, Object> data) {
        for (String key : data.keySet()) {
            repo.put(key, data.get(key));
        }
    }

    
    private static void indexElements(Map<String, Object> data) {

        for (String page : data.keySet()) {

            Object pageObj = data.get(page);

            if (!(pageObj instanceof Map)) continue;

            Map<?, ?> pageMap = (Map<?, ?>) pageObj;

            for (Map.Entry<?, ?> entry : pageMap.entrySet()) {

                String element = entry.getKey().toString();

                // skip trait
                if (element.equalsIgnoreCase("trait")) continue;

                String locator = entry.getValue().toString();

                if (elementIndex.containsKey(element)) {
                    throw new RuntimeException(
                        "Duplicate element name found: " + element +
                        " (Use unique names or revert to page.element)"
                    );
                }

                elementIndex.put(element, locator);
            }
        }
    }

    
    public static String get(String element) {

        String locator = elementIndex.get(element);

        if (locator == null) {
            throw new RuntimeException("Element not found: " + element);
        }

        return locator;
    }

    public static Map<String, Object> getRepo() {
        return repo;
    }
}