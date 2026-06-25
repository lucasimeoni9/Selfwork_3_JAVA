public class Drink {
    private String name;
    private String ingredients;
    private double price;

    // metodi setter e getter per poter "visualizzare e modificare" gli attributi al
    // di fuori della classe, ma farlo solo in modo controllarto

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIngredients() {
        return ingredients;
    }

    public void setIngredients(String ingredients) {
        this.ingredients = ingredients;
    }

    public double getPrice() {
        return price;
    }

    // un piccolo controllino per non far inserire un prezzo sotto lo 0
    public void setPrice(double price) {
        if (price <= 0) {
            System.out.println("Inserisci un prezzo che sia maggiore di 0 per la bevanda " + name + "\n");
        } else {
            this.price = price;
        }
    }

    // costruttore ogetto Drink
    public Drink(String name, double price) {
        this.name = name;
        this.price = price;
    }
}
