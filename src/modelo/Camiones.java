package modelo;

public class Camiones extends Vehiculo {
    protected int capacidadMaxima; // kg

    @Override
    public double calcularCostoMatricula() {
        double base = 200.0;
        return base + (capacidadMaxima * 0.01);
    }

    public void setCapacidadMaxima(int capacidadMaxima) { this.capacidadMaxima = capacidadMaxima; }
}
