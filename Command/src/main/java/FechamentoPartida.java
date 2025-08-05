public class FechamentoPartida implements Partida {

    private Temporada temporada;

    public FechamentoPartida(Temporada temporada) {
        this.temporada = temporada;
    }

    public void executar() {
        this.temporada.fecharTemporada();
    }

    public void cancelar() {
        this.temporada.abrirTemporada();
    }
}