package Fallout3;

import static Fallout3.SPECIAL_FO3.agilidade;
import static Fallout3.SPECIAL_FO3.carisma;
import static Fallout3.SPECIAL_FO3.forca;
import static Fallout3.SPECIAL_FO3.inteligencia;
import static Fallout3.SPECIAL_FO3.percepcao;
import static Fallout3.SPECIAL_FO3.resistencia;
import static Fallout3.SPECIAL_FO3.sorte;

public class Skills_FO3 {

    static int negociar = carisma * 2;
    static int armasGrandes = resistencia * 2;
    static int armasDeEnergia = percepcao * 2;
    static int explosivos = percepcao * 2;
    static int arrombamento = percepcao * 2;
    static int medicina = inteligencia * 2;
    static int armasbrancas = forca * 2;
    static int reparo = inteligencia * 2;
    static int ciencia = inteligencia * 2;
    static int armaspequenas = agilidade * 2;
    static int furtividade = agilidade * 2;
    static int dialogo = carisma * 2;
    static int desarmado = resistencia * 2;

    public static void mostrarSkills_FO3() {
        System.out.println("========== SKILLS ==========");
        System.out.println("NEGOCIAR = " + negociar);
        System.out.println("ARMAS GRANDES = " + armasGrandes);
        System.out.println("ARMAS DE ENERGIA = " + armasDeEnergia);
        System.out.println("EXPLOSIVOS = " + explosivos);
        System.out.println("ARROMBAMENTO = " + arrombamento);
        System.out.println("MEDICINA = " + medicina);
        System.out.println("ARMAS BRANCAS = " + armasbrancas);
        System.out.println("REPARO = " + reparo);
        System.out.println("CIÊNCIA = " + ciencia);
        System.out.println("ARMAS PEQUENAS = " + armaspequenas);
        System.out.println("FURTIVIDADE = " + furtividade);
        System.out.println("DIALOGO = " + dialogo);
        System.out.println("DESARMADO = " + desarmado);
    }

    public static void atualizarSkills() {

        negociar = carisma * 2;
        armasGrandes = resistencia * 2;
        armasDeEnergia = percepcao * 2;
        explosivos = percepcao * 2;
        arrombamento = percepcao * 2;
        medicina = inteligencia * 2;
        armasbrancas = forca * 2;
        reparo = inteligencia * 2;
        ciencia = inteligencia * 2;
        armaspequenas = agilidade * 2;
        furtividade = agilidade * 2;
        dialogo = carisma * 2;
        desarmado = resistencia * 2;

        aplicarSorte();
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
