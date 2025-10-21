package classes.plataformas;

import classes.incopativeis.Tiktok;
import interfaces.IGerenciadorMidiaSocial;

public class TikTokAdpter implements IGerenciadorMidiaSocial {
    Tiktok tiktok;

    public TikTokAdpter(Tiktok tiktok) {
        this.tiktok = tiktok;
    }

    @Override
    public void conteudo() {
        tiktok.pegarBrainrots();
    }

    @Override
    public void publicacoes() {
        tiktok.criarBrainrot();
    }

    @Override
    public void estatisticas() {
        tiktok.estatisticasDoBrainrot();
    }
}
