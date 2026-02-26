package ma.ensa.db;

import java.util.List;
import java.util.Map;

public interface DataBaseManager {
        void connecter() throws DataBaseException;
        void deconnecter() throws DataBaseException;
        List<Map<String, Object>> executeSelectQuery(String sql) throws DataBaseException;
        int executeUpdateQuery(String sql) throws DataBaseException;
}
