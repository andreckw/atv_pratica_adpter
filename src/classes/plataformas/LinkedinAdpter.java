package classes.plataformas;

import classes.incopativeis.Linkedin;
import interfaces.IGerenciadorMidiaSocial;

public class LinkedinAdpter implements IGerenciadorMidiaSocial {

    Linkedin linkedin;

    public LinkedinAdpter(Linkedin linkedin) {
        this.linkedin = linkedin;
    }

    @Override
    public void conteudo() {
        linkedin.postPossivelmenteCriminoso();
    }

    @Override
    public void publicacoes() {
        linkedin.criarPostagemEmprego();
    }

    @Override
    public void estatisticas() {
        linkedin.estatisticasDoEmprego();
    }
    
}
