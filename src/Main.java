// Esta clase es la Pizza que queremos armar
class Pizza {
    String masa;
    String salsa;
    String queso;
    String ingredienteExtra;

    // El constructor es privado para que solo el Builder pueda crear la pizza
    Pizza() {}

    // Un método simple para ver qué tiene la pizza
    void mostrarDetalles() {
        System.out.println("Tu pizza tiene:");
        System.out.println("- Masa: " + masa);
        System.out.println("- Salsa: " + salsa);
        System.out.println("- Queso: " + queso);
        System.out.println("- Extra: " + ingredienteExtra);
    }
}

// Este es el ayudante que construye la pizza paso a paso
class PizzaBuilder {
    Pizza miPizza;

    // Cuando creamos el builder, preparamos una pizza vacía
    PizzaBuilder() {
        miPizza = new Pizza();
    }

    // Método para poner la masa
    PizzaBuilder conMasa(String tipoMasa) {
        miPizza.masa = tipoMasa;
        return this; // Devolvemos el mismo builder para seguir agregando cosas
    }

    // Método para la salsa
    PizzaBuilder conSalsa(String tipoSalsa) {
        miPizza.salsa = tipoSalsa;
        return this;
    }

    // Método para el queso
    PizzaBuilder conQueso(String tipoQueso) {
        miPizza.queso = tipoQueso;
        return this;
    }

    // Método para el ingrediente de arriba
    PizzaBuilder conIngredienteExtra(String ingrediente) {
        miPizza.ingredienteExtra = ingrediente;
        return this;
    }

    // Al final, este método nos entrega la pizza terminada
    Pizza armar() {
        return miPizza;
    }
}

public class Main {
    public static void main(String[] args) {
        // Usamos el builder para crear nuestra pizza personalizada
        PizzaBuilder miConstructor = new PizzaBuilder();
        
        Pizza miPizzaRica = miConstructor
            .conMasa("Gruesa")
            .conSalsa("Tomate")
            .conQueso("Mozzarella")
            .conIngredienteExtra("Pepperoni")
            .armar();

        // Imprimimos el resultado
        miPizzaRica.mostrarDetalles();
    }
}
