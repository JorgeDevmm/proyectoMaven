package principal;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MainUsuario {

    public static void main(String[] args) {

        Random random = new Random();

        var numeroAleatorio = generarNumeroAleatorio(random);

        System.out.println("Número aleatorio generado: " + numeroAleatorio);

        List<Usuario> listaUsuarios = new ArrayList<>(numeroAleatorio);

        for (int i = 0; i < numeroAleatorio; i++) {
            listaUsuarios.add(new Usuario());
        }


        for (Usuario usuario : listaUsuarios) {


            System.out.println(usuario.toString());
        }


    }

    public static int generarNumeroAleatorio(Random random) {

        return random.nextInt(20, 50);
    }
}
