package modelo;

public class Autos extends Vehiculo {
    protected String cilindraje; // ej. "1800cc"

    @Override
    public double calcularCostoMatricula() {
        double base = 120.0;
        int cc = extraerCC(cilindraje);
        return base + (cc * 0.05);
    }

    // Permite setear desde vista
    public void setCilindraje(String cilindraje) { this.cilindraje = cilindraje; }

    private int extraerCC(String texto) {
        if (texto == null) return 0;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (Character.isDigit(c)) sb.append(c);
        }
        try { return sb.length() > 0 ? Integer.parseInt(sb.toString()) : 0; }
        catch (NumberFormatException e) { return 0; }
    }
}
