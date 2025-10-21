import java.util.IntSummaryStatistics;

import classes.incopativeis.Instagram;
import classes.incopativeis.Linkedin;
import classes.incopativeis.Tiktok;
import classes.incopativeis.Twitter;
import classes.plataformas.InstagramAdpter;
import classes.plataformas.LinkedinAdpter;
import classes.plataformas.TikTokAdpter;
import classes.plataformas.TwitterAdpter;
import interfaces.IGerenciadorMidiaSocial;

public class App {
    public static void main(String[] args) throws Exception {
        IGerenciadorMidiaSocial gerenciadorMidiaSocial = new TwitterAdpter(new Twitter());
        gerenciadorMidiaSocial.conteudo();
        gerenciadorMidiaSocial.estatisticas();
        gerenciadorMidiaSocial.publicacoes();
    }
}
