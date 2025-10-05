import java.util.Scanner;

public class Urna implements Apuravel {
    private final Candidato[] prefeitos;
    private final Candidato[] vereadores;
    private int brancoPrefeito = 0, nuloPrefeito = 0;
    private int brancoVereador = 0, nuloVereador = 0;

    public Urna(Candidato[] prefeitos, Candidato[] vereadores) {
        this.prefeitos = prefeitos;
        this.vereadores = vereadores;
    }

    public void iniciarVotacao() {
        Scanner scanner = new Scanner(System.in);
        boolean votando = true;

        while (votando) {
            System.out.println("""
                    === MENU PRINCIPAL ===
                    1 - Votar para PREFEITO
                    2 - Votar para VEREADOR
                    3 - Apurar votos
                    0 - Sair
                    """);
            int opcao = scanner.nextInt();
            switch (opcao) {
                case 1 -> votar(scanner, Cargo.PREFEITO);
                case 2 -> votar(scanner, Cargo.VEREADOR);
                case 3 -> apurar();
                case 0 -> votando = false;
                default -> System.out.println("Opção inválida.");
            }
        }
    }
    private void votar(Scanner scanner, Cargo cargo) {
        System.out.println("Digite o número do candidato, -1 para BRANCO, -2 para NULO:");
        int numero = scanner.nextInt();

        System.out.println("Confirma o voto? (S/N)");
        String confirma = scanner.next().toUpperCase();

        if (!confirma.equals("S")) {
            System.out.println("Voto cancelado.");
            return;
        }

        Candidato[] lista = cargo == Cargo.PREFEITO ? prefeitos : vereadores;
        boolean encontrado = false;

        for (Candidato c : lista) {
            if (c.getNumero() == numero) {
                c.registrarVoto();
                System.out.println("Voto registrado para " + c.getNome());
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            if (numero == -1) {
                if (cargo == Cargo.PREFEITO) brancoPrefeito++;
                else brancoVereador++;
                System.out.println("Voto em branco registrado.");
            } else if (numero == -2) {
                if (cargo == Cargo.PREFEITO) nuloPrefeito++;
                else nuloVereador++;
                System.out.println("Voto nulo registrado.");
            } else {
                System.out.println("Número inválido.");
            }
        }
    }

    @Override
    public void apurar() {
        System.out.println("\n=== APURAÇÃO PREFEITO ===");
        apurarCargo(prefeitos, brancoPrefeito, nuloPrefeito);

        System.out.println("\n=== APURAÇÃO VEREADOR ===");
        apurarCargo(vereadores, brancoVereador, nuloVereador);
    }

    private void apurarCargo(Candidato[] candidatos, int brancos, int nulos) {
        int validos = 0;
        for (Candidato c : candidatos) validos += c.getVotos();
        int total = validos + brancos + nulos;

        for (Candidato c : candidatos) {
            System.out.println(criaItem(c, validos, total));
        }

        System.out.printf("Brancos: %d | %.2f%% total%n", brancos, total == 0 ? 0.0 : (100.0 * brancos / total));
        System.out.printf("Nulos:   %d | %.2f%% total%n", nulos, total == 0 ? 0.0 : (100.0 * nulos / total));
        System.out.printf("Totais:  %d votos | Válidos = %d%n", total, validos);
    }

    private Item criaItem(Candidato c, int validos, int total) {
        double pValidos = validos == 0 ? 0.0 : (100.0 * c.getVotos() / validos);
        double pTotal = total == 0 ? 0.0 : (100.0 * c.getVotos() / total);
        return new Item(c.getNome(), c.getNumero(), c.getVotos(), pValidos, pTotal);
    }
}
