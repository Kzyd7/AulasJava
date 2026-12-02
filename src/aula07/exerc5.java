package aula07;

import java.util.Scanner;

public class exerc5 {
    static void main(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite a media em portugues: ");
        double mediaPortugues = scanner.nextDouble();
        System.out.println("Digite a media em matematica: ");
        double mediaMatematica = scanner.nextDouble();
        System.out.println("Digite a media em ingles: ");
        double mediaIngles = scanner.nextDouble();

        double CalcularMedia = CalcularMedia(mediaPortugues, mediaMatematica, mediaIngles);
        System.out.println("A media do aluno é: " +CalcularMedia);
    }
    public static double CalcularMedia(double mediaPortugues,double mediaMatematica,double mediaIngles){
        return mediaPortugues + mediaMatematica+ mediaIngles/3;
    }
}
