package com.example.flashline;

public class checkMail{
    public static boolean isMail(String mail){
        boolean isMail= true;
        if(mail.contains("@") && mail.contains(".")) {
            int shtrudelLocation= mail.indexOf('@');
            int dotLocation= mail.indexOf('.');
            if(shtrudelLocation==0 || mail.lastIndexOf('@')==mail.length()-1 || dotLocation<shtrudelLocation || (shtrudelLocation+1)==dotLocation) {
                isMail=false;
            }// בודקת שיש שטרודל ונקודה, שהשטרודל לא בקצה המייל, שהנקודה אחרי השטרודל
        } else {
            isMail=false;
        }
        return isMail;
    }
}
