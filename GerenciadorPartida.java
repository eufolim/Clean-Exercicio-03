//code 02

public class GerenciadorPartida {
    public GerenciadorPartida(String timeCasa, String timeVisitante, int golsCasa, int golsVisitante, int posseBolaCasa,
            int posseBolaVisitante, int chutesCasa, int chutesVisitante, int faltasCasa, int faltasVisitante,
            int cartoesAmarelosCasa, int cartoesAmarelosVisitante, int cartoesVermelhosCasa,
            int cartoesVermelhosVisitante) {
        this.timeCasa = timeCasa;
        this.timeVisitante = timeVisitante;
        this.golsCasa = golsCasa;
        this.golsVisitante = golsVisitante;
        this.posseBolaCasa = posseBolaCasa;
        this.posseBolaVisitante = posseBolaVisitante;
        this.chutesCasa = chutesCasa;
        this.chutesVisitante = chutesVisitante;
        this.faltasCasa = faltasCasa;
        this.faltasVisitante = faltasVisitante;
        this.cartoesAmarelosCasa = cartoesAmarelosCasa;
        this.cartoesAmarelosVisitante = cartoesAmarelosVisitante;
        this.cartoesVermelhosCasa = cartoesVermelhosCasa;
        this.cartoesVermelhosVisitante = cartoesVermelhosVisitante;
        System.out.println("Partida Registrada:");
        System.out.println(timeCasa + " " + golsCasa + " x " + golsVisitante + " " + timeVisitante);
        System.out.println("Posse de Bola: " + posseBolaCasa + "% - " + posseBolaVisitante + "%");
        System.out.println("Chutes: " + chutesCasa + " - " + chutesVisitante);
        System.out.println("Faltas: " + faltasCasa + " - " + faltasVisitante);
        System.out.println("Cartões Amarelos: " + cartoesAmarelosCasa + " - " + cartoesAmarelosVisitante);
        System.out.println("Cartões Vermelhos: " + cartoesVermelhosCasa + " - " + cartoesVermelhosVisitante);
    }

    private String timeCasa;
    private String timeVisitante;
    private int golsCasa;
    private int golsVisitante;
    private int posseBolaCasa;
    private int posseBolaVisitante;
    private int chutesCasa;
    private int chutesVisitante;
    private int faltasCasa;
    private int faltasVisitante;
    private int cartoesAmarelosCasa;
    private int cartoesAmarelosVisitante;
    private int cartoesVermelhosCasa;
    private int cartoesVermelhosVisitante;

    public void gerarRelatorio() {
        String vencedor = golsCasa > golsVisitante ? timeCasa : (golsCasa < golsVisitante ? timeVisitante : "Empate");
        System.out.println("=== Relatório da Partida ===");
        System.out.println("Vencedor: " + vencedor);
        System.out.println("Posse de Bola: " + posseBolaCasa + "% - " + posseBolaVisitante + "%");
        System.out.println("Total de Chutes: " + (chutesCasa + chutesVisitante));
        System.out.println("Total de Faltas: " + (faltasCasa + faltasVisitante));
        System.out.println("Total de Cartões: " + ((cartoesAmarelosCasa + cartoesAmarelosVisitante) +
                          (cartoesVermelhosCasa + cartoesVermelhosVisitante)));
    }

    public static void main(String[] args) {
        GerenciadorPartida gerenciador = new GerenciadorPartida("Time A", "Time B", 2, 1, 55, 45, 10, 8, 15, 12, 3, 2, 1, 0);
        gerenciador.gerarRelatorio();
    }
}
