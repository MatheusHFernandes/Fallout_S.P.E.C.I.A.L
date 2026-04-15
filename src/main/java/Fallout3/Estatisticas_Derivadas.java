package Fallout3;

import static Fallout3.SPECIAL_FO3.forca;
import static Fallout3.SPECIAL_FO3.agilidade;
import static Fallout3.SPECIAL_FO3.inteligencia;
import static Fallout3.SPECIAL_FO3.resistencia;
import static Fallout3.SPECIAL_FO3.sorte;

public class Estatisticas_Derivadas {

    static int peso = 100 + (forca * 10);
    static int PA = 65 + (agilidade * 2);
    static int HP = 100 + (resistencia * 20);
    static int SkillPoints = 10 + inteligencia;
    static int critico = sorte;

    public static void mostrarEstDerv() {
        System.out.println("======== ESTATISTICAS DERIVADAS ========");
        System.out.println("Capacidade de peso: " + peso);
        System.out.println("Action Points: " + PA);
        System.out.println("Pontos de Vida: " + HP);
        System.out.println("Skill Points para distribuir: " + SkillPoints);
        System.out.println("Chance de acerto critico: " + critico);
    
    }
    
    public static void atualizarEstDrv(){
        peso = 100 + (forca * 10);
        PA = 65 + (agilidade * 2);
        HP = 100 + (resistencia * 20);
        SkillPoints = 10 + inteligencia;
        critico = sorte;

    }

}


