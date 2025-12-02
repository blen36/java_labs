package bsu.rfe.java.group9.lab3.Banko.varB1;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.TableCellRenderer;

@SuppressWarnings("serial")
public class CustomTableCellRenderer implements TableCellRenderer {
    private JPanel panel = new JPanel();
    private JLabel label = new JLabel();
    private String needle = null;

    public CustomTableCellRenderer() {
        panel.setLayout(new FlowLayout(FlowLayout.LEFT));
        panel.add(label);
        panel.setOpaque(true);
        label.setOpaque(false);
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,
                                                   boolean isSelected, boolean hasFocus, int row, int col) {

        // Безопасная строковая форма значения
        String text = (value == null) ? "" : value.toString();
        label.setText(text);

        // По умолчанию белый фон
        Color bg = Color.WHITE;

        // Обработка цветов для целой части (только для столбцов 0 и 1)
        if (col == 0 || col == 1) {
            try {
                double num = Double.parseDouble(text);
                int intPart = (int) Math.abs(num);
                if (intPart % 2 == 0) {
                    bg = Color.GREEN; // Чётная
                } else {
                    bg = Color.CYAN;  // Нечётная
                }
            } catch (NumberFormatException e) {
                bg = Color.WHITE;
            }
        } else {
            bg = Color.WHITE;
        }

        // Подсветка искомого значения (перекрывает обычный фон)
        if (needle != null && !needle.isEmpty() && needle.equals(text)) {
            bg = Color.RED;
        }

        // Если строка выделена системой, немного затемняем фон (чтобы выделение читалось)
        if (isSelected) {
            bg = bg.darker();
        }

        panel.setBackground(bg);
        return panel;
    }

    public void setNeedle(String needle) {
        this.needle = (needle == null) ? null : needle.trim();
    }
}
