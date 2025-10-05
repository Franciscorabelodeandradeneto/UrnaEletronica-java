public class Main {
    public static void main(String[] args) {
        Candidato[] prefeitos = {
                new Candidato("Chico", 10, Cargo.PREFEITO),
                new Candidato("Vinicius", 20, Cargo.PREFEITO)
        };

        Candidato[] vereadores = {
                new Candidato("Francisco", 30, Cargo.VEREADOR),
                new Candidato("Neto", 40, Cargo.VEREADOR)
        };

        Urna urna = new Urna(prefeitos, vereadores);
        urna.iniciarVotacao();
    }
}
