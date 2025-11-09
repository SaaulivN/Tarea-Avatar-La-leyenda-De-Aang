// Soka ahora implementa la interfaz IEstratega
public class Soka extends Personaje implements IEstratega {
    private boolean tengoBoomerang;

    public Soka() {
        super("Soka", "Agua", "Feliz");
        tengoBoomerang = true;
    }

    public void setTengoBoomerang(boolean tengoBoomerang) {
        this.tengoBoomerang = tengoBoomerang;
    }

    public boolean getTengoBoomerang() {
        return tengoBoomerang;
    }

    // Este método ya existía en tu archivo original
    public void controlarAgua() {
        System.out.println("Yo controlo el agua");
    }

    // Método requerido por la interfaz IEstratega
    @Override
    public void planearBatalla() {
        System.out.println("Sokka: ¡Tengo un plan! Escuchen, dibujé un mapa...");
    }

    public String toString() {
        return "Yo soy " + nombre + " " + nacion + " " + estadoAnimo;
    }
}