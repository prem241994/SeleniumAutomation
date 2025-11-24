package utility;

import org.yaml.snakeyaml.Yaml;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Map;

public class YamlReader {
    private Map<String, Object> data;

    public YamlReader(String filePath) {
        Yaml yaml = new Yaml();
        try (InputStream in = new FileInputStream(filePath)) {
            data = yaml.load(in);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load YAML file: " + filePath, e);
        }
    }

    public Object get(String key) {
        return data.get(key);
    }

    public Map<String, Object> getAll() {
        return data;
    }

    // Static method to provide test data from default YAML
    private static final String DEFAULT_YAML_PATH = "testdata.yaml";
    private static Map<String, Object> testData;
    static {
        YamlReader yamlReader = new YamlReader(DEFAULT_YAML_PATH);
        testData = yamlReader.getAll();
    }
    public static Map<String, Object> getTestData() {
        return testData;
    }

    public static Map<String, Object> getHomepageData() {
        Object homepage = testData.get("homepage");
        if (homepage instanceof Map) {
            return (Map<String, Object>) homepage;
        }
        throw new RuntimeException("Homepage data not found or invalid in YAML");
    }

    public static Map<String, Object> getSearchData() {
        Object search = testData.get("search");
        if (search instanceof Map) {
            return (Map<String, Object>) search;
        }
        throw new RuntimeException("Search data not found or invalid in YAML");
    }

    public static String getYamlValue(String token) {
        if (token == null || token.isEmpty()) {
            throw new IllegalArgumentException("Token must not be null or empty");
        }
        String[] keys = token.split("\\.");
        Object value = testData;
        for (String key : keys) {
            if (value instanceof Map) {
                value = ((Map<?, ?>) value).get(key);
            } else {
                value = null;
                break;
            }
        }
        return value != null ? value.toString() : null;
    }
}
