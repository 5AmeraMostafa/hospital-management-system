package projectswe1;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Reads the database connection details from config.properties.
 *
 * config.properties is not part of the repository, because it holds the
 * database password. Copy config.example.properties to config.properties
 * and fill in your own SQL Server details.
 */
public class DbConfig {

    private static final String FILE_NAME = "config.properties";

    private static Properties properties;

    private static Properties load() {
        if (properties != null) {
            return properties;
        }

        Properties loaded = new Properties();

        try {
            File file = new File(FILE_NAME);

            if (file.exists()) {
                try (InputStream in = new FileInputStream(file)) {
                    loaded.load(in);
                }
            } else {
                try (InputStream in = DbConfig.class.getResourceAsStream("/" + FILE_NAME)) {
                    if (in == null) {
                        throw new IllegalStateException(
                                FILE_NAME + " was not found. Copy config.example.properties to "
                                + FILE_NAME + " and fill in your database details.");
                    }
                    loaded.load(in);
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("Could not read " + FILE_NAME, e);
        }

        properties = loaded;
        return loaded;
    }

    /**
     * Returns the full JDBC connection string, including the user and password.
     */
    public static String getUrl() {
        String base = required("db.url");
        String user = required("db.user");
        String password = required("db.password");

        String separator = base.endsWith(";") ? "" : ";";
        return base + separator + "user=" + user + ";password=" + password + ";";
    }

    private static String required(String key) {
        String value = load().getProperty(key);

        if (value == null || value.trim().isEmpty()) {
            throw new IllegalStateException(key + " is missing from " + FILE_NAME);
        }

        return value.trim();
    }
}
