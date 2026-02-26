package ma.ensa.db;

import java.sql.*;
import java.util.*;

public class MySQLDataBase implements DataBaseManager {
    private final String url;
    private final String user;
    private final String password;
    private Connection connection;

    public MySQLDataBase(Properties config) {
        this.url = config.getProperty("mysql.url");
        this.user = config.getProperty("mysql.user");
        this.password = config.getProperty("mysql.password");
    }

    @Override
    public void connecter() throws DataBaseException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(url, user, password);
            System.out.println("MySQL : connecté");
        } catch (Exception e) {
            throw new DataBaseException("Erreur lors de la connexion à la base de données MySQL", e);
        }
    }

    @Override
    public void deconnecter() throws DataBaseException {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("MySQL : déconnecté");
            }
        } catch (SQLException e) {
            throw new DataBaseException("Erreur lors de la déconnexion de la base de données MySQL", e);
        }
    }

    public Connection getConnection() {
        return connection;
    }

    @Override
    public List<Map<String, Object>> executeSelectQuery(String query) throws DataBaseException {
        List<Map<String, Object>> resultats = new ArrayList<>();
        try (Statement stm = connection.createStatement();
             ResultSet rs = stm.executeQuery(query)) {

            ResultSetMetaData metaData = rs.getMetaData();
            int colonne = metaData.getColumnCount();

            while (rs.next()) {
                Map<String, Object> row = new HashMap<>();
                for (int i = 1; i <= colonne; i++) {
                    row.put(metaData.getColumnName(i), rs.getObject(i));
                }
                resultats.add(row);
            }
        } catch (SQLException e) {
            throw new DataBaseException("Erreur lors de l'execution de la requete SELECT", e);
        }
        return resultats;
    }

    @Override
    public int executeUpdateQuery(String query) throws DataBaseException {
        try (Statement stmt = connection.createStatement()) {
            return stmt.executeUpdate(query);
        } catch (SQLException e) {
            throw new DataBaseException("Erreur lors de l'execution de la requete UPDATE/INSERT/DELETE", e);
        }
    }
}
