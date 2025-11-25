public class TestCalculadora {
    // Metodo principal
    public static void main(String[] args) {
        // Creo un objeto Calculadora
        Calculadora calc = new Calculadora();
        try {
            int r = calc.calcular(10, 5, "suma");
            System.out.println("Resultado: " + r);
            calc.calcular(10, 5, "potencia"); // Esto lanzará OperacionNoValidaException
        } catch (OperacionNoValidaException | ArithmeticException e) {
            // Captura tanto la excepción personalizada como errores aritméticos
            System.out.println("Error: " + e.getMessage());
        }
    }
}
