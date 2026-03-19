package br.com.fiap.bean;

public class Radio {
    //Atributos (encapsulados)
    private int volume;
    private float estacao;
    //métodos getters/setters. Vem depois dos atributos encapsulados
    public int getVolume() {
        return volume;
    }
    public void setVolume(int volume) {
        try {
            if (volume >= 0  && volume <= 100) {
                this.volume = volume;
            } else {
                throw new Exception("volume fora da faixa permitida(min = 0 e max = 100)");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage()); //Pede para mostrar a mensagem de erro dentro da classe exception.
        }
    }
    public float getEstacao() {
        return estacao;
    }
    public void setEstacao(float estacao) {
        try {
            if (estacao >= 80.0  && estacao <= 105.0) {
                this.estacao = estacao;
            } else {
                throw new Exception("Estação fora de sintonia(min = 80.0 e max = 105.0)");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage()); //Pede para mostrar a mensagem de erro dentro da classe exception.
        }
    }
    //métodos da classe
    public void aumentarVolume(){
        if (volume < 100) {
            volume++;
        }
    }
    public void diminuirVolume(){
        if (volume > 0) {
            volume--;
        }
    }
}
