package odbc;

import com.sun.jna.Pointer;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.LongByReference;
import com.sun.jna.ptr.PointerByReference;
import com.sun.jna.ptr.ShortByReference;

public class OdbcConnection {

    private Pointer henv;
    private Pointer hdbc;

    private boolean autoCommit = true;

    public OdbcConnection connect(String dsn) {
        return connect(dsn, null, null);
    }

    public OdbcConnection connect(
            String dsn,
            String user,
            String password) {

        PointerByReference envRef =
                new PointerByReference();

        check(
            ODBC.INSTANCE.SQLAllocHandle(
                ODBC.SQL_HANDLE_ENV,
                null,
                envRef
            ),
            ODBC.SQL_HANDLE_ENV,
            null
        );

        henv = envRef.getValue();

        check(
            ODBC.INSTANCE.SQLSetEnvAttr(
                henv,
                ODBC.SQL_ATTR_ODBC_VERSION,
                Pointer.createConstant(
                    ODBC.SQL_OV_ODBC3
                ),
                0
            ),
            ODBC.SQL_HANDLE_ENV,
            henv
        );

        PointerByReference dbcRef =
                new PointerByReference();

        check(
            ODBC.INSTANCE.SQLAllocHandle(
                ODBC.SQL_HANDLE_DBC,
                henv,
                dbcRef
            ),
            ODBC.SQL_HANDLE_ENV,
            henv
        );

        hdbc = dbcRef.getValue();

        short userLen =
                (short) (
                    user != null
                    ? user.length()
                    : 0
                );

        short passLen =
                (short) (
                    password != null
                    ? password.length()
                    : 0
                );

        check(
            ODBC.INSTANCE.SQLConnect(
                hdbc,
                dsn,
                (short) dsn.length(),
                user,
                userLen,
                password,
                passLen
            ),
            ODBC.SQL_HANDLE_DBC,
            hdbc
        );

        System.out.println(
            "Connecté à " + dsn
        );

        return this;
    }


    /*
     * Exécution d'une requête INSERT / UPDATE / DELETE
     */
    public int executeUpdate(String sql) {

        Pointer stmt =
                createStatement();

        try {

            check(
                ODBC.INSTANCE.SQLExecDirect(
                    stmt,
                    sql,
                    sql.length()
                ),
                ODBC.SQL_HANDLE_STMT,
                stmt
            );

            LongByReference rowCount =
                    new LongByReference();

            check(
                ODBC.INSTANCE.SQLRowCount(
                    stmt,
                    rowCount
                ),
                ODBC.SQL_HANDLE_STMT,
                stmt
            );

            return (int) rowCount.getValue();

        } finally {

            ODBC.INSTANCE.SQLFreeHandle(
                ODBC.SQL_HANDLE_STMT,
                stmt
            );
        }
    }


    /*
     * Exécution d'un SELECT
     */
    public OdbcResultSet executeQuery(String sql) {

        Pointer stmt =
                createStatement();

        try {

            check(
                ODBC.INSTANCE.SQLExecDirect(
                    stmt,
                    sql,
                    sql.length()
                ),
                ODBC.SQL_HANDLE_STMT,
                stmt
            );

            return new OdbcResultSet(stmt);

        } catch (Exception e) {

            /*
             * Si SQLExecDirect échoue,
             * il faut libérer le handle.
             */
            ODBC.INSTANCE.SQLFreeHandle(
                ODBC.SQL_HANDLE_STMT,
                stmt
            );

            throw e;
        }
    }


    /*
     * Création d'un handle Statement
     */
    public Pointer createStatement() {

        PointerByReference stmtRef =
                new PointerByReference();

        check(
            ODBC.INSTANCE.SQLAllocHandle(
                ODBC.SQL_HANDLE_STMT,
                hdbc,
                stmtRef
            ),
            ODBC.SQL_HANDLE_DBC,
            hdbc
        );

        return stmtRef.getValue();
    }


    /*
     * Vérification du code retour ODBC
     */
    private void check(
            short rc,
            short handleType,
            Pointer handle) {

        if (rc == ODBC.SQL_SUCCESS ||
            rc == ODBC.SQL_SUCCESS_WITH_INFO) {

            return;
        }

        throw new RuntimeException(
            "Erreur ODBC. RC = "
            + rc
            + "\n"
            + getError(
                handleType,
                handle
            )
        );
    }


    /*
     * Récupération du diagnostic ODBC
     */
    private String getError(
            short handleType,
            Pointer handle) {

        if (handle == null) {

            return "Erreur ODBC inconnue";
        }

        StringBuilder result =
                new StringBuilder();

        byte[] state =
                new byte[6];

        byte[] text =
                new byte[4096];

        IntByReference nativeError =
                new IntByReference();

        ShortByReference textLength =
                new ShortByReference();

        short recNumber = 1;

        while (true) {

            short rc =
                    ODBC.INSTANCE.SQLGetDiagRec(
                        handleType,
                        handle,
                        recNumber,
                        state,
                        nativeError,
                        text,
                        (short) text.length,
                        textLength
                    );

            if (rc == ODBC.SQL_NO_DATA) {
                break;
            }

            if (rc != ODBC.SQL_SUCCESS &&
                rc != ODBC.SQL_SUCCESS_WITH_INFO) {

                break;
            }

            String sqlState =
                    new String(
                        state,
                        0,
                        5,
                        java.nio.charset.StandardCharsets.US_ASCII
                    );

            int length =
                    textLength.getValue();

            if (length < 0) {
                length = 0;
            }

            if (length > text.length) {
                length = text.length;
            }

            String message =
                    new String(
                        text,
                        0,
                        length,
                        java.nio.charset.StandardCharsets.ISO_8859_1
                    );

            result.append(
                "SQLSTATE = "
            )
            .append(sqlState)
            .append("\nNative error = ")
            .append(nativeError.getValue())
            .append("\nMessage = ")
            .append(message)
            .append("\n");

            recNumber++;
        }

        if (result.length() == 0) {

            return "Aucun diagnostic ODBC disponible.";
        }

        return result.toString();
    }


    /*
     * PreparedStatement
     */
    public OdbcPreparedStatement prepareStatement(
            String sql) {

        Pointer stmt =
                createStatement();

        try {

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
                    sql
            );

        } catch (Exception e) {

            /*
             * Si SQLPrepare échoue,
             * on libère le statement.
             */
            ODBC.INSTANCE.SQLFreeHandle(
                ODBC.SQL_HANDLE_STMT,
                stmt
            );

            throw e;
        }
    }


    /*
     * Transactions
     */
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

        this.autoCommit =
                autoCommit;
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


    /*
     * Fermeture de la connexion
     */
    public void close() {

        try {

            if (!autoCommit) {

                try {
                    rollback();

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

        } finally {

            if (hdbc != null) {

                ODBC.INSTANCE.SQLDisconnect(
                    hdbc
                );

                ODBC.INSTANCE.SQLFreeHandle(
                    ODBC.SQL_HANDLE_DBC,
                    hdbc
                );

                hdbc = null;
            }

            if (henv != null) {

                ODBC.INSTANCE.SQLFreeHandle(
                    ODBC.SQL_HANDLE_ENV,
                    henv
                );

                henv = null;
            }
        }
    }
}