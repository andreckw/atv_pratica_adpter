package classes.plataformas;

import classes.incopativeis.Instagram;
import interfaces.IGerenciadorMidiaSocial;

public class InstagramAdpter implements IGerenciadorMidiaSocial {

    Instagram instagram;

    public InstagramAdpter(Instagram instagram) {
        this.instagram = instagram;
    }

    @Override
    public void conteudo() {
        instagram.pegarConteudos();
    }

    @Override
    public void publicacoes() {
        instagram.criarPostagemCringe();
    }

    @Override
    public void estatisticas() {
        instagram.estatisticasDePerfil();
    }
    
}
