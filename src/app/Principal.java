package app;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class Principal {

    public static void main(String[] args) {

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        NumberFormat nf = NumberFormat.getInstance(new Locale("pt", "BR"));
        nf.setMinimumFractionDigits(2);
        nf.setMaximumFractionDigits(2);

        // -------------------------------------------------------
        // Inserção dos funcionários
        
        List<Funcionario> funcionarios = new ArrayList<>();
        funcionarios.add(new Funcionario("Maria",   LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"),  "Operador"));
        funcionarios.add(new Funcionario("João",    LocalDate.of(1990,  5, 12), new BigDecimal("2284.38"),  "Operador"));
        funcionarios.add(new Funcionario("Caio",    LocalDate.of(1961,  5,  2), new BigDecimal("9836.14"),  "Coordenador"));
        funcionarios.add(new Funcionario("Miguel",  LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice",   LocalDate.of(1995,  1,  5), new BigDecimal("2234.68"),  "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor",  LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"),  "Operador"));
        funcionarios.add(new Funcionario("Arthur",  LocalDate.of(1993,  3, 31), new BigDecimal("4071.84"),  "Contador"));
        funcionarios.add(new Funcionario("Laura",   LocalDate.of(1994,  7,  8), new BigDecimal("3017.45"),  "Gerente"));
        funcionarios.add(new Funcionario("Heloísa", LocalDate.of(2003,  5, 24), new BigDecimal("1606.85"),  "Eletricista"));
        funcionarios.add(new Funcionario("Helena",  LocalDate.of(1996,  9,  2), new BigDecimal("2799.93"),  "Gerente"));

        // -------------------------------------------------------
        // Remoção do funcionário João
        // -------------------------------------------------------
        funcionarios.removeIf(f -> f.getNome().equals("João"));
        System.out.println("=== João removido ===\n");

        // -------------------------------------------------------
        // Impressão de todos os funcionários formatados
        // -------------------------------------------------------
        System.out.println("=== Lista de funcionários ===");
        for (Funcionario f : funcionarios) {
            System.out.printf("Nome: %-10s | Nascimento: %s | Salário: R$ %s | Função: %s%n",
                    f.getNome(),
                    f.getDataNascimento().format(fmt),
                    nf.format(f.getSalario()),
                    f.getFuncao());
        }

        // -------------------------------------------------------
        // Aumento de 10% no salário
        // -------------------------------------------------------
        funcionarios.forEach(f ->
                f.setSalario(f.getSalario().multiply(new BigDecimal("1.10")))
        );
        System.out.println("\n=== Salários atualizados com 10% de aumento ===\n");

        // -------------------------------------------------------
        // Agrupar por função em um Map
        // -------------------------------------------------------
        Map<String, List<Funcionario>> porFuncao = funcionarios.stream()
                .collect(Collectors.groupingBy(Funcionario::getFuncao));

        // -------------------------------------------------------
        //  Imprimir agrupados por função
        // -------------------------------------------------------
        System.out.println("=== Funcionários agrupados por função ===");
        porFuncao.forEach((funcao, lista) -> {
            System.out.println("\nFunção: " + funcao);
            lista.forEach(f ->
                    System.out.printf("  - %-10s | Nascimento: %s | Salário: R$ %s%n",
                            f.getNome(),
                            f.getDataNascimento().format(fmt),
                            nf.format(f.getSalario()))
            );
        });

        // -------------------------------------------------------
        // Funcionários que fazem aniversário em outubro e dezembro
        // -------------------------------------------------------
        System.out.println("\n=== Aniversariantes em outubro e dezembro ===");
        funcionarios.stream()
                .filter(f -> {
                    int mes = f.getDataNascimento().getMonthValue();
                    return mes == 10 || mes == 12;
                })
                .forEach(f -> System.out.printf("Nome: %s | Nascimento: %s%n",
                        f.getNome(),
                        f.getDataNascimento().format(fmt)));

        // -------------------------------------------------------
        // Funcionário com maior idade
        // -------------------------------------------------------
        System.out.println("\n=== Funcionário mais velho ===");
        Funcionario maisVelho = funcionarios.stream()
                .min(Comparator.comparing(Funcionario::getDataNascimento))
                .orElseThrow();
        int idade = Period.between(maisVelho.getDataNascimento(), LocalDate.now()).getYears();
        System.out.printf("Nome: %s | Idade: %d anos%n", maisVelho.getNome(), idade);

        // -------------------------------------------------------
        // Lista em ordem alfabética
        // -------------------------------------------------------
        System.out.println("\n=== Funcionários em ordem alfabética ===");
        funcionarios.stream()
                .sorted(Comparator.comparing(Funcionario::getNome))
                .forEach(f -> System.out.printf("Nome: %-10s | Função: %s%n",
                        f.getNome(), f.getFuncao()));

        // -------------------------------------------------------
        // Total dos salários
        // -------------------------------------------------------
        BigDecimal totalSalarios = funcionarios.stream()
                .map(Funcionario::getSalario)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.println("\n=== Total dos salários ===");
        System.out.println("Total: R$ " + nf.format(totalSalarios));

        // -------------------------------------------------------
        // Quantos salários mínimos cada funcionário ganha
        // -------------------------------------------------------
        BigDecimal salarioMinimo = new BigDecimal("1212.00");
        System.out.println("\n=== Salários mínimos por funcionário ===");
        funcionarios.forEach(f -> {
            BigDecimal qtdSalarios = f.getSalario()
                    .divide(salarioMinimo, 2, RoundingMode.HALF_UP);
            System.out.printf("Nome: %-10s | Salários mínimos: %s%n",
                    f.getNome(), nf.format(qtdSalarios));
        });
    }
}