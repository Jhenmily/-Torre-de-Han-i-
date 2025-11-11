package questao;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

import javax.swing.*;
import java.awt.*;

public class Grafico extends JFrame {

    public Grafico(XYSeries series) {
        super("Complexidade da Torre de Hanói");

        // Adiciona a série a um conjunto de dados
        XYSeriesCollection dataset = new XYSeriesCollection();
        dataset.addSeries(series);

        // Cria o gráfico de linha
        JFreeChart chart = ChartFactory.createXYLineChart(
                "Complexidade da Torre de Hanói",
                "Número de Discos (N)",
                "Número de Movimentos (2^N - 1)",
                dataset
        );

        // Painel do gráfico
        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new Dimension(800, 600));

        // Configura janela
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        add(chartPanel, BorderLayout.CENTER);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
