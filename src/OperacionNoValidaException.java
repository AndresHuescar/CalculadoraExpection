public class OperacionNoValidaException extends Exception {
    public OperacionNoValidaException(String mensaje) {
        // Llama al constructor de la clase base Exception para inicializar el mensaje
        super(mensaje);
    }
}
