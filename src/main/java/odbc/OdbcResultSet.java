package odbc;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import com.sun.jna.Pointer;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.LongByReference;
import com.sun.jna.ptr.ShortByReference;

public class OdbcResultSet {

    private final Pointer stmt;
    private final int columnCount;

    public OdbcResultSet(Pointer stmt) {

        this.stmt = stmt;

        ShortByReference cols =
                new ShortByReference();

        short rc =
                ODBC.INSTANCE.SQLNumResultCols(
                        stmt,
                        cols
                );

        if (rc != ODBC.SQL_SUCCESS &&
            rc != ODBC.SQL_SUCCESS_WITH_INFO) {

            System.out.println(
                    "Erreur SQLNumResultCols. RC = " + rc
            );

            this.columnCount = 0;
            return;
        }

        this.columnCount = cols.getValue();
    }

    /*
     * Passe à la ligne suivante
     */
    public boolean next() {

        short rc =
                ODBC.INSTANCE.SQLFetch(stmt);

        if (rc == ODBC.SQL_NO_DATA) {
            return false;
        }

        if (rc == ODBC.SQL_SUCCESS ||
            rc == ODBC.SQL_SUCCESS_WITH_INFO) {

            return true;
        }

        System.out.println(
                "Erreur SQLFetch. RC = " + rc
        );

        return false;
    }

    /*
     * Récupération d'une colonne par son numéro
     */
    public String getString(int col) {

        byte[] buffer =
                new byte[4096];

        IntByReference len =
                new IntByReference();

        short rc =
                ODBC.INSTANCE.SQLGetData(
                        stmt,
                        (short) col,
                        ODBC.SQL_C_CHAR,
                        buffer,
                        buffer.length,
                        len
                );

        /*
         * Aucune donnée
         */
        if (rc == ODBC.SQL_NO_DATA) {
            return null;
        }

        /*
         * Erreur ODBC :
         * on affiche mais on ne bloque pas le programme.
         */
        if (rc != ODBC.SQL_SUCCESS &&
            rc != ODBC.SQL_SUCCESS_WITH_INFO) {

            System.out.println(
                    "Erreur SQLGetData colonne "
                    + col
                    + " RC = "
                    + rc
            );

            return null;
        }

        /*
         * La colonne contient SQL NULL.
         */
        if (len.getValue() == ODBC.SQL_NULL_DATA) {
            return null;
        }

        int length =
                len.getValue();

        if (length <= 0) {
            return "";
        }

        if (length > buffer.length) {
            length = buffer.length;
        }

        return new String(
                buffer,
                0,
                length,
                StandardCharsets.ISO_8859_1
        ).trim();
    }

    /*
     * Récupération d'une colonne par son nom
     */
    public String getString(String header) {

        if (header == null) {
            return null;
        }

        for (int i = 1; i <= columnCount; i++) {

            String columnName =
                    getColumnName(i);

            if (columnName != null &&
                columnName.equalsIgnoreCase(header)) {

                return getString(i);
            }
        }

        /*
         * On ne fait plus de throw.
         */
        System.out.println(
                "Colonne introuvable : " + header
        );

        return null;
    }

    public int getColumnCount() {
        return columnCount;
    }

    /*
     * Récupération d'une date
     */
    public Date getDate(int col) {

        String valeur =
                getString(col);

        if (valeur == null ||
            valeur.isEmpty()) {

            return null;
        }

        String[] formats = {
                "dd/MM/yyyy",
                "yyyy-MM-dd",
                "dd-MM-yyyy"
        };

        for (String format : formats) {

            try {

                java.text.SimpleDateFormat sdf =
                        new java.text.SimpleDateFormat(
                                format
                        );

                sdf.setLenient(false);

                return sdf.parse(valeur);

            } catch (java.text.ParseException e) {

                // On essaie le format suivant
            }
        }

        /*
         * Impossible de convertir la date.
         * On retourne null au lieu de bloquer.
         */
        System.out.println(
                "Date impossible à convertir : "
                + valeur
        );

        return null;
    }

    /*
     * Récupération du nom d'une colonne
     */
    public String getColumnName(int col) {

        byte[] name =
                new byte[256];

        ShortByReference nameLen =
                new ShortByReference();

        ShortByReference dataType =
                new ShortByReference();

        /*
         * IMPORTANT :
         * SQLDescribeCol utilise maintenant
         * LongByReference pour columnSize.
         */
        LongByReference columnSize =
                new LongByReference();

        ShortByReference decimalDigits =
                new ShortByReference();

        ShortByReference nullable =
                new ShortByReference();

        short rc =
                ODBC.INSTANCE.SQLDescribeCol(
                        stmt,
                        (short) col,
                        name,
                        (short) name.length,
                        nameLen,
                        dataType,
                        columnSize,
                        decimalDigits,
                        nullable
                );

        /*
         * On ne bloque plus le run.
         */
        if (rc != ODBC.SQL_SUCCESS &&
            rc != ODBC.SQL_SUCCESS_WITH_INFO) {

            System.out.println(
                    "Erreur SQLDescribeCol colonne "
                    + col
                    + " RC = "
                    + rc
            );

            return "";
        }

        int length =
                nameLen.getValue();

        if (length < 0) {
            length = 0;
        }

        if (length > name.length) {
            length = name.length;
        }

        return new String(
                name,
                0,
                length,
                StandardCharsets.ISO_8859_1
        ).trim();
    }

    /*
     * Fermeture du ResultSet
     */
    public void close() {

        if (stmt != null) {

            ODBC.INSTANCE.SQLFreeHandle(
                    ODBC.SQL_HANDLE_STMT,
                    stmt
            );
        }
    }
}