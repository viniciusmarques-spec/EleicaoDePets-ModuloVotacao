/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.modulovotacao.controller;

import com.mycompany.modulovotacao.model.DTOCandidato;
import com.mycompany.modulovotacao.model.DTOEleicao;
import com.mycompany.modulovotacao.model.DTOEleitor;
import com.mycompany.modulovotacao.model.DTOVoto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;

/**
 *
 * @author vinicius
 */
public class DAOVoto {
    public boolean registrarVoto(DTOEleitor eleitor, DTOCandidato candidato, DTOEleicao eleicao)
                                throws SQLException{
        LocalDateTime agora = LocalDateTime.now();
        int idEleicao = eleicao.getIdEleicao();
        int idEleitor = eleitor.getIdEleitor();
        int idCandidato = candidato.getIdCandidato();
        ArrayList<DTOCandidato> candidatos = new ArrayList<>();
        String SQLstring = "INSERT INTO voto (data_hora, eleicao_ideleicao,"
                +"eleitor_ideleitor, candidator_idcandidato) VALUES (?,?,?,?)";
        Connection con = null;
        try{
           con = new ConexaoBanco().conecta();
           PreparedStatement ps = con.prepareStatement(SQLstring);
           ps.setObject(1, agora);
           ps.setInt(2, idEleicao);
           ps.setInt(3, idEleitor);
           ps.setInt(4, idCandidato);
           boolean resultado = ps.execute();
           new ConexaoBanco().desconecta(con);
           return resultado;
        } catch (SQLException e){
            throw new SQLException("Erro ao registrar o voto");
        }
    }
    
    public boolean consultarVotoPorEleitor(DTOEleitor eleitor) throws SQLException{
        int ideleitor = eleitor.getIdEleitor();
        String SQLstring = "SELECT * FROM voto WHERE id_eleitor = ?";
        Connection con = null;
        try{
            con = new ConexaoBanco().conecta();
            PreparedStatement ps = con.prepareStatement(SQLstring);
            ps.setInt(1, ideleitor);
            ResultSet rs = ps.executeQuery();
            boolean isEmpty = rs.isLast();
            new ConexaoBanco().desconecta(con);
            return isEmpty;
        }catch(SQLException e){
            new SQLException("erro ao consultar voto");
        }
        return false;
    }
}
