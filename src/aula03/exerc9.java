package aula03;

public class exerc9 {
    public static void main(String[] args) {
        float valorFloat = 1234.56f;
        long valorLong = (long) valorFloat;
        double valorDouble = valorLong;

        System.out.println("Valor float: " + valorFloat);
        System.out.println("Valor long (explícito): " + valorLong);
        System.out.println("Valor double (implícito): " + valorDouble);
    }
}

