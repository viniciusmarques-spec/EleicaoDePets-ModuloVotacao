/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.modulovotacao.controller;
import com.mycompany.modulovotacao.controller.dao.DAOEleitor;
import com.mycompany.modulovotacao.controller.dao.DAOEleicao;
import java.util.ArrayList;
import com.mycompany.modulovotacao.controller.dao.DAOCandidato;
import com.mycompany.modulovotacao.controller.dao.DAOVoto;
import com.mycompany.modulovotacao.controller.dto.DTOCandidato;
import com.mycompany.modulovotacao.controller.dto.DTOEleitor;
import com.mycompany.modulovotacao.controller.dto.DTOVoto;
import com.mycompany.modulovotacao.model.Candidato;
import com.mycompany.modulovotacao.model.Eleicao;
import com.mycompany.modulovotacao.model.Eleitor;
import com.mycompany.modulovotacao.model.Voto;
import java.sql.SQLException;
import java.time.LocalDateTime;
/**
 *
 * @author vinicius
 */
public class ControladorVotacao {
    private static int idEleicaoAtual;
    public static void init() throws SQLException{
        DAOEleicao daoEleicao = new DAOEleicao();
        idEleicaoAtual = daoEleicao.consultarSituacao().getIdEleicao();
    }
    
    public DTOEleitor identificarEleitor(String matricula, String senha) throws SQLException, Exception{
        if(matricula.isBlank() || senha.isBlank()){
            throw new Exception("Informe a sua matrícula e senha");
        }
        
        DAOEleitor daoEleitor = new DAOEleitor();
        DAOEleicao daoEleicao = new DAOEleicao();
        Eleicao eleicao = daoEleicao.consultarSituacao();
        if(eleicao == null){
            throw new Exception("Nenhuma eleição está disponível");
        }
        Eleitor eleitor = daoEleitor.buscarPorMatricula(matricula);
        if(eleitor == null){
            throw new Exception("Dados inválidos");
        }
        boolean jaVotou = daoEleitor.verificarSeJaVotou(eleitor.getIdEleitor());
        if(jaVotou){
            throw new Exception("Esse eleitor já votou anteriormente");
        }
        if( !senha.equals(eleitor.getSenha())){
            throw new Exception("Senha incorreta");
        }
        return new DTOEleitor(eleitor);
    }
    
    public ArrayList<DTOCandidato> listarCandidatos() throws SQLException{
        DAOCandidato daoCandidato = new DAOCandidato();
        ArrayList<DTOCandidato> dtoCandidatos =  new ArrayList<>();
        ArrayList<Candidato> listaCandidatos = daoCandidato.listarCandidatos(idEleicaoAtual);
        for(Candidato candidato : listaCandidatos){
            dtoCandidatos.add(new DTOCandidato(candidato));
        }
        return dtoCandidatos;
    }
    
    //desconsidere
    //public void selecionarCandidato(int idCandidato){
        
    //}
    
    public DTOVoto confirmarVoto(int idEleitor, int idCandidato) throws  SQLException{
        DAOCandidato daoCandidato = new DAOCandidato();
        DAOEleicao daoEleicao = new DAOEleicao();
        Candidato candidatoSelecionado = daoCandidato.buscarPorId(idCandidato);
        Eleicao eleicao = daoEleicao.consultarSituacao();
        int idEleicao = eleicao.getIdEleicao();
        return registrarVoto(new Voto(
                idCandidato, 
                idEleitor,
                idEleicao, 
                LocalDateTime.now()
        ));
    }
    
    public DTOVoto registrarVoto(Voto voto) throws SQLException{
        DAOVoto daoVoto = new DAOVoto();
        DAOEleitor daoEleitor = new DAOEleitor();
        daoVoto.registrarVoto(voto);
        daoEleitor.atualizarSituacaoVoto(voto.getIdEleitor());
        return new DTOVoto(voto);
    }
}
