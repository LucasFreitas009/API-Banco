package main.java.controller;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

import com.sun.net.httpserver.HttpServer;

import main.java.dao.UserDAO;
import main.java.model.User;

public class Controller{

    public static void start() {
        try {
            HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
            
            server.createContext("/users", exchange -> {
                String path = exchange.getRequestURI().getPath();
            
                String[] parametro = path.split("/");

                User user = UserDAO.getUsers(Integer.parseInt(parametro[2])); 
              
                byte[] dados = user.toString().getBytes(); 

                exchange.getResponseHeaders().add("Content-Type", "application/json");
                exchange.sendResponseHeaders(200, dados.length);

                OutputStream writer = exchange.getResponseBody();
                writer.write(dados);
                writer.close();
            });

            server.start();
            System.out.println("Servidor ouvindo na porta 8080...");
            System.out.println("http://localhost:8080/users/1");
        
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }
}