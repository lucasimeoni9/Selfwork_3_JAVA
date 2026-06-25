public class App {
    public static void main(String[] args) throws Exception {
        // System.out.println("Hello, World!");

        // singoli piatti
        Dish dish1 = new Dish("Orecchiette cime di rapa",
                "-orecchiette, cime di rape, aglio , peperoncino, alice , olio EVO", 14);
        Dish dish2 = new Dish("Strozzapreti al ragu", "-strozzapreti, ragu di manzo, pomodori san marzano , olio EVO",
                16);
        Dish dish3 = new Dish("Guancia di manzo CBT, con il suo fondo",
                "-guancia di manzo, vino rosso Barolo, aglio , erbe aromatiche, mirepoix di sedano carote e cipolla",
                19);
        Dish dish4 = new Dish("Frittura di Paranza", "-pescato del giorno *secondo disponibilità", 17);

        // singole bevande
        Drink drink1 = new Drink("Coca Cola", 3.50);
        Drink drink2 = new Drink("Fanta", 3.50);
        Drink drink3 = new Drink("Acqua Naturale", 1.50);
        Drink drink4 = new Drink("Acqua Frizzante", 1.50);

        // creo gli array di dish e drink e poi ci metto dentro i singoli elementi
        Drink[] drinks = { drink1, drink2, drink3, drink4 };
        Dish[] dishes = { dish1, dish2, dish3, dish4 };

        // ora creo l'oggetto Resturant e dentro devo passargli acnhe i due array pieni
        // di paitti/drink
        Restaurant mioRistorante = new Restaurant("Da Fiorello", dishes, drinks);
        drink1.setPrice(0);

        mioRistorante.benvenuti();
        mioRistorante.stampaMenu();

    }
}
