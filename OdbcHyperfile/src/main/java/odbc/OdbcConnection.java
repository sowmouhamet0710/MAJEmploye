package odbc;

import com.sun.jna.Pointer;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.PointerByReference;
import com.sun.jna.ptr.ShortByReference;

public class OdbcConnection {

    private Pointer henv;
    private Pointer hdbc;
    private boolean autoCommit = true;
    
    public void connect(String dsn) {
        connect(dsn, null, null);
    }

    public void connect(String dsn, String user, String password) {

        PointerByReference envRef = new PointerByReference();

        check(
            ODBC.INSTANCE.SQLAllocHandle(
                ODBC.SQL_HANDLE_ENV,
                null,
                envRef),
            ODBC.SQL_HANDLE_ENV,
            null
        );

        henv = envRef.getValue();

        check(
            ODBC.INSTANCE.SQLSetEnvAttr(
                henv,
                ODBC.SQL_ATTR_ODBC_VERSION,
                Pointer.createConstant(ODBC.SQL_OV_ODBC3),
                0),
            ODBC.SQL_HANDLE_ENV,
            henv
        );

        PointerByReference dbcRef = new PointerByReference();

        check(
            ODBC.INSTANCE.SQLAllocHandle(
                ODBC.SQL_HANDLE_DBC,
                henv,
                dbcRef),
            ODBC.SQL_HANDLE_ENV,
            henv
        );

        hdbc = dbcRef.getValue();

        short userLen = (short) (user != null ? user.length() : 0);
        short passLen = (short) (password != null ? password.length() : 0);

        check(
            ODBC.INSTANCE.SQLConnect(
                hdbc,
                dsn,
                (short) dsn.length(),
                user,
                userLen,
                password,
                passLen),
            ODBC.SQL_HANDLE_DBC,
            hdbc
        );

        System.out.println("Connecté à " + dsn);
    }

    public int executeUpdate(String sql) {

        Pointer stmt = createStatement();

        try {

            check(
                ODBC.INSTANCE.SQLExecDirect(
                    stmt,
                    sql,
                    sql.length()),
                ODBC.SQL_HANDLE_STMT,
                stmt
            );

            IntByReference rowCount =
                    new IntByReference();

            check(
                ODBC.INSTANCE.SQLRowCount(
                    stmt,
                    rowCount),
                ODBC.SQL_HANDLE_STMT,
                stmt
            );

            return rowCount.getValue();

        } finally {

            ODBC.INSTANCE.SQLFreeHandle(
                ODBC.SQL_HANDLE_STMT,
                stmt);
        }
    }

    public OdbcResultSet executeQuery(String sql) {

        Pointer stmt = createStatement();

        check(
            ODBC.INSTANCE.SQLExecDirect(
                stmt,
                sql,
                sql.length()),
            ODBC.SQL_HANDLE_STMT,
            stmt
        );

        return new OdbcResultSet(stmt);
    }


    private Pointer createStatement() {

        PointerByReference stmtRef =
                new PointerByReference();

        check(
            ODBC.INSTANCE.SQLAllocHandle(
                ODBC.SQL_HANDLE_STMT,
                hdbc,
                stmtRef),
            ODBC.SQL_HANDLE_DBC,
            hdbc
        );

        return stmtRef.getValue();
    }

    private void check(
            short rc,
            short handleType,
            Pointer handle) {

        if (rc == ODBC.SQL_SUCCESS
                || rc == ODBC.SQL_SUCCESS_WITH_INFO) {
            return;
        }

        throw new RuntimeException(
            getError(handleType, handle));
    }

    private String getError(
            short handleType,
            Pointer handle) {

        if (handle == null) {
            return "Erreur ODBC inconnue";
        }

        byte[] state = new byte[10];
        byte[] text = new byte[4096];

        IntByReference nativeError =
                new IntByReference();

        ShortByReference textLength =
                new ShortByReference();

        ODBC.INSTANCE.SQLGetDiagRec(
            handleType,
            handle,
            (short) 1,
            state,
            nativeError,
            text,
            (short) text.length,
            textLength);

        return new String(text).trim();
    }
    
    
    public OdbcPreparedStatement prepareStatement(
            String sql) {

        Pointer stmt = createStatement();

        check(
            ODBC.INSTANCE.SQLPrepare(
                stmt,
                sql,
                sql.length()
            ),
            ODBC.SQL_HANDLE_STMT,
            stmt
        );

        return new OdbcPreparedStatement(
                this,
                stmt,
                sql);
    }
    
   //transaction
    public void setAutoCommit(
            boolean autoCommit) {

        int mode =
            autoCommit
                ? ODBC.SQL_AUTOCOMMIT_ON
                : ODBC.SQL_AUTOCOMMIT_OFF;

        check(
            ODBC.INSTANCE.SQLSetConnectAttr(
                hdbc,
                ODBC.SQL_ATTR_AUTOCOMMIT,
                Pointer.createConstant(mode),
                0
            ),
            ODBC.SQL_HANDLE_DBC,
            hdbc
        );

        this.autoCommit = autoCommit;
    }
    public boolean getAutoCommit() {
        return autoCommit;
    }
    
    public void commit() {

        check(
            ODBC.INSTANCE.SQLEndTran(
                ODBC.SQL_HANDLE_DBC,
                hdbc,
                ODBC.SQL_COMMIT
            ),
            ODBC.SQL_HANDLE_DBC,
            hdbc
        );
    }
    
    public void rollback() {

        check(
            ODBC.INSTANCE.SQLEndTran(
                ODBC.SQL_HANDLE_DBC,
                hdbc,
                ODBC.SQL_ROLLBACK
            ),
            ODBC.SQL_HANDLE_DBC,
            hdbc
        );
    }
    
    
    public void close() {
        try {
            if (!autoCommit) {
                try {
                    rollback();
                } catch(Exception e) {
                }
            }
        } finally {
            if (hdbc != null) {
                ODBC.INSTANCE.SQLDisconnect(hdbc);
                ODBC.INSTANCE.SQLFreeHandle(
                    ODBC.SQL_HANDLE_DBC,
                    hdbc);
                hdbc = null;
            }
            if (henv != null) {
                ODBC.INSTANCE.SQLFreeHandle(
                    ODBC.SQL_HANDLE_ENV,
                    henv);
                henv = null;
            }
        }
    }
 
}