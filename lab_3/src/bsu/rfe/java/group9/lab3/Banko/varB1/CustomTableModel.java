package bsu.rfe.java.group9.lab3.Banko.varB1;

import javax.swing.table.AbstractTableModel;

@SuppressWarnings("serial")
public class CustomTableModel extends AbstractTableModel {
    private Double from;
    private Double to;
    private int rowCount;
    private Double[] data;

    public CustomTableModel(Double from, Double to, int rowCount) {
        this.from = from;
        this.to = to;
        this.rowCount = rowCount;
        this.data = new Double[rowCount];
        // Генерация случайных чисел в заданном диапазоне
        for (int i = 0; i < rowCount; i++) {
            data[i] = from + Math.random() * (to - from);
        }
    }

    @Override
    public int getColumnCount() {
        return 3; // Три столбца: число, квадрат числа, "Две пары"
    }

    @Override
    public int getRowCount() {
        return rowCount;
    }

    @Override
    public Object getValueAt(int row, int col) {
        if (col == 0) {
            return data[row];
        } else if (col == 1) {
            return data[row] * data[row]; // Квадрат числа
        } else {
            return hasTwoPairs(data[row].toString());
        }
    }

    /**
     * Проверяет, есть ли в строковой записи ровно две пары одинаковых соседних цифр.
     * Игнорирует символы, не являющиеся цифрами (точки, знаки и т.д.).
     */
    private Boolean hasTwoPairs(String valueStr) {
        if (valueStr == null) return false;
        // Соберём только цифры подряд в одну строку
        StringBuilder digits = new StringBuilder();
        for (int i = 0; i < valueStr.length(); i++) {
            char c = valueStr.charAt(i);
            if (Character.isDigit(c)) digits.append(c);
        }
        String s = digits.toString();
        int pairCount = 0;
        for (int i = 0; i < s.length() - 1; i++) {
            if (s.charAt(i) == s.charAt(i + 1)) {
                pairCount++;
                i++; // пропускаем следующую цифру пары (чтобы пары не пересекались)
            }
        }
        return pairCount == 2;
    }

    @Override
    public String getColumnName(int col) {
        switch (col) {
            case 0: return "Число";
            case 1: return "Квадрат числа";
            case 2: return "Две пары";
            default: return "";
        }
    }

    @Override
    public Class<?> getColumnClass(int col) {
        if (col == 2) {
            return Boolean.class; // Для флажков
        }
        return Double.class;
    }
}
