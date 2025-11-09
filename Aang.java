public class Aang extends Personaje implements IMaestroAgua, IMaestroFuego, IMaestroAire, IMaestroTierra {
    private boolean estadoAvatar = true;

    public Aang() {
        super("Aang", "Aire del este", "Feliz");
    }

    public void controlarAgua(){
        if (estadoAvatar) {
            System.out.println("Agua control, con todo el poder de mis vidas pasadas");
        } else {
            System.out.println("Agua control");
        }
    }

    public void controlarAire(){
        if (estadoAvatar) {
            System.out.println("Aire control, con todo el poder de mis vidas pasadas");
        } else {
            System.out.println("Aire control");
        }
    }

    public void controlarTierra(){
        if (estadoAvatar) {
            System.out.println("Tierra control, con todo el poder de mis vidas pasadas");
        } else {
            System.out.println("Tierra control");
        }
    }

    public void controlarFuego(){
        if (estadoAvatar) {
            System.out.println("Fuego control, con todo el poder de mis vidas pasadas");
        }else {
            System.out.println("Fuego control");
        }
    }

    public void setEstadoAvatar(boolean estadoAvatar) {
        this.estadoAvatar = estadoAvatar;
    }

    public boolean getEstadoAvatar() {
        return estadoAvatar;
    }

    public String toString(){
        return "Yo soy " + nombre + " " + nacion + " " + estadoAnimo;
    }

    @Override
    public void atacar() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
