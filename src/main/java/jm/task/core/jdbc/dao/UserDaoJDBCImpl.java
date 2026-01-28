package jm.task.core.jdbc.dao;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.util.Util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserDaoJDBCImpl implements UserDao {
    public UserDaoJDBCImpl() {
    }

    public void createUsersTable() {
        String sql = """
                CREATE TABLE IF NOT EXISTS users (
                id BIGINT PRIMARY KEY AUTO_INCREMENT, 
                name VARCHAR(255),
                lastName VARCHAR(255),
                age INT)
            """;
        try(Connection con = Util.getConnection();
            PreparedStatement ps = con.prepareStatement(sql))
        {ps.executeUpdate();
            System.out.println("Таблица создана.");
        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void dropUsersTable() {
        String sql = "DROP TABLE IF EXISTS users";
        try(Connection con = Util.getConnection();
            PreparedStatement ps = con.prepareStatement(sql))
        {ps.executeUpdate();
            System.out.println("Таблица удалена.");
        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void saveUser(String name, String lastName, byte age) {
        String sql = "INSERT INTO users (name, lastName, age) VALUES (?, ?, ?)";

        try(Connection con = Util.getConnection();
            PreparedStatement ps = con.prepareStatement(sql))
        {
            ps.setString(1, name);
            ps.setString(2, lastName);
            ps.setInt(3, age);
            ps.executeUpdate();
            System.out.println("Пользователь - "+name +" добавлен в базу данных");
        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void removeUserById(long id) {
        String sql = "DELETE FROM users WHERE id = ?";

        try(Connection con = Util.getConnection();
            PreparedStatement ps = con.prepareStatement(sql))
        {
            ps.setLong(1, id);
            ps.executeUpdate();
            System.out.println("Пользователь удален.");
        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }

    public List<User> getAllUsers() {
        String sql = "SELECT * FROM users";
        List<User> users = new ArrayList<User>();
        try(Connection con = Util.getConnection();
            PreparedStatement ps = con.prepareStatement(sql))
        {
            ResultSet rs = ps.executeQuery();

            while(rs.next()) {
            User user = new User();
            user.setId(rs.getLong("id"));
            user.setName(rs.getString("name"));
            user.setLastName(rs.getString("lastName"));
            user.setAge(rs.getByte("age"));
            users.add(user);
            }
        }
        catch(SQLException e){
            e.printStackTrace();
        }

        return users;
    }

    public void cleanUsersTable() {
        String sql = "DELETE FROM users";
        try(Connection con = Util.getConnection();
            PreparedStatement ps = con.prepareStatement(sql))
        {int n=ps.executeUpdate();
            System.out.println("Удалено "+n+" строк");
        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }
}
