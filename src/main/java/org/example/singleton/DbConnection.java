package org.example.singleton;

public class DbConnection {

    private static DbConnection instance;

    private String userName;
    private String password;

    private DbConnection(String userName, String password) {
        this.userName = userName;
        this.password = password;
    }

    public static DbConnection getInstance(String userName, String password) {
        if (instance == null) {
            instance = new DbConnection(userName, password);
        }
        return instance;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}