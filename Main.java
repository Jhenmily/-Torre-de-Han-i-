package questao;

import org.jfree.data.xy.XYSeries;

public class Main {

    // Algoritmo recursivo da Torre de Hanói (conceitual)
    public static void torreDeHanoi(int n, char origem, char destino, char auxiliar) {
        if (n == 1) return;
        torreDeHanoi(n - 1, origem, auxiliar, destino);
        torreDeHanoi(n - 1, auxiliar, destino, origem);
    }

    // Fórmula do número de movimentos: 2^n - 1
    public static long calcularMovimentos(int n) {
        return (long) Math.pow(2, n) - 1;
    }

    public static void main(String[] args) {
        // Cria a série de pontos (N, movimentos)
        XYSeries serie = new XYSeries("Torre de Hanói");

        // Gera os dados para o gráfico (de 3 até 100 discos)
        for (int n = 3; n <= 100; n++) {
            long movimentos = calcularMovimentos(n);
            serie.add(n, movimentos);
        }

        // Cria e exibe o gráfico
        new Grafico(serie);
    }
}
