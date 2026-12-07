package com.rsgp.fp.dam.ad.ejercicio03;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ProveedorConexion {

    public static Connection getConnection() throws SQLException {
        String URL = "jdbc:postgresql://sneaky-duke-37160.j77.aws-eu-west-2.cockroachlabs.cloud:26257/defaultdb?sslmode=require";
        String user = "user";
        String password = System.getenv("DB_PASSWORD");
        return DriverManager.getConnection(URL, user, password);
    }
}
