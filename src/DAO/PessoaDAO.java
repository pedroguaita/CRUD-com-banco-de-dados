package DAO;

import beans.Pessoa;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javabd01.conexao.Conexao;
import java.sql.ResultSet;
import java.util.logging.Level;
import java.util.logging.Logger;

public class PessoaDAO {
    private final Conexao conexao;
    private final Connection conn;

    public PessoaDAO() {
        this.conexao = new Conexao();
        this.conn = this.conexao.getConexao();
    }
     
    
    
    
    public void inserir(Pessoa pessoa) {
        String sql = "INSERT INTO pessoa (nome, sexo, idioma) VALUES (?, ?, ?)";

        try (PreparedStatement stmt = this.conn.prepareStatement(sql)) {
            stmt.setString(1, pessoa.getNome());
            stmt.setString(2, pessoa.getSexo());
            stmt.setString(3, pessoa.getIdioma());

            stmt.executeUpdate();
            System.out.println("Pessoa inserida com sucesso!");
        } catch (SQLException ex) {
            System.out.println("Erro ao inserir pessoa: " + ex.getMessage());
        }
    }
    
    public void editar(Pessoa pessoa){
        try{
            String sql = "UPDATE pessoa set nome=?, sexo=?, idioma=? WHERE id =?";
            
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, pessoa.getNome());
            stmt.setString(2, pessoa.getSexo());
            stmt.setString(3, pessoa.getIdioma());
            stmt.setInt(4, pessoa.getId());
            stmt.execute();
        } 
        catch (SQLException ex){
            System.out.println("Erro ao atualizar pessoa: " + ex.getMessage());
        }
    }
    
    public void excluir(int id){
        try{
            String sql = "DELETE FROM pessoa WHERE id =?";
            
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.execute();
        }
        catch(SQLException ex){
            System.out.println("Erro ao excluir pessoa: " + ex.getMessage());
        }
    }
    
    public Pessoa getPessoa(int id){
        String sql = "SELECT * FROM pessoa WHERE id = ?";
        try{
            PreparedStatement stmt = conn.prepareStatement(sql, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            //1° parâmetro é o SQL - 2° é o tipo do ResultSet -> ResultSet Scroll, ou seja, o cursor se move para a frente ou para trás
            //este tipo é sensível às alterações feitas no banco de dados, ou seja, as modificações feitas no BD são refletidas no ResultSet.
            //3° é sobre parâmetros de concorrência - pode ser "read only" ou atualizável
            
            stmt.setInt(1,id);
            ResultSet rs = stmt.executeQuery(); //obtem o retorno da consulta e armazena no ResultSet
            Pessoa p = new Pessoa(); //Preparo um objeto que vou armazenar a consulta
            //Primeiramente, vamos posicionar o retorno  da consulta (ResultSet) na primeira posição da consulta
            //Em alguns casos, a consulta terá mais de um resultado de retorno
            rs.first();
            p.setId(id);
            p.setNome(rs.getString("nome"));
            p.setSexo(rs.getString("sexo"));
            p.setIdioma(rs.getString("Idioma"));
            return p;
        }
        catch(SQLException ex){
            System.out.println("Erro ao consultar pessoa: " + ex.getLocalizedMessage());
        }
        return null;
    }
}
