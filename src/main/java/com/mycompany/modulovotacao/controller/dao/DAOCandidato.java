/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.modulovotacao.controller.dao;
import com.mycompany.modulovotacao.controller.dto.DTOCandidato;
import com.mycompany.modulovotacao.controller.ConexaoBanco;
import com.mycompany.modulovotacao.controller.ConexaoBanco;
import com.mycompany.modulovotacao.model.Candidato;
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
    public ArrayList<Candidato> listarCandidatos() throws SQLException{
        ArrayList<Candidato> candidatos = new ArrayList<>();
        String SQLstring = "SELECT * from candidato";
        Connection con = null;
        try{
           con = new ConexaoBanco().conecta();
           PreparedStatement ps = con.prepareStatement(SQLstring);
           ResultSet rs = ps.executeQuery();
           while(rs.next()){
               Candidato candidato = new Candidato(
                rs.getInt("idcandidato"),
                rs.getString("nome_pet"),
                rs.getString("nome_responsavel"),
                //rs.getString("especie"),
                //rs.getString("descricao"),
                rs.getString("foto"),
                rs.getBoolean("habilitado")
                //rs.getInt("eleicao_ideleicao")
               );
               candidatos.add(candidato);
           }
           new ConexaoBanco().desconecta(con);
           return candidatos;
        } catch (SQLException e){
            throw new SQLException("Erro no DAOCANDIDATO");
        }
    }
    
    public Candidato buscarPorId(int idEleitor) throws SQLException{
        Candidato candidato = null;
        String SQLstring = "SELECT * from candidato WHERE idcandidato = ?";
        Connection con = null;
        try{
           con = new ConexaoBanco().conecta();
           PreparedStatement ps = con.prepareStatement(SQLstring);
           ps.setInt(1, idEleitor);
           ResultSet rs = ps.executeQuery();
           while(rs.next()){
               rs.getInt("idcandidato");
               rs.getString("nome_pet");
               rs.getString("nome_responsavel");
               rs.getString("especie");
               rs.getString("descricao");
               rs.getString("foto");
               rs.getBoolean("habilitado");
               rs.getInt("eleicao_ideleicao");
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
