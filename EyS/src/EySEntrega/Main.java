package EySEntrega;

public class Main {
    public static void main(String[] args) throws Exception {
        ArchivoTexto txt = new ArchivoTexto("C:/tmp/nota.txt");
        txt.append("Hola mundo\n");
        System.out.println("Texto leído: " + txt.leer());

        ArchivoBinario bin = new ArchivoBinario("C:/tmp/logo.png");
        System.out.println("Bytes leídos: " + bin.leer().length);

        Archivo a = txt;
        a.copiar("C:/tmp/nota_copia.txt");
        a.mover("C:/tmp/nota_movil.txt");
        a.borrar();
    }
}
