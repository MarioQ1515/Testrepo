package EySEntrega;

import java.nio.file.*;
import java.nio.charset.StandardCharsets;

public class ArchivoTexto extends Archivo {
    public ArchivoTexto(String ruta) { super(ruta); }

    @Override
    public String leer() throws Exception {
        return Files.readString(ruta, StandardCharsets.UTF_8);
    }

    public void append(String texto) throws Exception {
        Files.writeString(
            ruta,
            texto,
            StandardCharsets.UTF_8,
            StandardOpenOption.CREATE,
            StandardOpenOption.APPEND
        );
    }
}
