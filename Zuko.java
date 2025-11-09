public class Zuko extends Personaje implements IMaestroFuego {

    public Zuko() {
        super("Zuko", "Fuego", "Angustiado");
    }

    @Override
    public void controlarFuego() {
        System.out.println("Zuko: ¡Fuego! Debo restaurar mi honor.");
    }

    public void atacar() {
        // Método requerido por MaestroUnElemento
        System.out.println("Zuko ataca con sus espadas dobles y fuego-control.");
    }

    @Override
    public String toString() {
        return "Yo soy " + nombre + " " + nacion + " " + estadoAnimo;
    }
}