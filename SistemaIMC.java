public class SistemaIMC {
    // Composição: O sistema POSSUI um histórico
    private Historico historico = new Historico();

    public void processar(Pessoa pessoa) {
        // Calcula o IMC usando a nossa calculadora recursiva
        double imcCalculado = pessoa.getPeso() / CalculadoraRecursiva.potencia(pessoa.getAltura(), 2);
        
        // Polimorfismo: descobre a classificação (se é Pessoa comum ou Atleta)
        String classe = pessoa.classificarIMC(imcCalculado); 
        
        // Monta a linha de texto com o resultado
       String linha = pessoa.getNome() + " --- IMC: " + String.format("%.2f", imcCalculado) + " (" + classe + ")";
        
        // Guarda no caderno de histórico e mostra na tela
        historico.adicionar(linha); 
        System.out.println("\n" + linha); 
    }

    public void exibirHistorico() { 
        historico.exibir(); 
    }
}