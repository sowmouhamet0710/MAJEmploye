package odbc;
 

import java.nio.charset.StandardCharsets;

import com.sun.jna.Memory;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.IntByReference;

public class OdbcPreparedStatement {

    private final OdbcConnection connection;

    private final Pointer stmt;

    private Memory[] values =
        new Memory[50];

    private IntByReference[] lengths =
        new IntByReference[50];

    public OdbcPreparedStatement(
            OdbcConnection connection,
            Pointer stmt,
            String sql) {

        this.connection = connection;
        this.stmt = stmt;
    }

    public void setString(
            int index,
            String value) {

        byte[] bytes =
            (value + "\0")
                .getBytes(
                    StandardCharsets.ISO_8859_1);

        Memory mem =
            new Memory(bytes.length);

        mem.write(
            0,
            bytes,
            0,
            bytes.length);

        values[index] = mem;

        lengths[index] =
            new IntByReference(
                value.length());

        short rc =
            ODBC.INSTANCE.SQLBindParameter(
                stmt,
                (short) index,
                ODBC.SQL_PARAM_INPUT,
                ODBC.SQL_C_CHAR,
                ODBC.SQL_VARCHAR,
                value.length(),
                (short) 0,
                mem,
                bytes.length,
                lengths[index]
            );

        if (rc != ODBC.SQL_SUCCESS &&
            rc != ODBC.SQL_SUCCESS_WITH_INFO) {

            throw new RuntimeException(
                "Erreur SQLBindParameter");
        }
    }

    public int executeUpdate() {

        short rc =
            ODBC.INSTANCE.SQLExecute(
                stmt);

        if (rc != ODBC.SQL_SUCCESS &&
            rc != ODBC.SQL_SUCCESS_WITH_INFO) {

            throw new RuntimeException(
                "Erreur SQLExecute");
        }

        IntByReference rows =
            new IntByReference();

        ODBC.INSTANCE.SQLRowCount(
            stmt,
            rows);

        return rows.getValue();
    }

    public OdbcResultSet executeQuery() {

        short rc =
            ODBC.INSTANCE.SQLExecute(
                stmt);

        if (rc != ODBC.SQL_SUCCESS &&
            rc != ODBC.SQL_SUCCESS_WITH_INFO) {

            throw new RuntimeException(
                "Erreur SQLExecute");
        }

        return new OdbcResultSet(stmt);
    }

    public void close() {

        ODBC.INSTANCE.SQLFreeHandle(
            ODBC.SQL_HANDLE_STMT,
            stmt);
    }
}