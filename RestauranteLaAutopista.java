
public class RestauranteLaAutopista {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int edad;

        // Vectores de menús y precios
        String[] menus = {
            "MENU INFANTIL",
            "MENU EJECUTIVO",
            "MENU SENIOR",
            "MENU DEL DIA",
            "MENU ESPECIAL"
        };

        int[] precios = {
            10000,
            15000,
            13000,
            12000,
            18000
        };

        System.out.println("--- BIENVENIDO AL RESTAURANTE LA AUTOPISTA ---");
        System.out.print("Por favor, ingrese su edad: ");
        edad = entrada.nextInt();

        if (edad < 0) {

            System.out.println("Error: Edad no valida.");

        } else if (edad <= 12) {

            System.out.println("\nAsignado: " + menus[0]);
            System.out.println("Precio: $" + precios[0]);
            System.out.println("Incluye: Nuggets de pollo, papas fritas y helado.");

        } else if (edad <= 60) {

            System.out.println("\nAsignado: " + menus[1]);
            System.out.println("Precio: $" + precios[1]);
            System.out.println("Incluye: Carne a la plancha, ensalada fresca y bebida.");

        } else {

            System.out.println("\nAsignado: " + menus[2]);
            System.out.println("Precio: $" + precios[2]);
            System.out.println("Incluye: Sopa del dia, pescado al vapor y te caliente.");
        }

        // Mostrar otros menús disponibles
        System.out.println("\n--- OTROS MENUS DISPONIBLES ---");
        System.out.println(menus[3] + " - $" + precios[3]);
        System.out.println(menus[4] + " - $" + precios[4]);

        entrada.close();
    }
}
