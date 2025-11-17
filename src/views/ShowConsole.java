package views;

import models.Persona;

public class ShowConsole {
    public void showPersonResult(Persona persona, String name) {
        if (persona != null) {
            System.out.println("Persona encontrada: nombre " + persona.getNombre() + ", edad: " + persona.getEdad());
        } else {
            System.out.println("No se encontró una persona con el nombre " + name);
        }
    }

    public void showPersonResult(Persona persona, int edad) {
        if (persona != null) {
            System.out.println("Persona con edad impar y mayor a " + edad + ": " + persona);
        } else {
            System.out.println("No se encontró ninguna persona con edad impar y mayor a " + edad);
        }
    }

    public void showResult( Integer result, int objetivo) {
        if (result != null) {
            System.out.println("Objetivo encontrado: " + result);
        } else {
            System.out.println("No se encontro el objetivo con el valor de:  " + objetivo);
        }
    }

}
