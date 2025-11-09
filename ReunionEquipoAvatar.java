import java.util.ArrayList;
import java.util.List;

public class ReunionEquipoAvatar {

    public static void main(String[] args) {
        
        // 1. Crear la Lista Polimórfica
        List<Personaje> equipoAvatar = new ArrayList<>();

        // 2. Poblar la Lista
        // Nota: Añadimos objetos de Aang, Katara, Soka, Toph, Zuko, e Iroh
        // todos en una lista de tipo <Personaje>
        equipoAvatar.add(new Aang());
        equipoAvatar.add(new Katara());
        equipoAvatar.add(new Soka());
        equipoAvatar.add(new Toph());
        equipoAvatar.add(new Zuko());
        equipoAvatar.add(new Iroh());

        System.out.println("=== INICIA LA REUNIÓN DEL EQUIPO AVATAR ===\n");

        // 3. La Demostración (Iterar y usar instanceof)
        for (Personaje p : equipoAvatar) {
            
            // a. Todos se presentan (Método de la clase base Personaje)
            p.presentacion();

            // b. Demostración de Habilidades Únicas
            // Usamos 'instanceof' para verificar el tipo REAL del objeto en tiempo de ejecución
            
            // Habilidades de "No-Maestro"
            if (p instanceof IEstratega) {
                // Hacemos un "casting" para convertir 'p' (Personaje) a 'IEstratega'
                ((IEstratega) p).planearBatalla();
            }

            if (p instanceof ISabio) {
                // Hacemos un "casting" a 'ISabio'
                ((ISabio) p).darConsejoFilosofico();
            }

            // Habilidades de Maestros
            if (p instanceof IMaestroAgua) {
                ((IMaestroAgua) p).controlarAgua();
            }

            if (p instanceof IMaestroTierra) {
                ((IMaestroTierra) p).controlarTierra();
            }

            if (p instanceof IMaestroFuego) {
                ((IMaestroFuego) p).controlarFuego();
            }

            if (p instanceof IMaestroAire) {
                ((IMaestroAire) p).controlarAire();
            }

            // Separador para claridad
            System.out.println("----------------------------------------");
        }
    }
}