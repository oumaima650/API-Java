package ma.ensa.util;

import java.io.InputStream;
import java.util.Properties;

public class DBConfigLoader {
    public static Properties loadProperties(String filename) {
        Properties props = new Properties();
        try (InputStream input = ClassLoader.getSystemClassLoader().getResourceAsStream(filename)) {
            if (input == null) {
                throw new RuntimeException("Fichier " + filename + " introuvable dans le classpath !");
            }
            props.load(input);
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors du chargement du fichier " + filename, e);
        }
        return props;
    }
}
