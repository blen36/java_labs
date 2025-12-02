package bsu.rfe.java.group9.lab4.Banko.varB1;

import javax.swing.*;
import javax.swing.event.MenuEvent;
import javax.swing.event.MenuListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("serial")
public class MainFrame extends JFrame {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;

    private final GraphicsDisplay graphicsDisplay;
    private boolean dataLoaded = false;

    private JCheckBoxMenuItem showAxisMenuItem;
    private JCheckBoxMenuItem showMarkersMenuItem;
    private JCheckBoxMenuItem showGridMenuItem;

    private static final Double[][] BUILT_IN_DATA = {
            {0.0, 1.0},
            {0.5, 12.3},
            {1.0, 23.4},
            {1.5, 34.5},
            {2.0, 45.6},
            {2.5, 56.7},
            {3.0, 67.8},
            {3.5, 78.9},
            {4.0, 89.0},
            {4.5, 100.1}
    };

    public MainFrame() {
        super("Лаб. 4 — Вариант B (Banko)");
        setSize(WIDTH, HEIGHT);
        Toolkit kit = Toolkit.getDefaultToolkit();
        setLocation((kit.getScreenSize().width - WIDTH) / 2,
                (kit.getScreenSize().height - HEIGHT) / 2);

        graphicsDisplay = new GraphicsDisplay();
        getContentPane().add(graphicsDisplay, BorderLayout.CENTER);

        createMenu();
    }

    private void createMenu() {
        JMenuBar menuBar = new JMenuBar();
        setJMenuBar(menuBar);

        JMenu fileMenu = new JMenu("Файл");
        menuBar.add(fileMenu);

        Action loadBuiltInAction = new AbstractAction("Загрузить демонстрационные данные") {
            @Override public void actionPerformed(ActionEvent e) {
                graphicsDisplay.showGraphics(BUILT_IN_DATA);
                dataLoaded = true;
                repaint();
            }
        };
        fileMenu.add(loadBuiltInAction);

        Action editDataAction = new AbstractAction("Редактировать данные") {
            @Override public void actionPerformed(ActionEvent e) {
                String initial = buildTextFromData(BUILT_IN_DATA);
                String input = showEditorDialog(initial);
                if (input != null) {
                    Double[][] parsed = parseTextToData(input);
                    if (parsed != null && parsed.length > 0) {
                        graphicsDisplay.showGraphics(parsed);
                        dataLoaded = true;
                    } else {
                        JOptionPane.showMessageDialog(MainFrame.this,
                                "Нечего загружать: нет корректных строк",
                                "Ошибка", JOptionPane.WARNING_MESSAGE);
                    }
                }
            }
        };
        fileMenu.add(editDataAction);

        JMenu helpMenu = new JMenu("Справка");
        menuBar.add(helpMenu);
        Action aboutAction = new AbstractAction("О программе") {
            @Override public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(MainFrame.this,
                        "Автор: Banko\nГруппа: group9",
                        "О программе", JOptionPane.INFORMATION_MESSAGE);
            }
        };
        helpMenu.add(aboutAction);

        JMenu graphMenu = new JMenu("График");
        menuBar.add(graphMenu);

        showAxisMenuItem = new JCheckBoxMenuItem("Показывать оси", true);
        showMarkersMenuItem = new JCheckBoxMenuItem("Показывать маркеры", true);
        showGridMenuItem = new JCheckBoxMenuItem("Показывать сетку", false);

        showAxisMenuItem.setEnabled(false);
        showMarkersMenuItem.setEnabled(false);
        showGridMenuItem.setEnabled(false);

        showAxisMenuItem.addActionListener(ev -> graphicsDisplay.setShowAxis(showAxisMenuItem.isSelected()));
        showMarkersMenuItem.addActionListener(ev -> graphicsDisplay.setShowMarkers(showMarkersMenuItem.isSelected()));
        showGridMenuItem.addActionListener(ev -> graphicsDisplay.setShowGrid(showGridMenuItem.isSelected()));

        graphMenu.add(showAxisMenuItem);
        graphMenu.add(showMarkersMenuItem);
        graphMenu.add(showGridMenuItem);

        graphMenu.addMenuListener(new MenuListener() {
            @Override public void menuSelected(MenuEvent e) {
                showAxisMenuItem.setEnabled(dataLoaded);
                showMarkersMenuItem.setEnabled(dataLoaded);
                showGridMenuItem.setEnabled(dataLoaded);
            }
            @Override public void menuDeselected(MenuEvent e) { }
            @Override public void menuCanceled(MenuEvent e) { }
        });
    }

    private String buildTextFromData(Double[][] data) {
        StringBuilder sb = new StringBuilder();
        for (Double[] p : data) sb.append(p[0]).append(" ").append(p[1]).append("\n");
        return sb.toString();
    }

    private String showEditorDialog(String initialText) {
        JTextArea area = new JTextArea(initialText, 12, 40);
        JScrollPane scroll = new JScrollPane(area);
        int res = JOptionPane.showConfirmDialog(this, scroll,
                "Редактор данных (вставьте строки: x y)",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        return (res == JOptionPane.OK_OPTION) ? area.getText() : null;
    }

    private Double[][] parseTextToData(String text) {
        String[] lines = text.split("\\r?\\n");
        java.util.List<Double[]> list = new ArrayList<>();
        for (String line : lines) {
            line = line.trim();
            if (line.isEmpty()) continue;
            String[] parts = line.split("[\\s,;]+");
            if (parts.length < 2) continue;
            try {
                Double x = Double.parseDouble(parts[0]);
                Double y = Double.parseDouble(parts[1]);
                list.add(new Double[]{x, y});
            } catch (NumberFormatException ignore) { }
        }
        if (list.isEmpty()) return null;
        list.sort((a, b) -> Double.compare(a[0], b[0]));
        Double[][] arr = new Double[list.size()][2];
        for (int i = 0; i < list.size(); i++) arr[i] = list.get(i);
        return arr;
    }
}
