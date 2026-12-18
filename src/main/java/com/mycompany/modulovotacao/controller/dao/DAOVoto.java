/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.modulovotacao.controller.dao;

import com.mycompany.modulovotacao.controller.ConexaoBanco;
import com.mycompany.modulovotacao.controller.dto.DTOCandidato;
import com.mycompany.modulovotacao.model.Eleicao;
import com.mycompany.modulovotacao.controller.dto.DTOEleitor;
import com.mycompany.modulovotacao.controller.dto.DTOVoto;
import com.mycompany.modulovotacao.model.Voto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;

/**
 *
 * @author vinicius
 */
public class DAOVoto {
    public long registrarVoto(Voto voto)
                                throws SQLException{
        int idVoto = -1;
        int idEleitorEleicao = -1;
        int idCandidatoEleicao = -1;
        LocalDateTime agora = LocalDateTime.now();
        
        String getIdEleitorEleicao = "SELECT ideleitor_eleicao FROM eleitor_eleicao"
                + " WHERE fk_ideleitores = ? AND fk_ideleicao = ?";
        String getIdCandidatoEleicao = "SELECT idcandidato_eleicao FROM candidato_eleicao"
                + " WHERE fk_idcandidatopet = ? AND fk_ideleicao = ?";
        String SQLstring = "INSERT INTO voto (data_votacao, fk_idcandidato_eleicao, "
                 + " fk_ideleitor_eleicao) VALUES (?,?,?)";

        Connection con = null;
        try{
           con = new ConexaoBanco().conecta();
           PreparedStatement ps1 = con.prepareStatement(getIdEleitorEleicao);
           PreparedStatement ps2 = con.prepareStatement(getIdCandidatoEleicao);
           PreparedStatement ps3 = con.prepareStatement(SQLstring, Statement.RETURN_GENERATED_KEYS);
           ps1.setInt(1, voto.getIdEleitor());
           ps1.setInt(2, voto.getIdEleicao());
           ps2.setInt(1, voto.getIdCandidato());
           ps2.setInt(2, voto.getIdEleicao());
           
           ResultSet rs = ps1.executeQuery();
           if(rs.next()){
               idEleitorEleicao = rs.getInt("ideleitor_eleicao");
           }
           rs = ps2.executeQuery();
           if(rs.next()){
               idCandidatoEleicao = rs.getInt("idcandidato_eleicao");
           }
           
           ps3.setObject(1, agora);
           ps3.setInt(2, idCandidatoEleicao);
           ps3.setInt(3, idEleitorEleicao);
           ps3.executeUpdate();
           rs = ps3.getGeneratedKeys();
           if(rs.next()){
                idVoto = rs.getInt(1);
           }
           new ConexaoBanco().desconecta(con);
           return idVoto;
        } catch (SQLException e){
            throw new SQLException("Erro no DAOVOTO");
        }
    }
    
    public Voto consultarVotoPorEleitor(DTOEleitor eleitor) throws SQLException{
        Voto votoRetornado = null;
        int idEleitor = eleitor.idEleitor;
        int idEleitorEleicao = -1;
        String SQLstring1 = "SELECT * FROM eleitor_eleicao WHERE fk_ideleitores = ?";
        String SQLstring2 = "SELECT * FROM voto WHERE fk_ideleitor_eleicao = ?";
        Connection con = null;
        try{
            con = new ConexaoBanco().conecta();
            PreparedStatement ps1 = con.prepareStatement(SQLstring1);
            PreparedStatement ps2 = con.prepareStatement(SQLstring2);
            ps1.setInt(1, idEleitorEleicao);
            ResultSet rs = ps1.executeQuery();
            if(rs.next()){
                idEleitorEleicao = rs.getInt("ideleitor_eleicao");
            }
            ps2.setInt(1, idEleitorEleicao);
            rs = ps2.executeQuery();
            if(rs.next()){
                votoRetornado = new Voto(
                        rs.getInt("idvoto"),
                        rs.getInt("fk_idcandidato_eleicao"),
                        rs.getInt("fk_ideleitor_eleicao"),
                        rs.getObject("data_votacao", LocalDateTime.class)
                );
            }
            new ConexaoBanco().desconecta(con);
            return votoRetornado;
        }catch(SQLException e){
            new SQLException("erro ao consultar voto");
        }
        return votoRetornado;
    }
}
