
package App;

import Service.Gestordedatos;
import java.util.ArrayList;
import model.Tour;


public class Main {


    public static void main(String[] args) {

        
        // Ruta del archivo de texto.
        String rutaArchivo = "tours.txt";
        
        // Se crea un objeto de la clase GestorDatos.
        Gestordedatos gestor = new Gestordedatos();
        
        // Se carga la lista de tours desde el archivo.
        ArrayList<Tour> listaTours = gestor.cargartour(rutaArchivo);
        
                // Buscar Tour por un nombre.
        System.out.println("\n=== BUSCAR TOUR POR NOMBRE ===");
        String nombreBuscado  = "Kayack";   
        for (Tour tour : listaTours){
            if (tour.getNombre().equalsIgnoreCase(nombreBuscado)){
                System.out.println(tour);
            }
        }
        
        // Buscar Tour por precio.
        System.out.println("\n=== TOURS CON PRECIO MAYOR A $15000 ===");
        for (Tour tour : listaTours) {
            if (tour.getPrecio() > 15000){
                System.out.println(tour);
            }
        }
        
        // Mostrar todos los tours cargados
        System.out.println("\n=== CATALOGO COMPLETO DE LLANQUIHUE TOUR ===");
        
        // Recorrer la lista de objetos.
        for (Tour tour : listaTours) {
            System.out.println(tour);      
        }
        
        // Filtrar tour para capacidad menor a 5 personas.
        System.out.println("\n===TOURS PARA 4 PERSONAS O MENOS===");
        
        for (Tour tour : listaTours) {
            if (tour.getCapacidad() < 5 ) {
                System.out.println(tour);
            }
            
        }
        
        // Filtrar tour para capacidad mayor o igual a 5 personas.
        System.out.println("\n=== TOURS PARA 5 PERSONAS O MAS===");
        
        for (Tour listaTour : listaTours) {
            if (listaTour.getCapacidad() >= 5) {
                System.out.println(listaTour);
            }
        }
        
    }
    
}
