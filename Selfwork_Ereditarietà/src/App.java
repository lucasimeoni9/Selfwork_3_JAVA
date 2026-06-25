
public class App {
    public static void main(String[] args) throws Exception {
        // System.out.println("Hello, World!");

        // crazione oggetto medico figlio della classe dipendente ospedale
        Medico emilio = new Medico("Emilio", "Sparadais", "Ortopedia");

        // emilio.lavora();

        // crazione oggetto infermiere figlio della classe dipendente ospedale
        Infermiere davide = new Infermiere("Davide", "Salini", 8);

        // davide.lavora();

        /*
         * creazione di un array di tipo DipendenteOspedale, chiamato staffOspedale e
         * all'interno posso mettre solo 2 oggetti (perche in java la lunghezza
         * dell'array devo deciderla prima)
         */

        DipendenteOspedale[] staffOspedale = new DipendenteOspedale[2];

        // devo specificare in che posizione dell'array vanno messi
        staffOspedale[0] = emilio;
        staffOspedale[1] = davide;

        /*
         * uso il ciclo for per far compiere il metodo lavora(), in maniera diversa in
         * base all'oggetto ciclato nell'array (quindi se trova Medico fa una cosa, se
         * trova Ifermiere ne fa un altra )
         */

        for (DipendenteOspedale dipendenteOspedale : staffOspedale) {
            dipendenteOspedale.lavora();
        }
    }
}
