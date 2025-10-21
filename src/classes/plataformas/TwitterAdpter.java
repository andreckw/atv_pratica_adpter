package classes.plataformas;

import classes.incopativeis.Twitter;
import interfaces.IGerenciadorMidiaSocial;

public class TwitterAdpter implements IGerenciadorMidiaSocial {
    Twitter twitter;

    public TwitterAdpter(Twitter twitter) {
        this.twitter = twitter;
    }

    @Override
    public void conteudo() {
        twitter.pegarCancer();
    }

    @Override
    public void publicacoes() {
        twitter.criarCancer();
    }

    @Override
    public void estatisticas() {
        twitter.cancerEstatisticas();
    }

    

}
