/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.modulovotacao.model;

/**
 *
 * @author vinicius
 */
public class Eleitor {
    private int idEleitor;
    private String matricula;
    private String senha;
    private String nome;
    private String curso;
    private boolean jaVotou;

    public Eleitor(int idEleitor, String matricula, String senha, String nome, String curso, boolean jaVotou) {
        this.idEleitor = idEleitor;
        this.matricula = matricula;
        this.nome = nome;
        this.curso = curso;
        this.senha = senha;
        this.jaVotou = jaVotou;
    }

    public int getIdEleitor() {
        return idEleitor;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    public String getCurso() {
        return curso;
    }

    public String getSenha() {
        return senha;
    }

    public boolean isJaVotou() {
        return jaVotou;
    }
}
