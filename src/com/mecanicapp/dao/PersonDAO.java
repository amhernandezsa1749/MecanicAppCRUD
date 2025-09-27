package com.mecanicapp.dao;

import com.mecanicapp.database.DatabaseConnection;
import com.mecanicapp.model.Person;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PersonDAO {

    // Insertar persona
    public void insertPerson(Person person) throws SQLException {
        String sql = "INSERT INTO persons (id, name) VALUES (?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, person.getId());
            stmt.setString(2, person.getName());
            stmt.executeUpdate();
        }
    }

    // Consultar todas las personas
    public List<Person> getAllPersons() throws SQLException {
        List<Person> persons = new ArrayList<>();
        String sql = "SELECT * FROM persons";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                persons.add(new Person(rs.getInt("id"), rs.getString("name")));
            }
        }
        return persons;
    }

    // Actualizar persona
    public void updatePerson(Person person) throws SQLException {
        String sql = "UPDATE persons SET name=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, person.getName());
            stmt.setInt(2, person.getId());
            stmt.executeUpdate();
        }
    }

    // Eliminar persona
    public void deletePerson(int id) throws SQLException {
        String sql = "DELETE FROM persons WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
