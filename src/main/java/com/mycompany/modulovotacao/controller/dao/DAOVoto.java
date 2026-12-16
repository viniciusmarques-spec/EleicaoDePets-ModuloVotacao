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
        LocalDateTime agora = LocalDateTime.now();
        String SQLstring = "INSERT INTO voto (data_hora, eleicao_ideleicao,"
                +"eleitor_ideleitor, candidator_idcandidato) VALUES (?,?,?,?)";
        Connection con = null;
        try{
           con = new ConexaoBanco().conecta();
           PreparedStatement ps = con.prepareStatement(SQLstring, Statement.RETURN_GENERATED_KEYS);
           ps.setObject(1, agora);
           ps.setInt(2, voto.getIdEleicao());
           ps.setInt(3, voto.getIdEleitor());
           ps.setInt(4, voto.getIdCandidato());
           ps.executeUpdate();
           ResultSet rs = ps.getGeneratedKeys();
           new ConexaoBanco().desconecta(con);
           return rs.getInt("id_voto");
        } catch (SQLException e){
            throw new SQLException("Erro ao registrar o voto");
        }
    }
    
    public boolean consultarVotoPorEleitor(DTOEleitor eleitor) throws SQLException{
        int ideleitor = eleitor.idEleitor;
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
