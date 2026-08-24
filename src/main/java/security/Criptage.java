package security;

import org.jasypt.util.text.BasicTextEncryptor;

public class Criptage {

    
    //css\Biometrie.borne Inf0.Bi0m24
    public static void main(String[] args) {
        String text = "4y01fGJlyOXux2f1vxKV/Fs1D4h6VgwyMKzNyDbgoGw=";
        System.out.println("Text      = " + text);

        BasicTextEncryptor bte = new BasicTextEncryptor();
        //bte.setPassword("'C', 'o', 'm', 'P', '@', 'G', 'n', 'I', 'E'CSS");
        bte.setPassword("C5S_DSi");

        //String encrypted = bte.encrypt(text);
        //System.out.println("Encrypted = " + encrypted);
        String original = bte.decrypt(text);
        //String original = bte.decrypt(encrypted);

        System.out.println("Original  = " + original);
    }

}