package security;

import java.util.Properties;

public class Decriptage {
	
	  public static String getressourceBuddlecripteCast(Properties param, String key) {
	        return param.getProperty(key).trim().substring(1);
	    }
    public static String getressourceBuddleCast(Properties param,String key) {
        return param.getProperty(key).trim();
    }
}