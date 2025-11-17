package controllers;

import models.Persona;

public class PersonaController {

    public Persona findByByName(Persona[] personas, String name) {
        for (Persona persona : personas) {
            if(persona.getNombre().equals(name)){
                return persona;
            }
        }
        return null;
    }

    public void ordenarBurbuja(int[] arr) {
        int n = arr.length;
    
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public void sortByName(Persona[] personas) {
        for (int i = 0; i < personas.length - 1; i++) {
            int minIndex = i;
    
            for (int j = i + 1; j < personas.length; j++) {
                if (personas[j].getNombre().compareTo(personas[minIndex].getNombre()) < 0) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                Persona temp = personas[minIndex];
                personas[minIndex] = personas[i];
                personas[i] = temp;
            }
        }
    }

}
