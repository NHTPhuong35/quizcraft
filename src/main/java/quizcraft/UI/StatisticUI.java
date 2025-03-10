/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizcraft.UI;

import quizcraft.BLL.StatisticBLL;
import quizcraft.BLL.TestBLL;
import javax.swing.*;
import java.awt.*;
import java.util.*;
import org.jfree.chart.*;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;
import quizcraft.BLL.Test;

public class StatisticUI extends JPanel {
    private final StatisticBLL statisticBLL;
    private final TestBLL testBLL;
    private JPanel chartPanel;
    private JComboBox<String> cbTest;
    private Map<String, String> testMap;
    private int width, height;

    public StatisticUI(int width, int height) {
        this.width = width;
        this.height = height;
        setBackground(values.color_light_snow);
        setOpaque(true);
        
        statisticBLL = new StatisticBLL();
        testBLL = new TestBLL();
        testMap = new LinkedHashMap<>();

        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(width, height));
        
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(values.color_light_snow);
        topPanel.setOpaque(true);
        cbTest = new JComboBox<>();
        loadTestData();
        cbTest.addActionListener(e -> updateCharts());
        topPanel.add(new JLabel("Chọn bài thi:"));
        topPanel.add(cbTest);
        add(topPanel, BorderLayout.NORTH);

        chartPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        add(chartPanel, BorderLayout.CENTER);

        updateCharts();
    }

    private void loadTestData() {
        ArrayList<Test> testList = testBLL.getTestsWithResults();
        for (Test test : testList) {
            String display = test.getTestCode() + " - " + test.getTestTitle();
            testMap.put(display, test.getTestCode());
            cbTest.addItem(display);
        }
    }

    private void updateCharts() {
        chartPanel.removeAll();
        String selectedTest = (String) cbTest.getSelectedItem(); //TestCode - testTitile
        if (selectedTest == null) return;
        String testCode = testMap.get(selectedTest);

        chartPanel.add(createBarChart(testCode));
        chartPanel.add(createStackedBarChart(testCode));
        chartPanel.add(createLineChart(testCode));
        chartPanel.add(createPieChart(testCode));

        chartPanel.revalidate();
        chartPanel.repaint();
    }

    //Biểu đồ cột (BarChart) – Thống kê số lượt thi theo mã đề
    private ChartPanel createBarChart(String testCode) {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        Map<String, Integer> data = statisticBLL.getExamAttempts(testCode);
        for (Map.Entry<String, Integer> entry : data.entrySet()) {
            dataset.addValue(entry.getValue(), "Lượt thi", entry.getKey());
        }
        JFreeChart chart = ChartFactory.createBarChart(
            "Tổng số lượt thi theo mã đề", "Mã đề", "Số lượt thi",
            dataset, PlotOrientation.VERTICAL, false, true, false);
        return new ChartPanel(chart);
    }

    //Biểu đồ cột xếp chồng (StackedBarChart) – Thống kê số lượng thí sinh đạt/không đạt theo mã đề
    private ChartPanel createStackedBarChart(String testCode) {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        Map<String, int[]> data = statisticBLL.getPassFailCounts(testCode);
        for (Map.Entry<String, int[]> entry : data.entrySet()) {
            dataset.addValue(entry.getValue()[0], "Đạt", entry.getKey());
            dataset.addValue(entry.getValue()[1], "Không đạt", entry.getKey());
        }
        JFreeChart chart = ChartFactory.createStackedBarChart(
            "Số lượng đạt/không đạt theo mã đề", "Mã đề", "Số lượng",
            dataset, PlotOrientation.VERTICAL, true, true, false);
        return new ChartPanel(chart);
    }

    //Biểu đồ đường (LineChart) – Trung bình số lần thi của từng mã đề
    private ChartPanel createLineChart(String testCode) {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        Map<String, Double> data = statisticBLL.getRetakeRates(testCode);
        for (Map.Entry<String, Double> entry : data.entrySet()) {
            dataset.addValue(entry.getValue(), "Số lần thi trung bình", entry.getKey());
        }
        JFreeChart chart = ChartFactory.createLineChart(
            "Số lần thi trung bình", "Mã đề", "Lần thi",
            dataset, PlotOrientation.VERTICAL, false, true, false);
        return new ChartPanel(chart);
    }

    //Biểu đồ tròn (PieChart) – Tỷ lệ đạt/không đạt.
    private ChartPanel createPieChart(String testCode) {
        DefaultPieDataset dataset = new DefaultPieDataset();
        Map<String, int[]> data = statisticBLL.getPassFailCounts(testCode);
        int passTotal = 0, failTotal = 0;
        for (int[] values : data.values()) {
            passTotal += values[0];
            failTotal += values[1];
        }
        dataset.setValue("Đạt", passTotal);
        dataset.setValue("Không đạt", failTotal);
        JFreeChart chart = ChartFactory.createPieChart(
            "Tỷ lệ đạt/không đạt", dataset, true, true, false);
        return new ChartPanel(chart);
    }
}
