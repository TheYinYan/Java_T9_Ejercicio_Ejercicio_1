public class caballo {
    private String nombre;

    public caballo(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public String saludar() {
        return "Hola, me llamo " + nombre;
    }

    public String caminar() {
        return "Tocotoc tocotoc tocotoc";
    }

    public String comer() {
        return "Ñam ñam ñam";
    }

    public String relinchar() {
        return "Hiiiiiiieeeeee";

    }
}
