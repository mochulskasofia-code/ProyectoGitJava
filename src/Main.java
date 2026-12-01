public class Main {
    public static void main(String[] args) {
        System.out.println("Hola desde MAIN!");
        int resultado = sumar(3, 5);
        System.out.println("La suma es: " + resultado);
    }

    public static int sumar(int a, int b) {
        return a + b;
    }
}