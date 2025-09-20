package modelo;

public class Camionetas extends Vehiculo {
    protected String traccion; // "4x2" o "4x4"

    @Override
    public double calcularCostoMatricula() {
        double base = 150.0;
        boolean es4x4 = traccion != null && traccion.equalsIgnoreCase("4x4");
        return base + (es4x4 ? 40.0 : 0.0);
    }

    public void setTraccion(String traccion) { this.traccion = traccion; }
}
