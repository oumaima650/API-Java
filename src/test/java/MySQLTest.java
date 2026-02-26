
import com.opencsv.CSVReader;
import ma.ensa.db.DataBaseManager;
import ma.ensa.db.MySQLDataBase;
import ma.ensa.util.DBConfigLoader;
import org.junit.jupiter.api.*;

import java.io.FileReader;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.*;

public class MySQLTest {
    private static DataBaseManager db;

    @BeforeAll
    public static void setup() throws Exception {
        Properties props = DBConfigLoader.loadProperties("db.properties");

        db = new MySQLDataBase(props);
        db.connecter();
    }

    @AfterAll
    public static void tearDown() throws Exception {
        db.deconnecter();
    }

    @Test
    public void testInsertionUtilisateursDepuisCSV() {
        try (CSVReader reader = new CSVReader(new FileReader("src/test/resources/users.csv"))) {
            String[] line;
            reader.readNext();

            while ((line = reader.readNext()) != null) {
                String username = line[0];
                String email = line[1];

                String insertQuery = String.format(
                        "INSERT INTO user (nom, email) VALUES ('%s', '%s')",
                        username, email
                );

                int result = db.executeUpdateQuery(insertQuery);
                assertTrue(result > 0, "L'utilisateur n'a pas été inséré : " + username);
            }

        } catch (Exception e) {
            fail("Erreur lors de l'insertion depuis le CSV : " + e.getMessage());
        }
    }
}
