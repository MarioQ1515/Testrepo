package persona;

public class Mundo {

    public static void main(String[] args) {

        Persona guido = new Persona();
        guido.darNombre("Guido prueba");

        System.out.println("guido tiene " + guido.decirEdad() + " años");

        for (int i = 0; i < 10; i++) {
            guido.cumplirAnios();
        }

        System.out.println("Guido tiene" + guido.decirEdad() + " años");
        System.out.println(guido.saludar());
    }
}