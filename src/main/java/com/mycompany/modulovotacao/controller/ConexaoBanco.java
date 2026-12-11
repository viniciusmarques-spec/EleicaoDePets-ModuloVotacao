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
    private String url;
    private String user;
    private String password;
    public Connection conecta() throws SQLException{
        Connection conn  = DriverManager.getConnection(url, user, password);
        return conn;
    }
    
    public void desconecta(Connection conn) throws SQLException{
        conn.close();
    }
}
