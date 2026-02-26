package ma.ensa;

import ma.ensa.db.DataBaseManager;
import ma.ensa.db.MySQLDataBase;
import ma.ensa.db.DataBaseException;
import ma.ensa.util.DBConfigLoader;

import java.util.Properties;

public class Main {
    public static void main(String[] args) {
        try {
            Properties props = DBConfigLoader.loadProperties("db.properties");

            DataBaseManager db = new MySQLDataBase(props);
            db.connecter();

            String insertQuery = "INSERT INTO user (nom, email) VALUES ('Aya', 'Aya@example.com')";
            int lignesAjoutees = db.executeUpdateQuery(insertQuery);

            if (lignesAjoutees > 0) {
                System.out.println("- " + lignesAjoutees + " utilisateur(s) ajouté(s) avec succès !");
            } else {
                System.out.println("- Aucun utilisateur ajouté.");
            }

            db.deconnecter();

        } catch (DataBaseException e) {
            System.err.println("Erreur DB : " + e.getMessage());
            e.printStackTrace();
        } catch (RuntimeException e) {
            System.err.println("Erreur critique : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
