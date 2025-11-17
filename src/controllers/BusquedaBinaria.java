package controllers;

import models.Persona;

public class BusquedaBinaria {

    public Integer busquedaBinaria(int[] arr, int objetivo) {
        int izquierda = 0;
        int derecha = arr.length -1;

        while (izquierda <= derecha) {
            int medio = (izquierda + derecha) / 2;

            if (arr[medio] == objetivo) {
                return arr[medio];
            } 
            if (arr[medio] < objetivo) {
                izquierda = medio + 1;
            } else {
                derecha = medio - 1;
            }    
        }
        return null;
    }

    public Persona binarySearchByName(Persona[] people, String name) {
        int izquierda = 0;
        int derecha = people.length - 1;

        while (izquierda <= derecha) {
            int centro = izquierda + (derecha - izquierda) / 2;
            int comparacion = people[centro].getNombre().compareTo(name);
            
            if (comparacion == 0) {
                return people[centro]; // Nombre Encontrado
            } else if (comparacion < 0){
                izquierda = centro + 1; // Buscar en la mitad derecha
            } else {
                derecha = centro - 1 ; // Buscar en la mitad izquierda
            }
        }
        return null;
    }


}
