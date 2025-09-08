package principal;

import net.datafaker.Faker;

public class Persona {

    private final String nombre;
    private final String apellido;

    private final int edad;
    private final double peso;
    private final boolean hombre;
    private final String email;


    public Persona() {

        Faker faker = new Faker();

        this.nombre = faker.name().firstName();
        this.apellido = faker.name().lastName();
        this.edad = faker.number().numberBetween(1,80);
        this.peso = faker.number().randomDouble(2,50,100);
        this.hombre = faker.bool().bool();
        this.email = faker.internet().emailAddress();
    }

    @Override
    public String toString() {

        final var multilinea = """
                
                {
                    nombre: %s
                    apellido: %s
                    edad: %d
                    peso: %.2f
                    hombre: %b
                    email: %s
                
                }
                """;

        return String.format(
                multilinea,
                nombre,
                apellido,
                edad,peso,
                hombre,
                email);
    }
}
