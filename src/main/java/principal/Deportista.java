package principal;

import net.datafaker.Faker;

public class Deportista {
    private final String nombre;
    private final String apellido;
    private final int edad;
    private final double velocidad;
    private final double estamina;
    private final double fuerza;
    private final String email;


    public Deportista() {
        Faker faker = new Faker();

        this.nombre = faker.name().firstName();
        this.apellido = faker.name().lastName();
        this.edad = faker.number().numberBetween(20, 60);
        this.velocidad = faker.number().randomDouble(1, 20, 80);
        this.estamina = faker.number().randomDouble(1, 15, 50);
        this.fuerza = faker.number().randomDouble(1, 12, 60);
        this.email = faker.internet().emailAddress();
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public int getEdad() {
        return edad;
    }

    public double getVelocidad() {
        return velocidad;
    }

    public double getEstamina() {
        return estamina;
    }

    public double getFuerza() {
        return fuerza;
    }

    public String getEmail() {
        return email;
    }


    @Override
    public String toString() {

        final var mensaje = """
                {
                    nombre: %s
                    apellido: %s
                    edad: %d
                    velocidad: %.1f
                    estaminda: %.1f
                    fuerza: %.1f
                    email: %s
                
                }
                
                """;
        return String.format(
                mensaje,
                nombre,
                apellido,
                edad,
                velocidad,
                estamina,
                fuerza,
                email

        );
    }
}
