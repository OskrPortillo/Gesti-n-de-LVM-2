package sistema_gestion_expediciones_espaciales;

import java.util.ArrayList;
import java.util.Objects;

public class SistemaGestion {
    private ArrayList<Nave> naves = new ArrayList<>();
    
    public void agregarNave(Nave nave) throws NaveDuplicadaException{
        if (naves.contains(nave)){
            throw new NaveDuplicadaException("La nave " + nave.nombre + " ya esta registrada.");
        }
        naves.add(nave);
    }
    
    public void mostrarNaves(){
        System.out.println("\n========== Listado de Naves ==========");
        if (naves.isEmpty()){
            System.out.println("No hay naves registradas.");
            return;
        }
        for (Nave nave : naves) {
                System.out.println(nave + "\n");
        }
    }
    
    public void iniciarExploracion(){
        if (naves.isEmpty()){
            System.out.println("No hay naves para iniciar exploracion.");
        }
        
        for (Nave nave : naves) {
            if (nave instanceof CruceroEstelar crucero){
                System.out.println("El crucero: " + crucero.nombre + ", solo transporta pasajeros.");
            }
            if (nave instanceof NaveExploracion naveExploracion){
                naveExploracion.explorar();
            }
            if (nave instanceof Carguero carguero){
                carguero.explorar();
            }
        }  
    }
}

