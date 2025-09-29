/**
 * Classe principal para executar o algoritmo LCS
 * 
 * Autor: Arthur Maciel
 * Data: 2024
 */

public class Main {
    public static void main(String[] args) {
        LCSAnalyzer analyzer = new LCSAnalyzer();
        
        // Demonstração do algoritmo
        analyzer.demonstrateAlgorithm();
        
        System.out.println("\n" + "=".repeat(80));
        System.out.println("EXECUTANDO CASOS DE TESTE...");
        System.out.println("=".repeat(80));
        
        // Execução dos casos de teste
        analyzer.runTestCases();
        
        // Teste adicional com strings maiores para mostrar a diferença de performance
        System.out.println("\n" + "=".repeat(80));
        System.out.println("TESTE DE PERFORMANCE COM STRINGS MAIORES");
        System.out.println("=".repeat(80));
        
        String s1 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String s2 = "ZYXWVUTSRQPONMLKJIHGFEDCBA";
        
        System.out.println("Testando com strings de 26 caracteres:");
        System.out.println(analyzer.analyzePerformance(s1, s2));
        
        // Teste com strings ainda maiores (apenas programação dinâmica)
        System.out.println("\nTestando apenas Programação Dinâmica com strings de 50 caracteres:");
        String s3 = "ABCDEFGHIJKLMNOPQRSTUVWXYZABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String s4 = "ZYXWVUTSRQPONMLKJIHGFEDCBAZYXWVUTSRQPONMLKJIHGFEDCBA";
        
        analyzer.resetCounters();
        long startTime = System.nanoTime();
        Object[] result = analyzer.lcsDynamicProgramming(s3, s4);
        long endTime = System.nanoTime();
        
        int lcsLength = (Integer) result[0];
        int[][] dpTable = (int[][]) result[1];
        String lcsSequence = analyzer.getLcsSequence(s3, s4, dpTable);
        
        System.out.println("String 1: '" + s3 + "' (tamanho: " + s3.length() + ")");
        System.out.println("String 2: '" + s4 + "' (tamanho: " + s4.length() + ")");
        System.out.println("Comprimento LCS: " + lcsLength);
        System.out.println("Subsequência: '" + lcsSequence + "'");
        System.out.println("Tempo: " + (endTime - startTime) / 1_000_000.0 + " ms");
        System.out.println("Operações: " + String.format("%,d", analyzer.getDpOperations()));
    }
}
