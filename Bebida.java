public class Bebida extends ItemMenu {

    private int volumenMl;

    public Bebida(String id, String nombre, double precio, int volumenMl) {
        super(id, nombre, precio);
        this.volumenMl = volumenMl;
    }

    public int getVolumenMl() {
        return volumenMl;
    }

    public String obtenerDetalles() {
        String detallesBase = super.obtenerDetalles();
        return detallesBase + ", Volumen (ml): " + volumenMl;
    }


}