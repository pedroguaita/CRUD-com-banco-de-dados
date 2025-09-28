/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package DAO;

import beans.Aluno;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javabd01.conexao.Conexao;

/**
 * Classe criada para ...
 * @author Pedro Pereira Guaita
 * @since Classe criada em 00/00/2025
 */
public class AlunoDAO {
    private final Conexao conexao;
    private final Connection conn;

    public AlunoDAO() {
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }
    
    public void inserirAluno(Aluno aluno) {
        String sql = "INSERT INTO alunos (nome, idade, curso) VALUES (?, ?, ?)";

        try (PreparedStatement stmt = this.conn.prepareStatement(sql)) {
            stmt.setString(1, aluno.getNome());
            stmt.setInt(2, aluno.getIdade());
            stmt.setString(3, aluno.getCurso());

            stmt.executeUpdate();
            System.out.println("Aluno inserido com sucesso!");
        } catch (SQLException ex) {
            System.out.println("Erro ao inserir aluno: " + ex.getMessage());
        }
    }
    
    
}//fim da classe
