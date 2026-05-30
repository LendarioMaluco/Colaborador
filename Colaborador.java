package Trabalho;

public class Colaborador {
    
    private final int tipo; 
    private final String nome;
    private final int matricula;
    private final double salarioFixo = 1500.0; 
    
   
    private final double valorVendas;
    private final double percentualComissao;
    private final int qtdPecas;
    private final double valorPeca;

    
    public Colaborador(int tipo, String nome, int matricula, double valorVendas, double percentualComissao, int qtdPecas, double valorPeca) {
        this.tipo = tipo;
        this.nome = nome;
        this.matricula = matricula;
        this.valorVendas = valorVendas;
        this.percentualComissao = percentualComissao;
        this.qtdPecas = qtdPecas;
        this.valorPeca = valorPeca;
    }

    public void exibirFolha() {
        System.out.println("Nome: " + nome);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Salário Fixo: " + salarioFixo);
        
        double salarioFinal = salarioFixo;
        
        // Estrutura condicional para os adicionais
        switch (tipo) {
            case 1 -> System.out.println("Extras: 0.0");
            case 2 -> {
                double comissao = valorVendas * (percentualComissao / 100.0);
                System.out.println("Comissão: " + comissao);
                salarioFinal += comissao;
            }
            case 3 -> {
                double produtividade = qtdPecas * valorPeca;
                System.out.println("Produtividade: " + produtividade);
                salarioFinal += produtividade;
            }
            default -> {
            }
        }
        
        System.out.println("Salário final: " + salarioFinal);
    }
}