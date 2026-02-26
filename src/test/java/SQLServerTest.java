import com.opencsv.CSVReader;
import ma.ensa.db.DataBaseManager;
import ma.ensa.db.PostgreSQLDataBase;
import ma.ensa.db.SQLServerDatabase;
import ma.ensa.util.DBConfigLoader;
import org.junit.jupiter.api.*;

import java.io.FileReader;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.*;

public class SQLServerTest {
    private static DataBaseManager db;

    @BeforeAll
    public static void setup() throws Exception {
        System.out.println(" Chargement des propriétés PostgreSQL...");
        Properties props = DBConfigLoader.loadProperties("db.properties");

        db = new SQLServerDatabase(props);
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
            reader.readNext(); // Ignorer l'en-tête

            int totalInsérés = 0;

            while ((line = reader.readNext()) != null) {
                String username = line[0];
                String email = line[1];

                String insertQuery = String.format(
                        "INSERT INTO \"user\" (nom, email) VALUES ('%s', '%s')",
                        username, email
                );

                int result = db.executeUpdateQuery(insertQuery);
                assertTrue(result > 0, "l'utilisateur n'a pas été inséré : " + username);

                System.out.printf(" Utilisateur inséré : %s (%s)\n", username, email);
                totalInsérés++;
            }

            System.out.println("Insertion terminée ! Total utilisateurs insérés : " + totalInsérés);

        } catch (Exception e) {
            e.printStackTrace();
            fail("Erreur lors de l'insertion depuis le CSV : " + e.getMessage());
        }
    }
}

