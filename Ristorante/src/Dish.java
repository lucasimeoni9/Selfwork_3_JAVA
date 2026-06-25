public class Dish {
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

    public void setPrice(double price) {
        if (price <= 5) {
            System.out.println("Inserisci un prezzo che sia maggiore di 5");
        } else {
            this.price = price;
        }
    }

    public double getPrice() {
        return price;
    }

    // costruttorre dell'ogetto Dish
    public Dish(String name, String ingredients, double price) {
        this.name = name;
        this.ingredients = ingredients;
        this.price = price;
    }

}
