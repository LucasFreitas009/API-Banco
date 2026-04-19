package main.java.dao;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import main.java.connections.DBConnection;
import main.java.model.User;

public class UserDAO {
    private static Map<Integer, User> users = new HashMap<>();

    public static User getUsers(int id) {

        if(users.containsKey(id)) {
            return users.get(id);
        }

        try(
            Connection conn = DBConnection.connection();
            PreparedStatement statement = conn.prepareStatement("SELECT * FROM user WHERE id = ?");
        ){
            statement.setInt(1, id);

            ResultSet rs = statement.executeQuery();

            while(rs.next()) {
                int userId = rs.getInt("id");
                String userNome = rs.getString("nome");
                String userEndereco = rs.getString("endereco");
                String userEmail = rs.getString("email");

                users.put(userId, new User(userId, userNome, userEndereco, userEmail));
            }

        } catch(SQLException e){
            System.err.println("Erro ao tentar conexão com o banco de dados.");
        
        } catch(IOException e) {
            System.err.println("Erro ao tentar ler arquivo properties.");
        }

        return users.get(id);
    }
}