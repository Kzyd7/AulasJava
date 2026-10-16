package aula03;

public class exerc10 {
    public static void main(String[] args) {
    short valorShort = 100;
    int valorInt = valorShort;          // Casting implícito
    byte valorByte = (byte) valorShort; // Casting explícito

    System.out.println("Valor short: " + valorShort);
    System.out.println("Valor int (implícito): " + valorInt);
    System.out.println("Valor byte (explícito): " + valorByte);
}
}
}
