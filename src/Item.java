public record Item(String nome, int numero, int votos, double percValidos, double percTotal) {
    @Override
    public String toString() {
        return "Nº %-6d | %-18s | %5d | %8.2f%% válidos | %6.2f%% total"
                .formatted(numero, nome, votos, percValidos, percTotal);
    }
}
