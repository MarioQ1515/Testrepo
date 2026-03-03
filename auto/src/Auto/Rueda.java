package Auto;

public class Rueda {
	
	private double radio;
	private String color;
	private String material;
	
	public Rueda(double radio, String color, String material) {
		this.radio = radio;
		this.color = color;
		this.material = material;
	}
	
	public void girar() {
		System.out.println("La rueda gira");
	}
	public double decirradio() {
		return radio;
	}
	
	public String decircolor() {
		return color;
	}
	
	public String decirtipomaterial() {
		return material;
	}
}
