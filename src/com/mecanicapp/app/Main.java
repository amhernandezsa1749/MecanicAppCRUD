package com.mecanicapp.app;

import com.mecanicapp.dao.PersonDAO;
import com.mecanicapp.model.persons;

public class Main {
    public static void main(String[] args) {
        PersonDAO dao = new PersonDAO();

        try {
            // Insertar persona
            dao.insertPerson(new persons(1, "Peter"));

            // Consultar personas
            for (persons p : dao.getAllPersons()) {
                System.out.println("ID: " + p.getId() + " | Nombre: " + p.getName());
            }

            // Actualizar persona
            dao.updatePerson(new persons(1, "Peter Parker"));

            // Eliminar persona
            dao.deletePerson(1);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

