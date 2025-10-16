package sistema_gestion_expediciones_espaciales;

public class NaveExploracion extends Nave implements Exploracion{
    private TipoMision tipoMision;

    public NaveExploracion(String nombre, int capacidadTripulacion, 
           int fechaLanzamiento, TipoMision tipoMision) {
        super(nombre, capacidadTripulacion, fechaLanzamiento);
        this.tipoMision = tipoMision;
    }
    
    @Override
    public void explorar(){
        System.out.println("La nave de exploracion: " + nombre + " inicio la exploracion.");    
    }
    
    @Override
    public String toString(){
        return "Tipo de nave: Nave de Exploracion" + "\n" +
               super.toString() + "\n" +
               "Tipo de Mision: " + tipoMision;     
    }
}
