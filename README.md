# Algoritmo de Maior Subsequência Comum (LCS) - Programação Dinâmica

## Descrição do Projeto

Este projeto implementa o algoritmo de **Longest Common Subsequence (LCS)** ou **Maior Subsequência Comum** usando duas abordagens:

1. **Abordagem Recursiva (Força Bruta)**: Implementação direta da definição recursiva
2. **Programação Dinâmica**: Otimização que evita recálculos desnecessários

## Estrutura do Projeto

```
Programa-o-Dinamica-P-O-A/
├── LCSAnalyzer.java    # Classe principal com implementações do algoritmo
├── Main.java          # Classe principal para execução e testes
├── README.md          # Este arquivo
└── requirements.txt   # Dependências (para versão Python)
```

## Como Executar

### Compilação
```bash
javac *.java
```

### Execução
```bash
java Main
```

## Algoritmos Implementados

### 1. Versão Recursiva (Força Bruta)

**Complexidade**: O(2^n) no pior caso
**Espaço**: O(n) para a pilha de chamadas

```java
public int lcsRecursive(String s1, String s2, int m, int n) {
    if (m == 0 || n == 0) return 0;
    
    if (s1.charAt(m-1) == s2.charAt(n-1)) {
        return 1 + lcsRecursive(s1, s2, m-1, n-1);
    }
    
    return Math.max(
        lcsRecursive(s1, s2, m, n-1),
        lcsRecursive(s1, s2, m-1, n)
    );
}
```

### 2. Versão com Programação Dinâmica

**Complexidade**: O(m×n) onde m e n são os tamanhos das strings
**Espaço**: O(m×n) para a tabela DP

```java
public Object[] lcsDynamicProgramming(String s1, String s2) {
    int m = s1.length();
    int n = s2.length();
    int[][] dp = new int[m+1][n+1];
    
    for (int i = 1; i <= m; i++) {
        for (int j = 1; j <= n; j++) {
            if (s1.charAt(i-1) == s2.charAt(j-1)) {
                dp[i][j] = 1 + dp[i-1][j-1];
            } else {
                dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
            }
        }
    }
    
    return new Object[]{dp[m][n], dp};
}
```

## Casos de Teste

O programa inclui os seguintes casos de teste:

1. **Caso simples**: "ABCDGH" vs "AEDFHR"
2. **Caracteres repetidos**: "AGGTAB" vs "GXTXAYB"
3. **Sem subsequência comum**: "ABC" vs "DEF"
4. **String vazia**: "" vs "ABC"
5. **Strings de um caractere**: "A" vs "A"
6. **Strings reversas**: "ABCDEF" vs "FEDCBA"
7. **Strings idênticas**: "ABCDEFGHIJ" vs "ABCDEFGHIJ"
8. **Strings longas**: "ABCDEFGHIJKLMNOP" vs "MNOPQRSTUVWXYZ"
9. **Palavras em português**: "PROGRAMACAO" vs "DINAMICA"

## Análise de Performance

O programa mede e compara:

- **Tempo de execução** (em milissegundos)
- **Número de operações** realizadas
- **Chamadas recursivas** (versão recursiva)
- **Operações de tabela DP** (versão dinâmica)

## Exemplo de Saída

```
================================================================================
DEMONSTRAÇÃO PASSO A PASSO - ALGORITMO LCS
================================================================================
String 1: ABCDGH
String 2: AEDFHR

Tabela de Programação Dinâmica:
     0  1  2  3  4  5  6
  0  0  0  0  0  0  0
A 0  1  1  1  1  1  1
B 0  1  1  1  1  1  1
C 0  1  1  1  1  1  1
D 0  1  1  1  2  2  2
G 0  1  1  1  2  2  2
H 0  1  1  1  2  2  3

Comprimento da LCS: 3
Subsequência encontrada: 'ADH'
```

## Características Técnicas

- **Linguagem**: Java
- **Paradigma**: Programação Dinâmica
- **Estruturas de dados**: Arrays bidimensionais
- **Algoritmos**: Recursão, memoização, reconstrução de solução

## Autor

**Arthur Maciel** - 2024

Projeto desenvolvido para estudo de Programação Dinâmica e análise de algoritmos.
