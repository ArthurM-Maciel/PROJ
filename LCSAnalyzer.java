/**
 * Implementação do algoritmo de Maior Subsequência Comum (LCS)
 * usando Programação Dinâmica e abordagem recursiva.
 * 
 * Autor: Arthur Maciel
 * Data: 2024
 */

public class LCSAnalyzer {
    private int recursiveCalls;
    private int dpOperations;
    
    public LCSAnalyzer() {
        this.recursiveCalls = 0;
        this.dpOperations = 0;
    }
    
    /**
     * Reseta os contadores de operações
     */
    public void resetCounters() {
        this.recursiveCalls = 0;
        this.dpOperations = 0;
    }
    
    /**
     * Implementação recursiva (força bruta) do LCS.
     * 
     * @param s1 Primeira string
     * @param s2 Segunda string
     * @param m Comprimento da primeira string
     * @param n Comprimento da segunda string
     * @return Comprimento da maior subsequência comum
     */
    public int lcsRecursive(String s1, String s2, int m, int n) {
        this.recursiveCalls++;
        
        // Caso base: se uma das strings está vazia
        if (m == 0 || n == 0) {
            return 0;
        }
        
        // Se os últimos caracteres são iguais
        if (s1.charAt(m-1) == s2.charAt(n-1)) {
            return 1 + lcsRecursive(s1, s2, m-1, n-1);
        }
        
        // Se são diferentes, retorna o máximo entre as duas possibilidades
        return Math.max(
            lcsRecursive(s1, s2, m, n-1),
            lcsRecursive(s1, s2, m-1, n)
        );
    }
    
    /**
     * Implementação com Programação Dinâmica do LCS.
     * 
     * @param s1 Primeira string
     * @param s2 Segunda string
     * @return Array contendo o comprimento do LCS e a tabela DP
     */
    public Object[] lcsDynamicProgramming(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        
        // Cria tabela DP (m+1) x (n+1)
        int[][] dp = new int[m+1][n+1];
        
        // Preenche a tabela DP
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                this.dpOperations++;
                
                if (s1.charAt(i-1) == s2.charAt(j-1)) {
                    dp[i][j] = 1 + dp[i-1][j-1];
                } else {
                    dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
                }
            }
        }
        
        return new Object[]{dp[m][n], dp};
    }
    
    /**
     * Reconstrói a subsequência comum a partir da tabela DP.
     * 
     * @param s1 Primeira string
     * @param s2 Segunda string
     * @param dp Tabela de programação dinâmica
     * @return A subsequência comum encontrada
     */
    public String getLcsSequence(String s1, String s2, int[][] dp) {
        int m = s1.length();
        int n = s2.length();
        StringBuilder lcs = new StringBuilder();
        
        int i = m, j = n;
        while (i > 0 && j > 0) {
            if (s1.charAt(i-1) == s2.charAt(j-1)) {
                lcs.append(s1.charAt(i-1));
                i--;
                j--;
            } else if (dp[i-1][j] > dp[i][j-1]) {
                i--;
            } else {
                j--;
            }
        }
        
        return lcs.reverse().toString();
    }
    
    /**
     * Analisa a performance de ambas as implementações.
     * 
     * @param s1 Primeira string
     * @param s2 Segunda string
     * @return String com métricas de performance
     */
    public String analyzePerformance(String s1, String s2) {
        StringBuilder results = new StringBuilder();
        
        // Teste da versão recursiva
        this.resetCounters();
        long startTime = System.nanoTime();
        
        int recursiveResult;
        boolean recursiveSuccess = true;
        try {
            recursiveResult = lcsRecursive(s1, s2, s1.length(), s2.length());
        } catch (StackOverflowError e) {
            recursiveResult = -1;
            recursiveSuccess = false;
        }
        
        long recursiveTime = System.nanoTime() - startTime;
        
        // Teste da versão com programação dinâmica
        this.resetCounters();
        startTime = System.nanoTime();
        
        Object[] dpResult = lcsDynamicProgramming(s1, s2);
        int lcsLength = (Integer) dpResult[0];
        int[][] dpTable = (int[][]) dpResult[1];
        String lcsSequence = getLcsSequence(s1, s2, dpTable);
        
        long dpTime = System.nanoTime() - startTime;
        
        // Formatação dos resultados
        results.append("String 1: '").append(s1).append("' (tamanho: ").append(s1.length()).append(")\n");
        results.append("String 2: '").append(s2).append("' (tamanho: ").append(s2.length()).append(")\n\n");
        
        if (recursiveSuccess) {
            results.append("Recursivo:\n");
            results.append("  - Comprimento LCS: ").append(recursiveResult).append("\n");
            results.append("  - Maior Subsequência: '").append(lcsSequence).append("'\n");
            results.append("  - Tempo: ").append(recursiveTime / 1_000_000.0).append(" ms\n");
            results.append("  - Chamadas recursivas: ").append(String.format("%,d", this.recursiveCalls)).append("\n");
        } else {
            results.append("Recursivo: Erro de estouro de pilha (strings muito longas)\n");
        }
        
        results.append("\nProgramação Dinâmica:\n");
        results.append("  - Comprimento LCS: ").append(lcsLength).append("\n");
        results.append("  - Maior Subsequência: '").append(lcsSequence).append("'\n");
        results.append("  - Tempo: ").append(dpTime / 1_000_000.0).append(" ms\n");
        results.append("  - Operações: ").append(String.format("%,d", this.dpOperations)).append("\n");
        
        if (recursiveSuccess) {
            double speedup = (double) recursiveTime / dpTime;
            results.append("\nMelhoria de performance: ").append(String.format("%.2f", speedup)).append("x mais rápido\n");
        }
        
        return results.toString();
    }
    
    /**
     * Demonstra o funcionamento do algoritmo passo a passo
     */
    public void demonstrateAlgorithm() {
        System.out.println("=".repeat(80));
        System.out.println("DEMONSTRAÇÃO PASSO A PASSO - ALGORITMO LCS");
        System.out.println("=".repeat(80));
        
        // Exemplo: "ABCDGH" e "AEDFHR"
        String s1 = "ABCDGH";
        String s2 = "AEDFHR";
        
        System.out.println("String 1: " + s1);
        System.out.println("String 2: " + s2);
        System.out.println();
        
        Object[] result = lcsDynamicProgramming(s1, s2);
        int lcsLength = (Integer) result[0];
        int[][] dpTable = (int[][]) result[1];
        String lcsSequence = getLcsSequence(s1, s2, dpTable);
        
        System.out.println("Tabela de Programação Dinâmica:");
        System.out.print("   ");
        for (int j = 0; j <= s2.length(); j++) {
            System.out.printf("%3d", j);
        }
        System.out.println();
        
        for (int i = 0; i <= s1.length(); i++) {
            if (i == 0) {
                System.out.print("  ");
            } else {
                System.out.print(s1.charAt(i-1) + " ");
            }
            
            for (int j = 0; j <= s2.length(); j++) {
                System.out.printf("%3d", dpTable[i][j]);
            }
            System.out.println();
        }
        
        System.out.println("\nComprimento da LCS: " + lcsLength);
        System.out.println("Subsequência encontrada: '" + lcsSequence + "'");
    }
    
    /**
     * Executa casos de teste para demonstrar o algoritmo
     */
    public void runTestCases() {
        System.out.println("=".repeat(80));
        System.out.println("ANÁLISE DE PERFORMANCE - ALGORITMO LCS");
        System.out.println("=".repeat(80));
        
        String[][] testCases = {
            {"ABCDGH", "AEDFHR", "Caso simples"},
            {"AGGTAB", "GXTXAYB", "Caso com caracteres repetidos"},
            {"ABC", "DEF", "Caso sem subsequência comum"},
            {"", "ABC", "Caso com string vazia"},
            {"ABC", "", "Caso com string vazia"},
            {"A", "A", "Caso com strings de um caractere"},
            {"ABCDEF", "FEDCBA", "Caso com strings reversas"},
            {"ABCDEFGHIJ", "ABCDEFGHIJ", "Caso com strings idênticas"},
            {"ABCDEFGHIJKLMNOP", "MNOPQRSTUVWXYZ", "Caso com strings longas"},
            {"PROGRAMACAO", "DINAMICA", "Caso com palavras em português"}
        };
        
        for (int i = 0; i < testCases.length; i++) {
            System.out.println("\n--- TESTE " + (i+1) + ": " + testCases[i][2] + " ---");
            System.out.println(analyzePerformance(testCases[i][0], testCases[i][1]));
            System.out.println("-".repeat(60));
        }
    }
    
    // Getters para acessar os contadores
    public int getRecursiveCalls() {
        return recursiveCalls;
    }
    
    public int getDpOperations() {
        return dpOperations;
    }
}
