public class Toph extends Personaje implements IMaestroTierra {

    public Toph() {
        // Llama al constructor de Personaje
        super("Toph Beifong", "Tierra", "Confiada");
    }

    @Override
    public void controlarTierra() {
        System.out.println("Toph: ¡Sientan esto! *Lanza una columna de roca*");
    }

    public void atacar() {
        // Método requerido por MaestroUnElemento
        System.out.println("Toph ataca usando su increíble sentido sísmico y tierra-control.");
    }

    @Override
    public String toString() {
        return "Yo soy " + nombre + " " + nacion + " " + estadoAnimo;
    }
}