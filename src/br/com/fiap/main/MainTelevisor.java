package br.com.fiap.main;

import br.com.fiap.bean.Televisor;

public class MainTelevisor {
    public static void main(String[] args) {
        Televisor televisor = new Televisor();
        televisor.setCanal(13);
        televisor.setVolume(5);
        televisor.aumentarVolume();
        televisor.aumentarVolume();
        System.out.printf("Canal: %d\nVolume: %d", televisor.getCanal(), televisor.getVolume());
    }

}
