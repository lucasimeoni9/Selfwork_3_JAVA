// classe figlia che eredita dal padre (attraverso EXTENDS) DipendenteOspedaliero sia gli attributi che i metodi 
public class Infermiere extends DipendenteOspedale {

    // un attributo che aggiungo alla classe figlia
    protected int anniEsperienza;

    /*
     * costruttore del figlio che comprende la keyword super in modo da richiamare
     * anche quelle del padre, poi successivamente inizializzo anche gli attributi
     * "NUOVI" della classe figlia
     */
    public Infermiere(String name, String surname, int anniEsperienza) {
        super(name, surname);
        this.anniEsperienza = anniEsperienza;
    }

    /*
     * atrraverso l'@override sovrascrivo e mi personalizzo il metodo astrattio
     * lavora() che è stato ereditato dal padre
     */
    @Override
    public void lavora() {
        System.out.println("Sono l'infermiere " + name + " " + surname + " lavoro in ospedale da " + anniEsperienza
                + " e sto somministrando la terapia al paziente");
    }

}
