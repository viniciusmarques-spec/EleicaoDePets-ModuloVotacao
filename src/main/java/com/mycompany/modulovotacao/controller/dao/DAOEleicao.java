/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.modulovotacao.controller.dao;
import com.mycompany.modulovotacao.controller.ConexaoBanco;
import com.mycompany.modulovotacao.controller.ConexaoBanco;
import com.mycompany.modulovotacao.model.Eleicao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;

/**
 *
 * @author vinicius
 */
public class DAOEleicao {
    public Eleicao consultarSituacao() throws SQLException{
        Eleicao eleicao = null;
        String SQLstring = "SELECT * from eleicao";
        Connection con = null;
        try{
           con = new ConexaoBanco().conecta();
           PreparedStatement ps = con.prepareStatement(SQLstring);
           ResultSet rs = ps.executeQuery();
           /*
           while(rs.next()){
               eleicao = new DTOEleicao(
                    rs.getInt("ideleicao"),
                    rs.getObject("data_abertura", LocalDateTime.class),
                    rs.getObject("dataencerramento", LocalDateTime.class),
                    //rs.getString("titulo"),
                    rs.getString("situacao")
               );
           }
           */
           rs.next();
           eleicao = new Eleicao(
                rs.getInt("ideleicao"),
                rs.getObject("data_abertura", LocalDateTime.class),
                rs.getObject("dataencerramento", LocalDateTime.class),
                rs.getString("situacao")
           );
           new ConexaoBanco().desconecta(con);
           return eleicao;
        } catch (SQLException e){         
            System.out.println(e.getMessage());
            throw new SQLException("Erro no DAOELEICAO");
        }
    }
    
    /*
    public boolean verificarSeEstaAberta(DTOEleicao el) throws SQLException{
        int idEleicao = el.getIdEleicao();
        DTOEleicao eleicao = null;
        String SQLstring = "SELECT * from eleicao WHERE ideleicao = ?";
        Connection con = null;
        try{
           con = new ConexaoBanco().conecta();
           PreparedStatement ps = con.prepareStatement(SQLstring);
           ps.setInt(1, idEleicao);
           ResultSet rs = ps.executeQuery();
           while(rs.next()){
               eleicao = new DTOEleicao(
                    rs.getInt("ideleicao"),
                    rs.getObject("data_abertura", LocalDateTime.class),
                    rs.getObject("dataencerramento", LocalDateTime.class),
                    //rs.getString("titulo"),
                    rs.getString("situacao")
               );
           }
           
           new ConexaoBanco().desconecta(con);
           return eleicao.estaAberta();
        } catch (SQLException e){
            throw new SQLException("Erro no DAOCANDIDATO");
        }
    }
    */
}
