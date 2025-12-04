public class PlatoComida extends ItemMenu {

    private boolean esVegetariano;

    public PlatoComida(String id, String nombre, double precio, boolean esVegetariano) {
        super(id, nombre, precio);
        this.esVegetariano = esVegetariano;
    }

    public boolean isEsVegetariano() {
        return esVegetariano;
    }

    public String obtenerDetalles() {
        String detallesBase = super.obtenerDetalles();
        String vegetarianoStr = esVegetariano ? "Sí" : "No";
        return detallesBase + ", Vegetariano: " + vegetarianoStr;
    }

 
}
