// classe figlia che eredita dal padre (attraverso EXTENDS) DipendenteOspedaliero sia gli attributi che i metodi 
public class Medico extends DipendenteOspedale {

    // un attributo che aggiungo alla classe figlia
    protected String reparto;

    /*
     * costruttore del figlio che comprende la keyword super in modo da richiamare
     * anche quelle del padre, poi successivamente inizializzo anche gli attributi
     * "NUOVI" della classe figlia
     */
    public Medico(String name, String surname, String reparto) {
        super(name, surname);
        this.reparto = reparto;
    }

    /*
     * atrraverso l'@override sovrascrivo e mi personalizzo il metodo astrattio
     * lavora() che è stato ereditato dal padre
     */
    @Override
    public void lavora() {
        System.out.println("Sono il medico " + name + " " + surname + " e lavoro nel reparto di " + reparto);
    }

}
