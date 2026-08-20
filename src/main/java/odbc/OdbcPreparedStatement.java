package odbc;

import java.nio.charset.StandardCharsets;

import com.sun.jna.Memory;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.LongByReference;
import com.sun.jna.ptr.ShortByReference;

public class OdbcPreparedStatement {

    private final OdbcConnection connection;
    private final Pointer stmt;

    /*
     * Tableau dynamique contenant les zones mémoire
     * utilisées pour les paramètres.
     */
    private Memory[] values = new Memory[0];

    /*
     * Tableau dynamique contenant les longueurs
     * des paramètres.
     */
    private LongByReference[] lengths =
            new LongByReference[0];

    public OdbcPreparedStatement(
            OdbcConnection connection,
            Pointer stmt,
            String sql) {

        this.connection = connection;
        this.stmt = stmt;
    }

    /*
     * Agrandit automatiquement les tableaux.
     */
    private void ensureCapacity(int index) {

        if (index < values.length) {
            return;
        }

        int newSize = Math.max(
                index + 1,
                values.length * 2 + 1
        );

        Memory[] newValues =
                new Memory[newSize];

        LongByReference[] newLengths =
                new LongByReference[newSize];

        System.arraycopy(
                values,
                0,
                newValues,
                0,
                values.length
        );

        System.arraycopy(
                lengths,
                0,
                newLengths,
                0,
                lengths.length
        );

        values = newValues;
        lengths = newLengths;
    }

    /*
     * Affecte une valeur String à un paramètre SQL.
     */
    public void setString(int index, String value) {

        ensureCapacity(index);

        /*
         * Gestion d'un vrai NULL SQL.
         */
        if (value == null) {

            LongByReference length =
                    new LongByReference(
                            ODBC.SQL_NULL_DATA
                    );

            short rc =
                    ODBC.INSTANCE.SQLBindParameter(
                            stmt,
                            (short) index,
                            ODBC.SQL_PARAM_INPUT,
                            ODBC.SQL_C_CHAR,
                            ODBC.SQL_VARCHAR,
                            0L,
                            (short) 0,
                            Pointer.NULL,
                            0L,
                            length
                    );

            if (rc != ODBC.SQL_SUCCESS &&
                rc != ODBC.SQL_SUCCESS_WITH_INFO) {

                throw new RuntimeException(
                        "Erreur SQLBindParameter pour NULL, rc="
                        + rc
                );
            }

            lengths[index] = length;
            values[index] = null;

            return;
        }

        /*
         * Conversion de la String en bytes.
         */
        byte[] bytes =
                (value + "\0").getBytes(
                        StandardCharsets.ISO_8859_1
                );

        /*
         * Allocation de mémoire native.
         */
        Memory mem =
                new Memory(bytes.length);

        mem.write(
                0,
                bytes,
                0,
                bytes.length
        );

        /*
         * On garde la référence Memory.
         */
        values[index] = mem;

        /*
         * LongByReference car SQLBindParameter
         * attend maintenant un LongByReference.
         */
        lengths[index] =
                new LongByReference(
                        value.length()
                );

        /*
         * Association du paramètre Java
         * avec le paramètre ODBC.
         */
        short rc =
                ODBC.INSTANCE.SQLBindParameter(
                        stmt,
                        (short) index,
                        ODBC.SQL_PARAM_INPUT,
                        ODBC.SQL_C_CHAR,
                        ODBC.SQL_VARCHAR,
                        (long) value.length(),
                        (short) 0,
                        mem,
                        (long) bytes.length,
                        lengths[index]
                );

        if (rc != ODBC.SQL_SUCCESS &&
            rc != ODBC.SQL_SUCCESS_WITH_INFO) {

            throw new RuntimeException(
                    "Erreur SQLBindParameter, rc="
                    + rc
            );
        }
    }

    /*
     * Exécute INSERT, UPDATE ou DELETE.
     */
    public long executeUpdate() {

        short rc =
                ODBC.INSTANCE.SQLExecute(stmt);

        if (rc != ODBC.SQL_SUCCESS &&
            rc != ODBC.SQL_SUCCESS_WITH_INFO) {

            String diagnostic =
                    getDiagnostic();

            throw new RuntimeException(
                    "Erreur SQLExecute. RC = "
                    + rc
                    + "\n"
                    + diagnostic
            );
        }

        /*
         * SQLRowCount utilise LongByReference.
         */
        com.sun.jna.ptr.LongByReference rows =
                new com.sun.jna.ptr.LongByReference();

        short rowRc =
                ODBC.INSTANCE.SQLRowCount(
                        stmt,
                        rows
                );

        if (rowRc != ODBC.SQL_SUCCESS &&
            rowRc != ODBC.SQL_SUCCESS_WITH_INFO) {

            throw new RuntimeException(
                    "Erreur SQLRowCount. RC = "
                    + rowRc
            );
        }

        return rows.getValue();
    }

    /*
     * Récupère les diagnostics ODBC.
     */
    private String getDiagnostic() {

        StringBuilder result =
                new StringBuilder();

        byte[] sqlState =
                new byte[6];

        byte[] message =
                new byte[1024];

        com.sun.jna.ptr.IntByReference nativeError =
                new com.sun.jna.ptr.IntByReference();

        ShortByReference textLength =
                new ShortByReference();

        short recNumber = 1;

        while (true) {

            short rc =
                    ODBC.INSTANCE.SQLGetDiagRec(
                            ODBC.SQL_HANDLE_STMT,
                            stmt,
                            recNumber,
                            sqlState,
                            nativeError,
                            message,
                            (short) message.length,
                            textLength
                    );

            if (rc == ODBC.SQL_NO_DATA) {
                break;
            }

            if (rc != ODBC.SQL_SUCCESS &&
                rc != ODBC.SQL_SUCCESS_WITH_INFO) {

                break;
            }

            String state =
                    new String(
                            sqlState,
                            0,
                            5,
                            StandardCharsets.US_ASCII
                    );

            int messageLength =
                    textLength.getValue();

            if (messageLength < 0) {
                messageLength = 0;
            }

            if (messageLength > message.length) {
                messageLength = message.length;
            }

            String msg =
                    new String(
                            message,
                            0,
                            messageLength,
                            StandardCharsets.ISO_8859_1
                    );

            result.append(
                    "SQLSTATE = "
            ).append(state)
             .append("\nNative error = ")
             .append(nativeError.getValue())
             .append("\nMessage = ")
             .append(msg)
             .append("\n");

            recNumber++;
        }

        if (result.length() == 0) {
            return "Aucun diagnostic ODBC disponible.";
        }

        return result.toString();
    }

    /*
     * Exécute un SELECT.
     */
    public OdbcResultSet executeQuery() {

        short rc =
                ODBC.INSTANCE.SQLExecute(stmt);

        if (rc != ODBC.SQL_SUCCESS &&
            rc != ODBC.SQL_SUCCESS_WITH_INFO) {

            String diagnostic =
                    getDiagnostic();

            throw new RuntimeException(
                    "Erreur SQLExecute. RC = "
                    + rc
                    + "\n"
                    + diagnostic
            );
        }

        return new OdbcResultSet(stmt);
    }

    /*
     * Ferme le PreparedStatement.
     */
    public void close() {

        if (stmt != null) {

            ODBC.INSTANCE.SQLFreeHandle(
                    ODBC.SQL_HANDLE_STMT,
                    stmt
            );
        }

        values = new Memory[0];
        lengths = new LongByReference[0];
    }
}