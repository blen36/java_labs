package bsu.rfe.java.group9.lab3.Banko.varB1;

import java.awt.*;
import javax.swing.*;
import java.awt.event.ActionEvent;

@SuppressWarnings("serial")
public class MainFrame extends JFrame {

    private static final int WIDTH = 700;
    private static final int HEIGHT = 500;
    private JMenuItem searchValueMenuItem;
    private JTextField textFieldFrom;
    private JTextField textFieldTo;
    private JTextField textFieldStep;
    private Box hBoxResult;
    private CustomTableCellRenderer renderer = new CustomTableCellRenderer();
    private CustomTableModel data;
    private JTable table; // хранение таблицы чтобы можно было перерисовывать при поиске

    public MainFrame() {
        super("Таблица с числовыми данными");
        setSize(WIDTH, HEIGHT);
        Toolkit kit = Toolkit.getDefaultToolkit();
        setLocation((kit.getScreenSize().width - WIDTH) / 2,
                (kit.getScreenSize().height - HEIGHT) / 2);

        // Создание меню
        JMenuBar menuBar = new JMenuBar();
        setJMenuBar(menuBar);

        // Меню "Таблица"
        JMenu tableMenu = new JMenu("Таблица");
        menuBar.add(tableMenu);

        // Меню "Справка"
        JMenu helpMenu = new JMenu("Справка");
        menuBar.add(helpMenu);

        // Пункт "О программе"
        Action aboutAction = new AbstractAction("О программе") {
            public void actionPerformed(ActionEvent event) {
                JOptionPane.showMessageDialog(MainFrame.this,
                        "Автор: Banko\nГруппа: group9",
                        "О программе",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        };
        helpMenu.add(aboutAction);

        // Пункт "Найти значение"
        Action searchValueAction = new AbstractAction("Найти значение") {
            public void actionPerformed(ActionEvent event) {
                if (table == null) {
                    JOptionPane.showMessageDialog(MainFrame.this,
                            "Сначала сгенерируйте таблицу",
                            "Поиск недоступен", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                String value = JOptionPane.showInputDialog(MainFrame.this,
                        "Введите значение для поиска", "Поиск значения",
                        JOptionPane.QUESTION_MESSAGE);
                renderer.setNeedle(value);
                table.repaint();
            }
        };
        searchValueMenuItem = tableMenu.add(searchValueAction);
        searchValueMenuItem.setEnabled(false);

        // Создание панели ввода для диапазона данных
        JLabel labelForFrom = new JLabel("Диапазон значений от:");
        textFieldFrom = new JTextField("0.0", 10);
        textFieldFrom.setMaximumSize(textFieldFrom.getPreferredSize());

        JLabel labelForTo = new JLabel("до:");
        textFieldTo = new JTextField("100.0", 10);
        textFieldTo.setMaximumSize(textFieldTo.getPreferredSize());

        JLabel labelForStep = new JLabel("количество строк:");
        textFieldStep = new JTextField("10", 10);
        textFieldStep.setMaximumSize(textFieldStep.getPreferredSize());

        Box hboxRange = Box.createHorizontalBox();
        hboxRange.setBorder(BorderFactory.createBevelBorder(1));
        hboxRange.add(Box.createHorizontalGlue());
        hboxRange.add(labelForFrom);
        hboxRange.add(Box.createHorizontalStrut(10));
        hboxRange.add(textFieldFrom);
        hboxRange.add(Box.createHorizontalStrut(20));
        hboxRange.add(labelForTo);
        hboxRange.add(Box.createHorizontalStrut(10));
        hboxRange.add(textFieldTo);
        hboxRange.add(Box.createHorizontalStrut(20));
        hboxRange.add(labelForStep);
        hboxRange.add(Box.createHorizontalStrut(10));
        hboxRange.add(textFieldStep);
        hboxRange.add(Box.createHorizontalGlue());
        hboxRange.setPreferredSize(new Dimension(
                (int) hboxRange.getMaximumSize().getWidth(),
                (int) hboxRange.getMinimumSize().getHeight() * 2));
        getContentPane().add(hboxRange, BorderLayout.NORTH);

        // Кнопка "Сгенерировать"
        JButton buttonCalc = new JButton("Сгенерировать");
        buttonCalc.addActionListener(ev -> {
            try {
                Double from = Double.parseDouble(textFieldFrom.getText());
                Double to = Double.parseDouble(textFieldTo.getText());
                int rowCount = Integer.parseInt(textFieldStep.getText());
                data = new CustomTableModel(from, to, rowCount);
                table = new JTable(data);
                table.setDefaultRenderer(Double.class, renderer);
                table.setRowHeight(30);
                // Для столбца Boolean JTable сам покажет чекбоксы (т.к. getColumnClass возвращает Boolean.class)

                hBoxResult.removeAll();
                hBoxResult.add(new JScrollPane(table));
                getContentPane().validate();
                searchValueMenuItem.setEnabled(true);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(MainFrame.this,
                        "Ошибка в формате числа",
                        "Ошибочный формат числа", JOptionPane.WARNING_MESSAGE);
            }
        });

        // Кнопка "Очистить поля"
        JButton buttonReset = new JButton("Очистить поля");
        buttonReset.addActionListener(ev -> {
            textFieldFrom.setText("0.0");
            textFieldTo.setText("100.0");
            textFieldStep.setText("10");
            hBoxResult.removeAll();
            hBoxResult.add(new JPanel());
            renderer.setNeedle(null);
            table = null;
            searchValueMenuItem.setEnabled(false);
            getContentPane().validate();
        });

        // Панель кнопок
        Box hboxButtons = Box.createHorizontalBox();
        hboxButtons.setBorder(BorderFactory.createBevelBorder(1));
        hboxButtons.add(Box.createHorizontalGlue());
        hboxButtons.add(buttonCalc);
        hboxButtons.add(Box.createHorizontalStrut(30));
        hboxButtons.add(buttonReset);
        hboxButtons.add(Box.createHorizontalGlue());
        hboxButtons.setPreferredSize(new Dimension(
                (int) hboxButtons.getMaximumSize().getWidth(),
                (int) hboxButtons.getMinimumSize().getHeight() * 2));
        getContentPane().add(hboxButtons, BorderLayout.SOUTH);

        // Область результатов
        hBoxResult = Box.createHorizontalBox();
        hBoxResult.add(new JPanel());
        getContentPane().add(hBoxResult, BorderLayout.CENTER);
    }
}
