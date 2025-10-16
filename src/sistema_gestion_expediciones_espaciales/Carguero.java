package sistema_gestion_expediciones_espaciales;

public class Carguero extends Nave implements Exploracion{
    private int capacidadCarga;

    public Carguero(String nombre, int capacidadTripulacion, int fechaLanzamiento, int capacidadCarga) {
        super(nombre, capacidadTripulacion, fechaLanzamiento);
        
        if (capacidadCarga < 100 || capacidadCarga > 500){
            throw new IllegalArgumentException("La capacidad de carga no es valida.");
        }
        this.capacidadCarga = capacidadCarga;
    }
    
    @Override
    public void explorar(){
        System.out.println("El carguero: " + nombre + " inicializo su exploracion" );
    };
    
    @Override
    public String toString(){
        return "Tipo de nave: Carguero" + "\n" +
               super.toString() + "\n" +
               "Capacidad de carga: " + capacidadCarga; 
    }
}
