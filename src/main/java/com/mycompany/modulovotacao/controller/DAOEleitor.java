/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.modulovotacao.controller;
import com.mycompany.modulovotacao.controller.ConexaoBanco;
import com.mycompany.modulovotacao.model.DTOEleitor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
/**
 *
 * @author vinicius
 */
public class DAOEleitor {
    public DTOEleitor buscarPorMatricula(String matricula) throws SQLException{
        DTOEleitor eleitorBuscado = null;
        String SQLstring = "SELECT * from eleitor WHERE matricula = ?";
        Connection con = null;
        try{
           con = new ConexaoBanco().conecta();
           PreparedStatement ps = con.prepareStatement(SQLstring);
           ps.setString(1, matricula);
           ResultSet rs = ps.executeQuery();
           while(rs.next()){
               eleitorBuscado = new DTOEleitor(
                    rs.getInt("ideleitor"),
                    rs.getString("matricula"),
                    //rs.getString("nome")
                    rs.getString("senha"),
                    //rs.getString("curso"),
                    //rs.getString("descricao"),
                    //rs.getString("foto"),
                    rs.getBoolean("apto")
                    //rs.getInt("eleicao_ideleicao")
               );
           }
           new ConexaoBanco().desconecta(con);
           return eleitorBuscado;
        } catch (SQLException e){
            throw new SQLException("Erro no DAOCANDIDATO");
        }
    }   
    
    public boolean validarCredenciais(String matricula, String senha) throws SQLException, IllegalArgumentException{
        DTOEleitor eleitorDB = buscarPorMatricula(matricula);
        if(eleitorDB == null){
            throw new IllegalArgumentException("Matricula não existe");
        }
        return eleitorDB.getSenha().equals(senha);
    }
    
    public boolean verificarSeJaVotou(String matricula) throws SQLException, IllegalArgumentException{
        DTOEleitor eleitorDB = buscarPorMatricula(matricula);
        if(eleitorDB == null){
            throw new IllegalArgumentException("Matricula não existe");
        }
        return eleitorDB.isJaVotou();
    }
    
}
