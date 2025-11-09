
public class Katara extends Personaje implements IMaestroAgua {

    public Katara() {
        super("Katara", "Agua", "Feliz");
    }

    @Override
    public void atacar() {
        System.out.println("Yo soy Katara y te ataco");
    }

    @Override
    public void controlarAgua() {

        System.out.println("Yo controlo el agua");
    }

    public String toString(){
        return "Yo soy " + nombre + " " + nacion + " " + estadoAnimo;
    }
}
