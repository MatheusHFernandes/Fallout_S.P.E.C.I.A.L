package Fallout3;

import Fallout3.SPECIAL_FO3;
import Fallout3.Estatisticas_Derivadas;
import static Fallout3.Estatisticas_Derivadas.atualizarEstDrv;
import Fallout3.Skills_FO3;
import java.util.Scanner;


public class Fallout_SPECIAL {

    public static void main(String[] args) {
    
   /* Scanner leitor = new Scanner(System.in);
    int opcao = -1;

    // Laço de repetição para manter o programa rodando
    while (opcao != 0) {
        System.out.println("\n--- MENU FALLOUT 3 SYSTEM ---");
        System.out.println("1 - Mostrar SPECIAL e Skills");
        System.out.println("2 - Resetar para SPECIAL Padrão");
        System.out.println("3 - Maximizar SPECIAL");
        System.out.println("4 - Atualizar e Mostrar Skills");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");

        opcao = leitor.nextInt();

        // Estrutura de decisão para as ações
        switch (opcao) {
            case 1:
                SPECIAL_FO3.mostrarSpecial_FO3();
                Skills_FO3.mostrarSkills_FO3();
                break;
            case 2:
                SPECIAL_FO3.padraoSpecial();
                System.out.println("Atributos resetados para o padrão.");
                break;
            case 3:
                SPECIAL_FO3.maxSpecial();
                System.out.println("Atributos maximizados!");
                break;
            case 4:
                Skills_FO3.atualizarSkills();
                Skills_FO3.mostrarSkills_FO3();
                break;
            case 0:
                System.out.println("Encerrando o sistema... Até logo, Vault Dweller!");
                break;
            default:
                System.out.println("Opção inválida! Tente novamente.");
        }
    }

    leitor.close(); */
     
    
        Estatisticas_Derivadas.mostrarEstDerv();
   
        SPECIAL_FO3.mostrarSpecial_FO3();
       
        Skills_FO3.mostrarSkills_FO3();
        
        SPECIAL_FO3.padraoSpecial();
        SPECIAL_FO3.mostrarSpecial_FO3();
        
        atualizarEstDrv();
        Estatisticas_Derivadas.mostrarEstDerv();
      
        Skills_FO3.atualizarSkills();
        Skills_FO3.mostrarSkills_FO3();
        
        SPECIAL_FO3.maxSpecial();
        SPECIAL_FO3.mostrarSpecial_FO3();
        
        atualizarEstDrv();
        Estatisticas_Derivadas.mostrarEstDerv();
        
        Skills_FO3.atualizarSkills();
        Skills_FO3.mostrarSkills_FO3();
 
    }
}