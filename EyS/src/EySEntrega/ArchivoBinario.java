package EySEntrega;

import java.nio.file.*;

public class ArchivoBinario extends Archivo {
    public ArchivoBinario(String ruta) { super(ruta); }

    @Override
    public byte[] leer() throws Exception {
        return Files.readAllBytes(ruta);
    }
}
