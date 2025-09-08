package principal;

import Utilities.Logs;
import net.datafaker.Faker;

import java.sql.SQLOutput;

public class Main {

    public static void main(String[] args) {

        //Ejercicio obtener el valor por parametro x consola mvnw
//        var valorPasado = System.getProperty("nombreCurso");
//
//        if(valorPasado == null){
//            valorPasado = "Curso generico";
//        }
//
//        System.out.printf("Bienvenido a Maven %s%n", valorPasado);

//        var nombre1 = System.getProperty("nom1");
//        var nombre2 = System.getProperty("nom2");
//
//        insertarnombre(nombre1, nombre2);

        //Ejercicio2 multiplicacion de 2 números por parametros
//        var numero1 = System.getProperty("num1");
//        var numero2 = System.getProperty("num2");
//
//
//        if(numero1 == null || numero2 == null){
//            numero1 = "10";
//            numero2 = "20";
//        }
//
//        int nume1 = Integer.parseInt(numero1);
//        int nume2 = Integer.parseInt(numero2);
//
//        final var mensaje = """
//                La multiplicación final es
//                """;
//
//        System.out.println(mensaje + multiplicacion(nume1,nume2));


        //Ejercicio 3 variable de entorno
//        final var mavenHomePath = System.getenv("MAVEN_HOME");
//        System.out.printf("maven home path: %s%n", mavenHomePath);


//        Logs.error("Esto es un error");
//        Logs.info("Soy un paso de alto nivel");
//        Logs.debug("Soy un paso tecnico");
//        Logs.trace("Soy un paso detallado");

        final var faker = new Faker();

        System.out.printf("nombre: %s%n", faker.name().lastName());
        System.out.printf("codigo: %s%n", faker.address().zipCode());
        System.out.printf("codigo: %s%n", faker.name().username());
        System.out.printf("codigo: %s%n", faker.internet().emailAddress());
        System.out.printf("codigo: %s%n", faker.internet().password());


        System.out.printf("codigo: %s%n", faker.backToTheFuture().quote());
        System.out.printf("codigo: %s%n", faker.number().numberBetween(5,15));
        System.out.printf("codigo: %s%n", faker.number().randomDouble(2, 5,15));
        System.out.printf("codigo: %s%n", faker.bool().bool());


        System.out.println("===================");


        Persona persona = new Persona();

        System.out.println(persona.toString());



    }

//    public static void insertarnombre(String nombre1, String nombre2) {
//        System.out.printf("nombre1: %s, nombre2: %s%n", nombre1, nombre2);
//    }
//
//    public static int multiplicacion(int numero1, int numero2) {
//        return numero1 * numero2;
//    }
}
