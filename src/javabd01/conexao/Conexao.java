/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package javabd01.conexao;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe criada para ...
 * @author Pedro Pereira Guaita
 * @since Classe criada em 00/00/2025
 */
public class Conexao {
    public Connection getConexao(){
        try{
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/bdaula01?useTimezone=true&serverTimezone=UTC", "root",
            "Scoobyguaita2010");
            System.out.println("Conexão realizada com sucesso!");
            return conn;
        }
        catch(SQLException e){
            System.out.println("Erro ao conectar no BD" + e.getMessage());
            return null;
        }
    }
}//fim da classe
