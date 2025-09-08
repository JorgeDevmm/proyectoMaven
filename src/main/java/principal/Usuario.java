package principal;

import net.datafaker.Faker;

public class Usuario {

    private final String nombreCompleto;
    private final int edad;
    private final double balance;
    private final String username;
    private final String password;

    public Usuario() {
        Faker faker = new Faker();

        nombreCompleto = faker.name().name();
        edad = faker.number().numberBetween(20, 40);
        balance = faker.number().randomDouble(2, 1000, 10000);
        username = faker.internet().username();
        password = faker.internet().password();
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public int getEdad() {
        return edad;
    }

    public double getBalance() {
        return balance;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    @Override
    public String toString() {
        final var mensaje = """
                {
                Nombre Completo: %s
                Edad: %d
                Balance: %.2f
                Username: %s
                password: %s
                }
                """;

        return String.format(mensaje,
                nombreCompleto,
                edad,
                balance,
                username,
                password);

    }
}
