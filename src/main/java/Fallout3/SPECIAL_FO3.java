package Fallout3;

import static Fallout3.Skills_FO3.armasDeEnergia;
import static Fallout3.Skills_FO3.armasGrandes;
import static Fallout3.Skills_FO3.armasbrancas;
import static Fallout3.Skills_FO3.armaspequenas;
import static Fallout3.Skills_FO3.arrombamento;
import static Fallout3.Skills_FO3.ciencia;
import static Fallout3.Skills_FO3.desarmado;
import static Fallout3.Skills_FO3.dialogo;
import static Fallout3.Skills_FO3.explosivos;
import static Fallout3.Skills_FO3.furtividade;
import static Fallout3.Skills_FO3.medicina;
import static Fallout3.Skills_FO3.negociar;
import static Fallout3.Skills_FO3.reparo;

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
    
    public static void aplicarSorte() {
        int bonus = sorte / 2;

        negociar += bonus;
        armasGrandes += bonus;
        armasDeEnergia += bonus;
        explosivos += bonus;
        arrombamento += bonus;
        medicina += bonus;
        armasbrancas += bonus;
        reparo += bonus;
        ciencia += bonus;
        armaspequenas += bonus;
        furtividade += bonus;
        dialogo += bonus;
        desarmado += bonus;

    }
}
