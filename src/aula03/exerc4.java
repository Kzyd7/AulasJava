package aula03;

public class exerc4 {
    public static void main(String[] args) {
        double valorDouble = 9.99;
        int valorInt = (int) valorDouble; // Casting explícito (perde a parte decimal)

        System.out.println("Valor double original: " + valorDouble);
        System.out.println("Valor int (após casting explícito): " + valorInt);
    }
}
}
