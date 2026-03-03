package persona;

public class Persona {
	
	private String nombre;
	private int edad;
	
	public void caminar() {
		System.out.println("estoy caminando");	
	}

	public String saludar() {
		
		return "Hola, soy " + nombre;
	
	}
	
	public String decirNombre() {
		
		return nombre;
	}
	
	public int decirEdad() {
		return edad;
	}
	
	public void darNombre(String nombre) {
		this.nombre = nombre;
		
	}
	
	public void cumplirAnios() {
		edad++;
	}
}
