package Auto;
public class Motor {
private String marca;
private int hp;
private double cilindrada; 
private boolean encendido;
public Motor(String marca, int hp, double cilindrada) {
this.marca = marca;
this.hp = hp;
this.cilindrada = cilindrada;
this.encendido = false; 
}
public void arrancar() {
if (!encendido) {
encendido = true;
System.out.println("El motor arranco.");
} else {
System.out.println("El motor ya estaba prendido.");
}
}
public String getMarca() {
return marca;
}
public int getHp() {
return hp;
}
public double getCilindrada() {
return cilindrada;
}
public boolean isEncendido() {
return encendido;
}

}
