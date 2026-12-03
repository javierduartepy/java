package comerEscenario.beans.actores;

import comerEscenario.beans.Fuente;
import comerEscenario.beans.Plato;
import comerEscenario.beans.Tenedor;
//import comerEscenario.beans.Mano;
import comerEscenario.beans.Persona;

public class Main {
    public static void main(String[] args) {
        // Crear objetos
        Persona hombre = new Persona("Juan", "Hombre");
        Fuente fuente = new Fuente("Ensalada");
        Tenedor tenedor = new Tenedor("Común");
        Plato plato = new Plato("Plato para perro");
        //Mano mano = new Mano("Comer", "Mano del hombre");
        Persona perro = new Persona("Rex", "Perro");
        Persona vaca = new Persona("Lola", "Vaca");
        Fuente pasto = new Fuente("Pasto");

        // Quién come qué
        System.out.println("El " + hombre.getTipo() + " come " + fuente.getContenido()
                + " con el tenedor " + tenedor.getTipo());
        System.out.println("La " + vaca.getTipo() + " come " + pasto.getContenido());
        System.out.println("El " + perro.getTipo() + " come en el piso, en su "
                + plato.getTipo());
    }
}
    