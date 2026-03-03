class Pizza {
    String masa;
    String salsa;
    String queso;
    String ingredienteExtra;

    Pizza() {}

    void mostrarDetalles() {
        System.out.println("Tu pizza tiene:");
        System.out.println("- Masa: " + masa);
        System.out.println("- Salsa: " + salsa);
        System.out.println("- Queso: " + queso);
        System.out.println("- Extra: " + ingredienteExtra);
    }
}

class PizzaBuilder {
    Pizza miPizza;

    PizzaBuilder() {
        miPizza = new Pizza();
    }

    PizzaBuilder conMasa(String tipoMasa) {
        miPizza.masa = tipoMasa;
        return this;
    }

    PizzaBuilder conSalsa(String tipoSalsa) {
        miPizza.salsa = tipoSalsa;
        return this;
    }

    PizzaBuilder conQueso(String tipoQueso) {
        miPizza.queso = tipoQueso;
        return this;
    }

    PizzaBuilder conIngredienteExtra(String ingrediente) {
        miPizza.ingredienteExtra = ingrediente;
        return this;
    }

    Pizza armar() {
        return miPizza;
    }
}

public class Main {
    public static void main(String[] args) {
        PizzaBuilder miConstructor = new PizzaBuilder();
        
        Pizza miPizzaRica = miConstructor
            .conMasa("Gruesa")
            .conSalsa("Tomate")
            .conQueso("Mozzarella")
            .conIngredienteExtra("Pepperoni")
            .armar();

        miPizzaRica.mostrarDetalles();
    }
}
