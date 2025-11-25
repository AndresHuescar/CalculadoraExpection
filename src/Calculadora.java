public class Calculadora {
    // Lanza OperacionNoValidaException si la operación no está definida
    public int calcular(int a, int b, String operacion) throws OperacionNoValidaException {

        return switch (operacion.toLowerCase()) {

            // Operaciones
            case "suma" -> a + b;
            case "resta" -> a - b;
            case "multiplicacion" -> a * b;
            case "division" -> {
                // Comprobación de división por cero
                if (b == 0) throw new ArithmeticException("Error: división por cero.");
                yield a / b; // yield devuelve el resultado del case
            }

            // Operación no válida se lanza excepción personalizada
            default -> throw new OperacionNoValidaException("Operación no válida: " + operacion);
        };
    }
}
