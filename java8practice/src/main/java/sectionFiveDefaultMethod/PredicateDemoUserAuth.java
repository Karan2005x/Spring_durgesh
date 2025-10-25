package sectionFiveDefaultMethod;

import java.util.Scanner;
import java.util.function.Predicate;

    class User {
    String username,pwd;

    public User(String username, String pwd) {
        this.username = username;
        this.pwd = pwd;
    }
}

public class PredicateDemoUserAuth{
    public static void main(String[] args) {
        Predicate<User> preuser = u ->u.username.equals("durga")&&u.pwd.equals("java");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter username");
        String username = sc.next();
        System.out.println("Enter password");
        String pwd = sc.next();
        User user = new User(username,pwd);
        if (preuser.test(user)){
            System.out.println("Valid user and can avail services");
        }
        else{
            System.out.println("Invaid user you can not avail service");
        }
    }
}
