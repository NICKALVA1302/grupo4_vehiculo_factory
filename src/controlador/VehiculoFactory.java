package factory;

import modelo.*;

public class VehiculoFactory implements VehiculoAbstractFactory {

    @Override
    public Vehiculo createVehiculo(TipoVehiculo tipoVehiculo) {
        switch (tipoVehiculo) {
            case AUTO:      return new Autos();
            case CAMION:    return new Camiones();
            case CAMIONETA: return new Camionetas();
            default:        return null;
        }
    }
}
