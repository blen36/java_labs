package bsu.rfe.java.group9.lab2.Banko.varB1;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Запускаем приложение в потоке обработки событий Swing
        SwingUtilities.invokeLater(() -> {
            try {
                // Создаем и показываем главное окно приложения
                MainFrame frame = new MainFrame();
                frame.setVisible(true);
            } catch (Exception e) {
                System.err.println("Ошибка при запуске приложения: " + e.getMessage());
                e.printStackTrace();
            }
        });
    }
}