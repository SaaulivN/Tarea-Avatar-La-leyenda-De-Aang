public class Iroh extends Personaje implements IMaestroFuego, ISabio {

    public Iroh() {
        super("Iroh", "Fuego", "Sabio y Pacífico");
    }

    @Override
    public void atacar() {
        // Requerido por MaestroUnElemento
        System.out.println("Iroh ataca con su poderoso aliento de dragón.");
    }

    @Override
    public void controlarFuego() {
        // Requerido por IMaestroFuego
        System.out.println("Iroh: El fuego es vida y energía, no solo destrucción. *Bebe té*");
    }

    @Override
    public void darConsejoFilosofico() {
        // Requerido por ISabio
        System.out.println("Iroh: El orgullo no es lo opuesto a la vergüenza, sino su fuente.");
    }

    @Override
    public String toString() {
        return "Yo soy " + nombre + " " + nacion + " " + estadoAnimo;
    }
}