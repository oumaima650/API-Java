package ma.ensa.db;

import java.sql.*;
import java.util.*;


public class SQLServerDatabase implements DataBaseManager {
    private String url;
    private String user;
    private String password;
    private Connection conn;

    public SQLServerDatabase(Properties configuration) {
        this.url = configuration.getProperty("sqlserver.url");
        this.user = configuration.getProperty("sqlserver.user");
        this.password = configuration.getProperty("sqlserver.password");
    }

    @Override
    public void connecter() throws DataBaseException {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection(url, user, password);
            System.out.println("SQL Server : connecté");
        } catch (Exception e) {
            throw new DataBaseException("Erreur lors de la connexion à SQL Server", e);
        }
    }

    @Override
    public void deconnecter() throws DataBaseException {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
                System.out.println("SQL Server : déconnecté");
            }
        } catch (SQLException e) {
            throw new DataBaseException("Erreur lors de la déconnexion de SQL Server", e);
        }
    }

    @Override
    public List<Map<String, Object>> executeSelectQuery(String query) throws DataBaseException {
        List<Map<String, Object>> resultats = new ArrayList<>();
        try (
                Statement stm = conn.createStatement();
                ResultSet rs = stm.executeQuery(query)
        ) {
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
            throw new DataBaseException("Erreur lors de l'exécution de la requête SELECT SQL Server", e);
        }
        return resultats;
    }

    @Override
    public int executeUpdateQuery(String query) throws DataBaseException {
        int ligneMiseAJour = 0;
        try (Statement stmt = conn.createStatement()) {
            ligneMiseAJour = stmt.executeUpdate(query);
        } catch (SQLException e) {
            throw new DataBaseException("Erreur lors de l'exécution de la requête UPDATE/INSERT/DELETE SQL Server", e);
        }
        return ligneMiseAJour;
    }
}


