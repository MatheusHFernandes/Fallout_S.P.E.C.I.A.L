package Fallout3;

public class SPECIAL_FO3 {

    static int forca = 1;
    static int percepcao = 1;
    static int resistencia = 1;
    static int carisma = 1;
    static int inteligencia = 1;
    static int agilidade = 1;
    static int sorte = 1;

    public static void padraoSpecial() {
        forca = 5;
        percepcao = 5;
        resistencia = 5;
        carisma = 5;
        inteligencia = 5;
        agilidade = 5;
        sorte = 5;
    }
    
    public static void maxSpecial() {
        forca = 10;
        percepcao = 10;
        resistencia = 10;
        carisma = 10;
        inteligencia = 10;
        agilidade = 10;
        sorte = 10;
    }

    public static void mostrarSpecial_FO3() {
        System.out.println("========== SPECIAL ==========");
        System.out.println("FORÇA = " + forca);
        System.out.println("PERCEPÇÃO = " + percepcao);
        System.out.println("RESISTÊNCIA = " + resistencia);
        System.out.println("CARISMA = " + carisma);
        System.out.println("INTELIGÊNCIA = " + inteligencia);
        System.out.println("AGILIDADE = " + agilidade);
        System.out.println("SORTE = " + sorte);
    }
}
