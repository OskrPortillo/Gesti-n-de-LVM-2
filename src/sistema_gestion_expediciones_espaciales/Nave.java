package sistema_gestion_expediciones_espaciales;

import java.util.Objects;

public abstract class Nave {
    protected String nombre;
    protected int capacidadTripulacion;
    protected int fechaLanzamiento;

    public Nave(String nombre, int capacidadTripulacion, int fechaLanzamiento) {
        if (capacidadTripulacion < 0){
            throw new IllegalArgumentException("La tripulacion no puede ser negativa.");
        }
        
        if (fechaLanzamiento < 0){
            throw new IllegalArgumentException("La fecha no puede ser negativa.");
        }
        
        this.nombre = nombre;
        this.capacidadTripulacion = capacidadTripulacion;
        this.fechaLanzamiento = fechaLanzamiento;
    }
   
    @Override
    public String toString(){
        return "Nombre: " + nombre + "\n" +
               "Capacidad de tripulacion: " + capacidadTripulacion + "\n" +
               "Fecha de lanzamiento: " + fechaLanzamiento; 
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Nave otraNave = (Nave) obj;
        
        return this.fechaLanzamiento == otraNave.fechaLanzamiento &&
           this.nombre.equalsIgnoreCase(otraNave.nombre);
    }
}
