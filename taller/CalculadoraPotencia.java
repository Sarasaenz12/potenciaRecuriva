package taller;

import java.util.logging.Logger;

public class CalculadoraPotencia {
    private static final Logger LOGGER = Logger.getLogger(CalculadoraPotencia.class.getName());

    public int calcularPotencia(int base, int exponente) {
        // Si el exponente es igual a 0 retorna 1
        if (exponente == 0) {
            return 1;
        }
        // Caso base
        return base * calcularPotencia(base, exponente - 1);
    }

    public void ejecutarCalculo(int base, int exponente) {
        // se le pide al usuario que ingrese el numero base
        LOGGER.info(() -> "Digite un número: " + base);

        // se le pide al usuario que ingrese el exponente
        LOGGER.info(() -> "Digite un exponente: " + exponente);

        // si el numero es menor que 0 le sale un mensaje de error
        if (exponente < 0) {
            LOGGER.info(() -> "Ingrese otro dígito mayor a cero");
            return;
        }

        int resultado = calcularPotencia(base, exponente);
        LOGGER.info(() -> "El resultado es: " + resultado);
    }
}