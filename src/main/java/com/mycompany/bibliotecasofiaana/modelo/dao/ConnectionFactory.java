/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bibliotecasofiaana.modelo.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author 16387412633
 */
public class ConnectionFactory {
    private static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";

    private static String env(String chave, String valorPadrao) {
        String valor = System.getenv(chave);
        return (valor == null || valor.isBlank()) ? valorPadrao : valor;
    }

    // No Render, defina essas variáveis de ambiente no painel do serviço.
    // Localmente, mantém os valores originais (localhost/root/1234).
    private static final String DB_HOST = env("DB_HOST", "localhost");
    private static final String DB_PORT = env("DB_PORT", "3306");
    private static final String DB_NAME = env("DB_NAME", "bliblioteca_infog_sofiaeana");
    private static final String DB_USER = env("DB_USER", "root");
    private static final String DB_PASSWORD = env("DB_PASSWORD", "1234");

    private static final String DB_URL = "jdbc:mysql://" + DB_HOST + ":" + DB_PORT + "/" + DB_NAME
            + "?useSSL=false&zeroDateTimeBehavior=CONVERT_TO_NULL";
    
    
    private static ConnectionFactory instance;
    
    
    private ConnectionFactory(){
        try{
            Class.forName(DB_DRIVER);
        }catch(ClassNotFoundException ex){
            throw new RuntimeException("Driver do banco de dados não encontrado.", ex);
        }
    }
    
    
    public static ConnectionFactory getInstance(){
        if(instance==null){
            instance = new ConnectionFactory();
        }
        return instance;
    }
    
    public Connection getConnection() throws SQLException{
        return DriverManager.getConnection(DB_URL,DB_USER,DB_PASSWORD);
    }
    
    public PreparedStatement getPreparedStatement(String sql) throws SQLException{
        Connection con = getConnection();
        return con.prepareStatement(sql, 1);
    }
}