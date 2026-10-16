package aula03;

public class exerc7 {
    public static void main(String[] args) {
        boolean cond1 = true;
        boolean cond2 = false;
        boolean cond3 = true;

        System.out.println("cond1 AND cond2: " + (cond1 && cond2));
        System.out.println("cond1 OR cond2: " + (cond1 || cond2));
        System.out.println("(cond1 AND cond3) OR cond2: " + ((cond1 && cond3) || cond2));
    }
}
}
