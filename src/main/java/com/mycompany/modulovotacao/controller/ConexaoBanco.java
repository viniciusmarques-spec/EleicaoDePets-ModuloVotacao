/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.modulovotacao.controller;
import java.sql.*;
/**
 *
 * @author vinicius
 */
public class ConexaoBanco {
    private final String url = "jdbc:mysql://localhost:3306/mydb";
    private final String user = "root";
    private final String password = "change-me";
    public Connection conecta() throws SQLException{
        Connection conn  = DriverManager.getConnection(url, user, password);
        return conn;
    }
    
    public void desconecta(Connection conn) throws SQLException{
        conn.close();
    }
}
