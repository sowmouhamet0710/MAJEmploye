package odbc;

import com.sun.jna.Pointer;

public class OdbcCreateStatement {

    private final OdbcConnection connection;
    
    private final Pointer stmt;

    public OdbcCreateStatement(OdbcConnection connection, Pointer stmt) {
        this.connection = connection;
        this.stmt = stmt;
    }

    public OdbcResultSet executeQuery(String sql) {

        short rc = ODBC.INSTANCE.SQLExecDirect(
                stmt,
                sql,
                sql.length());

        if (rc != ODBC.SQL_SUCCESS
                && rc != ODBC.SQL_SUCCESS_WITH_INFO) {
            throw new RuntimeException(
            		"Erreur SQLBindParameter");
        }

        return new OdbcResultSet(stmt);
    }

    public int executeUpdate(String sql) {

        short rc = ODBC.INSTANCE.SQLExecDirect(
                stmt,
                sql,
                sql.length());

        if (rc != ODBC.SQL_SUCCESS
                && rc != ODBC.SQL_SUCCESS_WITH_INFO) {
            throw new RuntimeException(
                "Erreur SQLBindParameter ");
        }

        return 0;
    }

    public void close() {
        ODBC.INSTANCE.SQLFreeHandle(
            ODBC.SQL_HANDLE_STMT,
            stmt);
    }
}