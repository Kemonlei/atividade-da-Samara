public class Exercicio1 {
    public static void main(String[] args) {
        int[] idades = {12, 25, 18, 30, 15, 22, 40, 9, 19, 17};

        System.out.println("Idades maiores que 18:");
        for (int i = 0; i < idades.length; i++) {
            if (idades[i] > 18) {
                System.out.println(idades[i]);
            }
        }
    }
}

