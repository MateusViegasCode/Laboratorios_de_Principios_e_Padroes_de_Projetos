package Exercicio3;

public class HomeTheaterFacade implements IHomeTheaterFacade {
    private Amplificador amp;
    private Luzes luzes;
    private MaquinaDePipoca pipoqueira;
    private Projetor projetor;
    private Telao telao;
    private PlayerStreaming player;

    public HomeTheaterFacade(Amplificador a, Luzes l, MaquinaDePipoca mp, Projetor p, Telao t, PlayerStreaming ps) {
        this.amp = a;
        this.luzes = l;
        this.pipoqueira = mp;
        this.projetor = p;
        this.telao = t;
        this.player = ps;
    }

    @Override
    public void assistirFilme(String filme) {
        pipoqueira.liga();
        pipoqueira.arrebentaPipoca();
        luzes.desliga();
        telao.abaixa();
        projetor.liga();
        amp.liga();
        amp.ajustaVolume(10);
        player.liga();
        player.play(filme);
    }

    @Override
    public void fimDoFilme() {
        pipoqueira.desliga();
        luzes.liga();
        telao.sobe();
        projetor.desliga();
        amp.desliga();
        player.desliga();
    }
}
