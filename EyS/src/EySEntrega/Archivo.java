package EySEntrega;

import java.nio.file.*;

public abstract class Archivo {
    protected Path ruta;

    public Archivo(String ruta) {
        this.ruta = Path.of(ruta);
    }

    public Path getRuta() { return ruta; }

    public abstract Object leer() throws Exception; // String o byte[]

    public void copiar(String destino) throws Exception {
        Files.copy(ruta, Path.of(destino), StandardCopyOption.REPLACE_EXISTING);
    }

    public void mover(String destino) throws Exception {
        Files.move(ruta, Path.of(destino), StandardCopyOption.REPLACE_EXISTING);
    }

    public void borrar() throws Exception {
        Files.deleteIfExists(ruta);
    }
}
