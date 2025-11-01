package domain;


/**
 *
 * @author Ana Julia
 */
public class ControleRemoto {
    private Luz luz;
    
    public ControleRemoto (Luz luz) {
        this.luz = luz;
    }
    
    public void apertarBotaoLigar() {
        this.luz.ligar();
    }
    
    public void apertarBotaoDesligar() {
        this.luz.desligar();
    }
}
