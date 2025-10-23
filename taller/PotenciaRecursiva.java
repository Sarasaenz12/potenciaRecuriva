package taller;

import java.util.Scanner;
import java.util.logging.Logger;

public class PotenciaRecursiva {

    private static final Logger LOGGER = Logger.getLogger(PotenciaRecursiva.class.getName());

    private PotenciaRecursiva() {
        // Constructor privado
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Solo pedir datos usando Logger en lugar de System.out
        LOGGER.info("Digite un número (base): ");
        int base = scanner.nextInt();

        LOGGER.info("Digite un exponente: ");
        int exponente = scanner.nextInt();

        // Delegar toda la lógica
        CalculadoraPotencia calculadora = new CalculadoraPotencia();
        calculadora.ejecutarCalculo(base, exponente);

        scanner.close();
    }
}