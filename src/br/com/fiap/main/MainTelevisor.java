package br.com.fiap.main;

import br.com.fiap.bean.Televisor;

import java.util.Scanner;

public class MainTelevisor {
    public static void main(String[] args) {
        Televisor televisor = new Televisor();
        Scanner scan = new Scanner(System.in);
        int v, c, opcao;
        try {
            System.out.println("Insirá o canal:");
            c = scan.nextInt();
            System.out.println("Insirá o volume:");
            v = scan.nextInt();
            televisor.setCanal(c);
            televisor.setVolume(v);
            System.out.println("Seja Bem Vindo ao Menu Inicial!\nO que deseja fazer?\n1-Definir outro canal?\n2-Definir novo volume?\n3-Aumentar o Volume?\n4-Diminuir o Volume?\n-");
            opcao = scan.nextInt();
            if (opcao == 1) {
                System.out.println("Insirá o novo canal:");
                c = scan.nextInt();
                televisor.setCanal(c);
            } else if (opcao == 2){
                System.out.println("Insirá o novo volume:");
                v = scan.nextInt();
                televisor.setVolume(v);
            } else if (opcao == 3){
                televisor.aumentarVolume();
            } else if (opcao == 4) {
                televisor.diminuirVolume();
            } else {
                throw new Exception("Valores inválidos!");
            }
            System.out.printf("Canal: %d\nVolume: %d", televisor.getCanal(), televisor.getVolume());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }


    }

}
