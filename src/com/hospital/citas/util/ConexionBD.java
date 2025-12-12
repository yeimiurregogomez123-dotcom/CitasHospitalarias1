package com.hospital.citas.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3306/citas_hospitalarias";
    private static final String USUARIO = "root";   // cámbialo si tu usuario es otro
    private static final String CLAVE = "Yeimi2704@";         // pon aquí tu contraseña de MySQL

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
}
