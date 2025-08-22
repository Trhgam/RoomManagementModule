
package util;

import java.util.Scanner;


public interface Acceptable {
    public static Scanner sc = new Scanner(System.in);
    public static final String VIETTEL_VALID_PHONE = "^03[0-9]{8}$";
    public static final String MOBI_VALID_PHONE = "^09[0-9]{8}$";
    public static final String VINA_VALID_PHONE = "^07[0-9]{8}$";
//    public static final String GMAIL_EMAIL = "^[a-zA-Z0-9._%+-]+@gmail\\.com$";
//    public static final String YAHOO_EMAIL = "^[a-zA-Z0-9._%+-]+@yahoo\\.com$";
//    public static final String HOTMAIL_EMAIL = "^[a-zA-Z0-9._%+-]+@hotmail\\.com$";
//    public static final String OUT_LOOK_EMAIL = "^[a-zA-Z0-9._%+-]+@outlook\\.com$";
//    public static final String ICLOUD_EMAIL = "^[a-zA-Z0-9._%+-]+@icloud\\.com$";
    
}
