/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bibliotecasofiaana.servico;

/**
 *
 * @author 16387412633
 */
public class WebConstante {
   // Contexto da aplicação definido pelo nome do WAR (bibliotecaSofiaAna -> /bibliotecaSofiaAna)
   // Os Servlets usam @WebServlet(WebConstante.BASE_PATH + "/LoginControlador"), etc.
   // Deixar vazio para que o padrão funcione: /LoginControlador, /EmprestimoControlador, etc.
   // O contexto /bibliotecaSofiaAna é prefixado automaticamente pelo GlassFish pelo nome do WAR.
   public static final String BASE_PATH = ""; 
}
