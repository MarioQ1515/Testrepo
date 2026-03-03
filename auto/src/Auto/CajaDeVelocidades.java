package Auto;

public class CajaDeVelocidades {
    private String fabricante;
    private int cantidadMarchas;
    private String tipoRelacion;

    public CajaDeVelocidades(String fabricante, int cantidadMarchas, String tipoRelacion) {
        this.fabricante = fabricante;
        this.cantidadMarchas = cantidadMarchas;
        this.tipoRelacion = tipoRelacion; 
    }

    public void cambiarMarcha(int nuevaMarcha) {
        if (nuevaMarcha >= 1 && nuevaMarcha <= cantidadMarchas) {
            System.out.println("Cambio a marcha " + nuevaMarcha);
        } 
    }

    public String getFabricante() {
        return fabricante;
    }

    public int getCantidadMarchas() {
        return cantidadMarchas;
    }

    public String getTipoRelacion() {
        return tipoRelacion;
    }
}
