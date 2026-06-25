public class Restaurant {

    // ATTRIBUTI
    private String name;
    private Dish[] dishes;
    private Drink[] drinks;

    // GETTER AND SETTER
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Dish[] getDishes() {
        return dishes;
    }

    public void setDishes(Dish[] dishes) {
        this.dishes = dishes;
    }

    public Drink[] getDrinks() {
        return drinks;
    }

    public void setDrinks(Drink[] drinks) {
        this.drinks = drinks;
    }

    // COSTRUTTORE
    public Restaurant(String name, Dish[] dishes, Drink[] drinks) {
        this.name = name;
        this.dishes = dishes;
        this.drinks = drinks;
    }

    // METODI
    public void stampaMenu() {
        for (Dish dish : dishes) {
            System.out.println(dish.getName() + " " + dish.getPrice() + " euro" + "\n" + dish.getIngredients());
        }

        for (Drink drink : drinks) {
            System.out.println(drink.getName() + " " + drink.getPrice() + " euro");
        }
    };

    public void benvenuti() {
        System.out.println("Benvenuti nel ristorante: " + name + " prego, assetteteve!!!");
    }
}
