package org.example.test.program.karat;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PasswordCheck {

    private static final String PASSWORD_REGEX =
            "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[-+_!@#$%^&*.,?])(?=\\S+$).{8,}$";

    private static final Pattern pattern = Pattern.compile(PASSWORD_REGEX);

    public static void main(String[] args){

        PasswordCheck obj = new PasswordCheck();

        String str1 = "Pratiktest123";

        System.out.println(obj.checkPwd(str1));

    }

    public boolean checkPwd(String password){

        Matcher matcher = pattern.matcher(password);
        return matcher.matches();


    }

}
