public class AberturaPartida  implements Partida {

    private Temporada temporada;

    public AberturaPartida(Temporada temporada) {
        this.temporada = temporada;
    }

    public void executar() {
        this.temporada.abrirTemporada();
    }

    public void cancelar() {
        this.temporada.fecharTemporada();
    }
}