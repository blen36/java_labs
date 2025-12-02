package bsu.rfe.java.group9.lab2.Banko.varB1;

import javax.swing.*;

public class MainFrame extends JFrame {

    // Поля для ввода переменных
    private JTextField textFieldX;
    private JTextField textFieldY;
    private JTextField textFieldZ;
    private JTextField textFieldResult;

    // Массив для трёх ячеек памяти
    private double[] memory = {0.0, 0.0, 0.0};

    // Индекс активной ячейки памяти (0, 1, 2 соответствуют mem1, mem2, mem3)
    private int activeMemory = 0;

    // Выбранная формула (1 или 2)
    private int selectedFormula = 1;

    /**
     * Конструктор главного окна
     */
    public MainFrame() {
        super("Лабораторная работа 2 - Калькулятор функций");
        setupWindow();
        createInterface();
    }

    /**
     * Настройка параметров окна
     */
    private void setupWindow() {
        setSize(500, 400);
        setLocationRelativeTo(null); // Центрируем окно на экране
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);
    }

    /**
     * Создание пользовательского интерфейса
     */
    private void createInterface() {
        // Основной контейнер с вертикальным расположением компонентов
        Box mainBox = Box.createVerticalBox();
        mainBox.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Добавляем все блоки интерфейса
        mainBox.add(createFormulaSelectionPanel());
        mainBox.add(Box.createVerticalStrut(10));

        mainBox.add(createVariablesPanel());
        mainBox.add(Box.createVerticalStrut(10));

        mainBox.add(createResultPanel());
        mainBox.add(Box.createVerticalStrut(10));

        mainBox.add(createMemorySelectionPanel());
        mainBox.add(Box.createVerticalStrut(10));

        mainBox.add(createButtonsPanel());

        // Добавляем основной контейнер в окно
        getContentPane().add(mainBox);
    }

    /**
     * Создание панели выбора формулы
     */
    private JPanel createFormulaSelectionPanel() {
        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createTitledBorder("Выберите формулу"));

        ButtonGroup formulaGroup = new ButtonGroup();

        // Формула 1: (sin(y) + y² + e^cos(y)) × ∜(ln(z) + sin(πx²))
        JRadioButton formula1 = new JRadioButton("Формула 1", true);

        // Формула 2: (y + x³) / ln(z)
        JRadioButton formula2 = new JRadioButton("Формула 2", false);

        // Обработчики выбора формулы
        formula1.addActionListener(e -> selectedFormula = 1);
        formula2.addActionListener(e -> selectedFormula = 2);

        // Группируем радио-кнопки (можно выбрать только одну)
        formulaGroup.add(formula1);
        formulaGroup.add(formula2);

        panel.add(formula1);
        panel.add(formula2);

        return panel;
    }

    /**
     * Создание панели ввода переменных
     */
    private JPanel createVariablesPanel() {
        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createTitledBorder("Введите значения переменных"));

        // Создаем поля ввода с начальными значениями
        textFieldX = new JTextField("0", 8);
        textFieldY = new JTextField("0", 8);
        textFieldZ = new JTextField("1", 8); // Z=1 по умолчанию, т.к. ln(1)=0

        // Добавляем подписи и поля ввода на панель
        panel.add(new JLabel("X:"));
        panel.add(textFieldX);
        panel.add(Box.createHorizontalStrut(10));

        panel.add(new JLabel("Y:"));
        panel.add(textFieldY);
        panel.add(Box.createHorizontalStrut(10));

        panel.add(new JLabel("Z:"));
        panel.add(textFieldZ);

        return panel;
    }

    /**
     * Создание панели результата
     */
    private JPanel createResultPanel() {
        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createTitledBorder("Результат"));

        textFieldResult = new JTextField("0", 15);
        textFieldResult.setEditable(false); // Поле только для чтения

        panel.add(textFieldResult);
        return panel;
    }

    /**
     * Создание панели выбора ячейки памяти
     */
    private JPanel createMemorySelectionPanel() {
        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createTitledBorder("Выберите ячейку памяти"));

        ButtonGroup memoryGroup = new ButtonGroup();

        // Создаем радио-кнопки для выбора ячейки памяти
        JRadioButton mem1 = new JRadioButton("Память 1", true);
        JRadioButton mem2 = new JRadioButton("Память 2", false);
        JRadioButton mem3 = new JRadioButton("Память 3", false);

        // Обработчики выбора ячейки памяти
        mem1.addActionListener(e -> activeMemory = 0);
        mem2.addActionListener(e -> activeMemory = 1);
        mem3.addActionListener(e -> activeMemory = 2);

        // Группируем радио-кнопки
        memoryGroup.add(mem1);
        memoryGroup.add(mem2);
        memoryGroup.add(mem3);

        panel.add(mem1);
        panel.add(mem2);
        panel.add(mem3);

        return panel;
    }

    /**
     * Создание панели с кнопками управления
     */
    private JPanel createButtonsPanel() {
        JPanel panel = new JPanel();

        // Создаем кнопки
        JButton calculateBtn = new JButton("Вычислить");
        JButton clearBtn = new JButton("Очистить поля");
        JButton mcBtn = new JButton("MC");
        JButton mPlusBtn = new JButton("M+");

        // Назначаем обработчики событий для кнопок
        calculateBtn.addActionListener(e -> calculate());
        clearBtn.addActionListener(e -> clearFields());
        mcBtn.addActionListener(e -> clearMemory());
        mPlusBtn.addActionListener(e -> addToMemory());

        // Добавляем кнопки на панель
        panel.add(calculateBtn);
        panel.add(clearBtn);
        panel.add(mcBtn);
        panel.add(mPlusBtn);

        return panel;
    }

    /**
     * Вычисление выбранной формулы
     */
    private void calculate() {
        try {
            // Получаем значения из полей ввода
            double x = Double.parseDouble(textFieldX.getText());
            double y = Double.parseDouble(textFieldY.getText());
            double z = Double.parseDouble(textFieldZ.getText());

            double result;

            // Вычисляем выбранную формулу
            if (selectedFormula == 1) {
                result = calculateFormula1(x, y, z);
            } else {
                result = calculateFormula2(x, y, z);
            }

            // Отображаем результат с округлением до 6 знаков
            textFieldResult.setText(String.format("%.6f", result));

        } catch (NumberFormatException e) {
            showError("Ошибка ввода", "Пожалуйста, введите корректные числа во все поля");
        } catch (ArithmeticException e) {
            showError("Ошибка вычисления", "Невозможно вычислить функцию: " + e.getMessage());
        }
    }

    /**
     * Вычисление формулы 1: (sin(y) + y² + e^cos(y)) × ∜(ln(z) + sin(πx²))
     */
    private double calculateFormula1(double x, double y, double z) {
        // Проверка: z должен быть положительным для логарифма
        if (z <= 0) {
            throw new ArithmeticException("Z должен быть больше 0 (логарифм от отрицательного числа)");
        }

        // Первая часть: sin(y) + y² + e^cos(y)
        double part1 = Math.sin(y) + y * y + Math.exp(Math.cos(y));

        // Вторая часть: ln(z) + sin(πx²)
        double part2 = Math.log(z) + Math.sin(Math.PI * x * x);

        // Проверка: нельзя извлекать корень четной степени из отрицательного числа
        if (part2 < 0) {
            throw new ArithmeticException("Невозможно извлечь корень четной степени из отрицательного числа");
        }

        // Извлекаем корень 4-й степени (∜)
        double root = Math.pow(part2, 0.25);

        return part1 * root;
    }

    /**
     * Вычисление формулы 2: (y + x³) / ln(z)
     */
    private double calculateFormula2(double x, double y, double z) {
        // Проверка: z должен быть положительным для логарифма
        if (z <= 0) {
            throw new ArithmeticException("Z должен быть больше 0 (логарифм от отрицательного числа)");
        }

        double lnZ = Math.log(z);

        // Проверка: деление на ноль
        if (lnZ == 0) {
            throw new ArithmeticException("Деление на ноль (ln(z) = 0)");
        }

        return (y + Math.pow(x, 3)) / lnZ;
    }

    /**
     * Очистка полей ввода
     */
    private void clearFields() {
        textFieldX.setText("0");
        textFieldY.setText("0");
        textFieldZ.setText("1");
        textFieldResult.setText("0");
    }

    /**
     * Очистка активной ячейки памяти (MC - Memory Clear)
     */
    private void clearMemory() {
        memory[activeMemory] = 0.0;
        showInfo("Очистка памяти", "Память " + (activeMemory + 1) + " очищена");
    }

    /**
     * Добавление текущего результата к активной ячейке памяти (M+ - Memory Plus)
     */
    /**
     * Добавление текущего результата к активной ячейке памяти (M+ - Memory Plus)
     */
    private void addToMemory() {
        try {
            String resultText = textFieldResult.getText().trim();

            // Проверяем, что в поле результата не просто "0" по умолчанию
            if (resultText.equals("0") || resultText.isEmpty()) {
                showError("Ошибка", "Сначала вычислите результат");
                return;
            }

            // Заменяем запятую на точку для корректного парсинга
            resultText = resultText.replace(',', '.');

            double currentValue = Double.parseDouble(resultText);
            memory[activeMemory] += currentValue;

            // Обновляем поле результата новым значением в памяти
            // Используем точку для consistency
            textFieldResult.setText(String.format("%.6f", memory[activeMemory]).replace('.', ','));

            showInfo("Добавление в память",
                    "Результат добавлен в память " + (activeMemory + 1) + "\n" +
                            "Текущее значение: " + String.format("%.6f", memory[activeMemory]).replace('.', ','));

        } catch (NumberFormatException e) {
            showError("Ошибка", "Сначала вычислите результат");
        }
    }

    /**
     * Показать диалоговое окно с ошибкой
     */
    private void showError(String title, String message) {
        JOptionPane.showMessageDialog(this, message, title, JOptionPane.ERROR_MESSAGE);
    }

    /**
     * Показать информационное диалоговое окно
     */
    private void showInfo(String title, String message) {
        JOptionPane.showMessageDialog(this, message, title, JOptionPane.INFORMATION_MESSAGE);
    }
}