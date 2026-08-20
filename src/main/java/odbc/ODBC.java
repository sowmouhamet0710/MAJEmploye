package odbc;

import com.sun.jna.*;
import com.sun.jna.ptr.LongByReference;
import com.sun.jna.ptr.PointerByReference;
import com.sun.jna.*;
import com.sun.jna.ptr.PointerByReference;
import com.sun.jna.*;
import com.sun.jna.ptr.*;
import com.sun.jna.*;
import com.sun.jna.ptr.*;

public interface ODBC extends Library {

    ODBC INSTANCE = Native.load("odbc32", ODBC.class);

    short SQL_SUCCESS = 0;
    short SQL_SUCCESS_WITH_INFO = 1;
    short SQL_NO_DATA = 100;

    short SQL_HANDLE_ENV = 1;
    short SQL_HANDLE_DBC = 2;
    short SQL_HANDLE_STMT = 3;

    short SQL_CHAR = 1;

    int SQL_ATTR_ODBC_VERSION = 200;
    int SQL_OV_ODBC3 = 3;

    short SQL_C_CHAR = 1;
    int SQL_NULL_DATA = -1;

    short SQL_PARAM_INPUT = 1;
    short SQL_VARCHAR = 12;
    // Pour transaction
    int SQL_ATTR_AUTOCOMMIT = 102;
    int SQL_AUTOCOMMIT_ON = 1;
    int SQL_AUTOCOMMIT_OFF = 0;
    short SQL_COMMIT = 0;
    short SQL_ROLLBACK = 1;
    
    short SQLAllocHandle(
            short handleType,
            Pointer inputHandle,
            PointerByReference outputHandle);

    short SQLFreeHandle(
            short handleType,
            Pointer handle);

    short SQLSetEnvAttr(
            Pointer env,
            int attribute,
            Pointer value,
            int length);

    short SQLConnect(
            Pointer hdbc,
            String dsn,
            short dsnLength,
            String uid,
            short uidLength,
            String pwd,
            short pwdLength);

    short SQLDisconnect(Pointer hdbc);

    short SQLExecDirect(
            Pointer stmt,
            String sql,
            int sqlLength);

    short SQLRowCount(
    	    Pointer stmt,
    	    LongByReference rowCount);

    short SQLFetch(Pointer stmt);

    short SQLNumResultCols(
            Pointer stmt,
            ShortByReference count);

    short SQLDescribeCol(
    	    Pointer stmt,
    	    short columnNumber,
    	    byte[] columnName,
    	    short bufferLength,
    	    ShortByReference nameLength,
    	    ShortByReference dataType,
    	    LongByReference columnSize,
    	    ShortByReference decimalDigits,
    	    ShortByReference nullable);

    short SQLGetData(
            Pointer stmt,
            short columnNumber,
            short targetType,
            byte[] targetValue,
            int bufferLength,
            IntByReference strlen);

    short SQLGetDiagRec(
            short handleType,
            Pointer handle,
            short recNumber,
            byte[] sqlState,
            IntByReference nativeError,
            byte[] messageText,
            short bufferLength,
            ShortByReference textLength);
    
    short SQLPrepare(
            Pointer stmt,
            String sql,
            int len);

    short SQLExecute(
            Pointer stmt);

    short SQLBindParameter(
            Pointer stmt,
            short paramNumber,
            short inputOutputType,
            short valueType,
            short parameterType,
            long columnSize,
            short decimalDigits,
            Pointer parameterValue,
            long bufferLength,
            LongByReference strLenOrInd);
    
    // Ajout de transaction
    short SQLEndTran(
            short handleType,
            Pointer handle,
            short completionType);

    short SQLSetConnectAttr(
            Pointer connectionHandle,
            int attribute,
            Pointer value,
            int stringLength);

} 
