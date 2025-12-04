package com.jspiders.java;

import java.util.Scanner;

public class HQLDemo3 {
    public static void login()
    {
        Scanner s1 = new Scanner(System.in);
        System.out.println("Enter mob:");
        String mob =s1.next();
        System.out.println("Enter pass:");
        String pass =s1.next();
        String findbyMobAndpass="FROM Users us WHERE us.mob=:mob and us.pass=:pass";
        Session session = Sessionfactory.openSession();
        Query<Users> Query = Session.CreateQuery(findbyMobAndpass,Users.class);
        Query.setParameter("mob",mob);
        Query.setParameter("pass",pass);
        Users users = Query.UniqueResult();
        if(users!=null)
        {
            System.out.println("Login successful");
        }





    }
}
