package alura.com.br.conversor.model;

public record Moeda(
        String base_code,
        String target_code,
        Double conversion_rate
) {}