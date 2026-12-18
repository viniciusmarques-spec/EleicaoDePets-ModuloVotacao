/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.modulovotacao.controller.dao;
import com.mycompany.modulovotacao.controller.dto.DTOCandidato;
import com.mycompany.modulovotacao.controller.ConexaoBanco;
import com.mycompany.modulovotacao.controller.ConexaoBanco;
import com.mycompany.modulovotacao.model.Candidato;
import com.mycompany.modulovotacao.model.Imagem;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
/**
 *
 * @author vinicius
 */
public class DAOCandidato {
    public ArrayList<Candidato> listarCandidatos(int idEleicao) throws SQLException{
        ArrayList<Candidato> candidatos = new ArrayList<>();
        String SQLstring = "SELECT c.* FROM candidatopet c" +
            " JOIN candidato_eleicao ce ON ce.fk_idcandidatopet = c.idcandidatopet" +
            " WHERE ce.fk_ideleicao = ?";
        Connection con = null;
        System.out.println("idEleicao = " + idEleicao);
        Imagem tempFotoCandidato = null;
        try{
           con = new ConexaoBanco().conecta();
           PreparedStatement ps = con.prepareStatement(SQLstring);
           ps.setInt(1,idEleicao);
           System.out.println("SQL: " + ps);
           ResultSet rs = ps.executeQuery();

           while(rs.next()){
               
               Candidato candidato = new Candidato(
                rs.getInt("idcandidatopet"),
                rs.getString("nome"),
                rs.getString("raca"),
                rs.getString("genero"),
                rs.getString("descricao"),
                new Imagem(rs.getObject("foto"))
               );
               candidatos.add(candidato);
           }
           new ConexaoBanco().desconecta(con);
           return candidatos;
        } catch (SQLException e){
            throw new SQLException("Erro no DAOCANDIDATO", e);
        }
    }
    
    public Candidato buscarPorId(int idEleitor) throws SQLException{
        Candidato candidato = null;
        String SQLstring = "SELECT * from candidatopet WHERE idcandidatopet = ?";
        Connection con = null;
        try{
           con = new ConexaoBanco().conecta();
           PreparedStatement ps = con.prepareStatement(SQLstring);
           ps.setInt(1, idEleitor);
           ResultSet rs = ps.executeQuery();
           while(rs.next()){
               candidato = new Candidato(
                    rs.getInt("idcandidatopet"),
                    rs.getString("nome"),
                    rs.getString("raca"),
                    rs.getString("genero"),
                    rs.getString("descricao"),
                    new Imagem(rs.getObject("foto"))
               );
           }
           new ConexaoBanco().desconecta(con);
           return candidato;
        } catch (SQLException e){
            throw new SQLException("Erro no DAOCANDIDATO");
        }
    }
    
    /*
    public boolean validarCandidato(int idEleitor) throws SQLException{
        DTOCandidato candidato = null;
        try{
           candidato = buscarPorId(idEleitor);
           return candidato.isAtivo();
        } catch (SQLException e){
            throw new SQLException("Erro no DAOCANDIDATO");
        }
    }
    */
}
