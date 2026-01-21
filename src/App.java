public class App {
    public static void main(String[] args) throws Exception {
        caballo caballo1 = new caballo("Pepe");
        caballo caballo2 = new caballo("Lara");

        // Caballo 1
        System.out.println(caballo1.saludar());
        System.out.println(caballo1.caminar());
        System.out.println(caballo1.relinchar());

        // Caballo 2
        System.out.println(caballo2.saludar());
        System.out.println(caballo2.comer());
        System.out.println(caballo2.caminar());
    }
}
