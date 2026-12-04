package org.example;

import org.example.singleton.DbConnection;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args){


                DbConnection db1 = DbConnection.getInstance("admin", "1234");
                DbConnection db2 = DbConnection.getInstance("root", "5678");

                System.out.println(db1 == db2);        // true
                System.out.println(db1.getUserName()); // admin
                System.out.println(db2.getUserName()); // admin
    }
}