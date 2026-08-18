package odbc;

import com.sun.jna.Pointer;
import com.sun.jna.ptr.*;

public class OdbcResultSet {

    private final Pointer stmt;
    private int columnCount;

    public OdbcResultSet(Pointer stmt) {

        this.stmt = stmt;

        ShortByReference cols =
                new ShortByReference();

        ODBC.INSTANCE.SQLNumResultCols(
                stmt,
                cols);

        this.columnCount = cols.getValue();
    }

    public boolean next() {

        short rc =
                ODBC.INSTANCE.SQLFetch(stmt);

        if (rc == ODBC.SQL_NO_DATA) {
            return false;
        }

        return rc == ODBC.SQL_SUCCESS
                || rc == ODBC.SQL_SUCCESS_WITH_INFO;
    }

    public String getString(int col) {

        byte[] buffer = new byte[4096];

        IntByReference len =
                new IntByReference();

        short rc =
                ODBC.INSTANCE.SQLGetData(
                        stmt,
                        (short) col,
                        ODBC.SQL_C_CHAR,
                        buffer,
                        buffer.length,
                        len);

        if (rc == ODBC.SQL_NO_DATA) {
            return null;
        }

        return new String(buffer).trim();
    }

    public int getColumnCount() {
        return columnCount;
    }

    public String getColumnName(int col) {

        byte[] name = new byte[256];

        ShortByReference nameLen =
                new ShortByReference();

        ShortByReference dataType =
                new ShortByReference();

        IntByReference size =
                new IntByReference();

        ShortByReference dec =
                new ShortByReference();

        ShortByReference nul =
                new ShortByReference();

        ODBC.INSTANCE.SQLDescribeCol(
                stmt,
                (short) col,
                name,
                (short) name.length,
                nameLen,
                dataType,
                size,
                dec,
                nul);

        return new String(name).trim();
    }

    public void close() {

        ODBC.INSTANCE.SQLFreeHandle(
                ODBC.SQL_HANDLE_STMT,
                stmt);
    }
}