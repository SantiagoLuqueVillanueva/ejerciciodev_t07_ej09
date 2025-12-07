public class App {
    public static void main(String[] args) throws Exception {
        int[] numero = new int[8];

        System.out.println("Introduce 8 números enteros, pulse INTRO después de cada número: ");

        for (int i = 0; i < 8; i++) {
            numero[i] = Integer.parseInt(System.console().readLine());
        }

        System.out.println();

        for (int i = 0; i < 8; i++) {
            System.out.println((numero[i] % 2 == 0)?(numero[i] + "par"):(numero[i] + "impar"));
        }

    }
}
