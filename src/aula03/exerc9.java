package aula03;

public class exerc9 {
    public static void main(String[] args) {
        float valorFloat = 1234.56f;
        long valorLong = (long) valorFloat; // Casting explícito
        double valorDouble = valorLong;     // Casting implícito

        System.out.println("Valor float: " + valorFloat);
        System.out.println("Valor long (explícito): " + valorLong);
        System.out.println("Valor double (implícito): " + valorDouble);
    }
}
}
