package sistema_gestion_expediciones_espaciales;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        SistemaGestion sistema = new SistemaGestion();
        
        int opcion = -1;
        
        do {
            System.out.println("\n======= Menu Expediciones Espaciales =======");
            System.out.println("1) Agregar Nave de Exploracion");
            System.out.println("2) Agregar Nave Crucero Espacial");
            System.out.println("3) Agregar Nave Carguero");
            System.out.println("4) Mostrar Naves");
            System.out.println("5) Iniciar Exploracion");
            System.out.println("0) Salir");
            System.out.print("Opcion: ");

            if (teclado.hasNextInt()) {
                opcion = teclado.nextInt();
                teclado.nextLine();
            } else {
                teclado.nextLine(); 
                opcion = -1;
            };
            
            switch (opcion) {
                case 1 -> agregarNaveExploracion(teclado,sistema);
                case 2 -> agregarNaveCruceroEspacial(teclado, sistema);
                case 3 -> agregarNaveCarguero(teclado, sistema);
                case 4 -> sistema.mostrarNaves();
                case 5 -> sistema.iniciarExploracion();
                case 0 -> System.out.println("Fin del programa");
                default -> System.out.println("Opcion invalida. Intente nuevamente.");
            }
            
        } while (opcion != 0);
        
        teclado.close(); 
    }
    
    private static void agregarNaveExploracion(Scanner teclado, SistemaGestion sistema){
        String[] datos = ingresarDatos(teclado);
       
        TipoMision tipoMision = seleccionarMision(teclado);
        if (tipoMision != null) {
            try {
                sistema.agregarNave(new NaveExploracion(
                        datos[0],
                        Integer.parseInt(datos[1]),
                        Integer.parseInt(datos[2]), 
                        tipoMision));
            } catch (NaveDuplicadaException e) {
                System.out.println("Error: " + e.getMessage());
            } 
        } 
    }
    
    private static void agregarNaveCruceroEspacial(Scanner teclado, SistemaGestion sistema){
        String[] datos = ingresarDatos(teclado);

        System.out.print("Ingrese la cantidad de pasajeros: ");
        int cantPasajeros = validarEntero(teclado);

        try {
            sistema.agregarNave(new CruceroEstelar(
                    datos[0],
                    Integer.parseInt(datos[1]),
                    Integer.parseInt(datos[2]),
                    cantPasajeros));
        } catch (NaveDuplicadaException e) {
            System.out.println("Error: " + e.getMessage());
        }  
    }
    
    private static void agregarNaveCarguero(Scanner teclado, SistemaGestion sistema){
        String[] datos = ingresarDatos(teclado);

        System.out.print("Ingrese capacidad de carga (100-500 TN): ");
        int toneladas = validarEntero(teclado);

        try {
            sistema.agregarNave(new Carguero(
                    datos[0],
                    Integer.parseInt(datos[1]),
                    Integer.parseInt(datos[2]),
                    toneladas));
        } catch (NaveDuplicadaException e) {
            System.out.println("Error: " + e.getMessage());
        } 
    }
    
    private static String[] ingresarDatos(Scanner teclado){
        System.out.print("Ingrese nombre de la nave: ");
        String nombre = teclado.nextLine();

        System.out.print("Ingrese capacidad de tripulacion: ");
        int cantTripulacion = validarEntero(teclado);

        System.out.print("Ingrese año de lanzamiento: ");
        int añoLanzamiento = validarEntero(teclado);
        
        String[] dato = new String[] {nombre, String.valueOf(cantTripulacion),String.valueOf(añoLanzamiento)};
    
        return dato; 
    }
    
    private static int validarEntero(Scanner teclado){
        while (true) {            
            try {
                int valor = Integer.parseInt(teclado.nextLine());
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("Error, debe ingresar un numero entero valido.");
            }
        }
    }
    
    private static TipoMision seleccionarMision(Scanner teclado){
        TipoMision tp = null;
        
        System.out.print("Tipo de mision (1-CARTOGRAFIA, 2-INVESTIGACION, 3-CONTACTO): ");
        String eleccion = teclado.nextLine();

        switch(eleccion){
            case "1"-> tp = TipoMision.CARTOGRAFIA;
            case "2"-> tp = TipoMision.INVESTIGACION;
            case "3"-> tp = TipoMision.CONTACTO;
            default -> {System.out.println("Eleccion invalida.");}
        }
        return tp;
    }
}
