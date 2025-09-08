package principal;

import javax.sound.midi.Soundbank;

public class MainPersona {

    public static void main(String[] args) {
        Deportista deportista1 = new Deportista();
        Deportista deportista2 = new Deportista();

        System.out.println("Deportista 1");

        System.out.println(deportista1.toString());

        System.out.println("Deportista 2");
        System.out.println(deportista2.toString());


        System.out.printf("El nombre del deportista con mayor velocidad es %s%n", calcularMayorVelocidad(deportista1, deportista2));


    }

    public static String calcularMayorVelocidad(Deportista deportista1, Deportista deportista2) {
        if (deportista1.getVelocidad() > deportista2.getVelocidad()) {
            return deportista1.getNombre();
        } else if (deportista2.getVelocidad() > deportista1.getVelocidad()) {
            return deportista2.getNombre();
        } else {
            return "no hay nombre, la velocidad de ambos es igual";
        }
    }
}
