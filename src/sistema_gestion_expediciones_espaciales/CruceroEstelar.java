package sistema_gestion_expediciones_espaciales;

public class CruceroEstelar extends Nave {
    private int cantidadPasajeros;

    public CruceroEstelar(String nombre, int capacidadTripulacion, int fechaLanzamiento, int cantidadPasajeros) {
        super(nombre, capacidadTripulacion, fechaLanzamiento);
        
        if (cantidadPasajeros < 0){
            throw new IllegalArgumentException("La cantidad de pasajeros no puede ser negativa.");
        }
        this.cantidadPasajeros = cantidadPasajeros;
    }
    
    @Override
    public String toString(){
        return "Tipo de nave: Crucero Estelar" + "\n" +
               super.toString() + "\n" +
               "Cantidad de pasajeros: " + cantidadPasajeros; 
    }
}
