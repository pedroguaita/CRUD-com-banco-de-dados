/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package DAO;

import beans.Professor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javabd01.conexao.Conexao;

/**
 * Classe criada para ...
 * @author Pedro Pereira Guaita
 * @since Classe criada em 00/00/2025
 */
public class ProfessorDAO {
    private final Conexao conexao;
    private final Connection conn;
    
    public ProfessorDAO(){
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }
    
     public void inserirProfessor(Professor professores) {
        String sql = "INSERT INTO professores (nome, idade, disciplina) VALUES (?, ?, ?)";

        try (PreparedStatement stmt = this.conn.prepareStatement(sql)) {
            stmt.setString(1, professores.getNome());
            stmt.setInt(2, professores.getIdade());
            stmt.setString(3, professores.getDisciplina());

            stmt.executeUpdate();
            System.out.println("Professor inserido com sucesso!");
        } catch (SQLException ex) {
            System.out.println("Erro ao inserir professor: " + ex.getMessage());
        }
    }
}//fim da classe
