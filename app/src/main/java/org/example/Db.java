package org.example;

import java.sql.*;

public class Db{
    public static void main(String[] args){
        String url = "jdbc:postgresql://localhost:5432/xtart_tienda";
        String username = "postgres";
        String pass = System.getenv("DB_PASSWORD");
        String query = "select * from client c;";

        try(Connection con = DriverManager.getConnection(url, username, pass))
        {
            System.out.println("success");
        }
        catch (SQLException e)
        {
            System.out.println("faield: " + e.getMessage());
        }

    }
}
