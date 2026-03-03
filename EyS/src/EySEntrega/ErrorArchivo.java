package EySEntrega;

public class ErrorArchivo extends Exception {
    public ErrorArchivo(String mensaje, Throwable causa) { super(mensaje, causa); }
    public ErrorArchivo(String mensaje) { super(mensaje); }
}
