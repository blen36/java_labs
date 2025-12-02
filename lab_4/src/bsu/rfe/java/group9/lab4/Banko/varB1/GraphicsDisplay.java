package bsu.rfe.java.group9.lab4.Banko.varB1;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;

/**
 * Вариант B:
 *  - Маркер: «звёздочка» 11×11 с центром в точке.
 *  - Линия: толстый пунктир-«кирпичики».
 *  - Подсветка маркера по условию: цифры в записи y идут последовательно по возрастанию.
 *  - Сетка: шаг 1/10 диапазона по X и Y.
 */
@SuppressWarnings("serial")
public class GraphicsDisplay extends JPanel {

    private Double[][] graphicsData;

    private boolean showAxis = true;
    private boolean showMarkers = true;
    private boolean showGrid = false;

    private double minX, maxX, minY, maxY;
    private double scale;

    private static final int MARKER_SIZE   = 11;                  // 11×11
    private static final int MARKER_RADIUS = (MARKER_SIZE - 1)/2; // 5

    public GraphicsDisplay() { setBackground(Color.WHITE); }

    public void showGraphics(Double[][] data) { this.graphicsData = data; repaint(); }
    public void setShowAxis(boolean v)   { this.showAxis = v; repaint(); }
    public void setShowMarkers(boolean v){ this.showMarkers = v; repaint(); }
    public void setShowGrid(boolean v)   { this.showGrid = v; repaint(); }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (graphicsData == null || graphicsData.length == 0) return;

        // Границы данных
        minX = maxX = graphicsData[0][0];
        minY = maxY = graphicsData[0][1];
        for (int i = 1; i < graphicsData.length; i++) {
            double x = graphicsData[i][0], y = graphicsData[i][1];
            if (x < minX) minX = x; if (x > maxX) maxX = x;
            if (y < minY) minY = y; if (y > maxY) maxY = y;
        }
        if (maxX - minX == 0) { maxX += 1; minX -= 1; }
        if (maxY - minY == 0) { maxY += 1; minY -= 1; }

        double scaleX = getWidth()  / (maxX - minX);
        double scaleY = getHeight() / (maxY - minY);
        scale = Math.min(scaleX, scaleY);

        // Центрирование
        if (scale == scaleX) {
            double ySpace = getHeight() / scale;
            double extra = (ySpace - (maxY - minY)) / 2.0;
            maxY += extra; minY -= extra;
        } else {
            double xSpace = getWidth() / scale;
            double extra = (xSpace - (maxX - minX)) / 2.0;
            maxX += extra; minX -= extra;
        }

        Graphics2D canvas = (Graphics2D) g;
        canvas.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        if (showGrid) paintGrid(canvas);
        if (showAxis) paintAxis(canvas);
        paintGraphLine(canvas);
        if (showMarkers) paintMarkers(canvas);
    }

    private Point2D.Double xyToPoint(double x, double y) {
        double dx = (x - minX) * scale;
        double dy = (maxY - y) * scale; // инверсия Y
        return new Point2D.Double(dx, dy);
    }

    // ===== СЕТКА 1/10 диапазона =====
    private void paintGrid(Graphics2D c) {
        Stroke oldS = c.getStroke();
        Paint  oldP = c.getPaint();
        c.setStroke(new BasicStroke(1f));
        c.setPaint(new Color(220, 220, 220));

        double stepX = (maxX - minX) / 10.0;
        double stepY = (maxY - minY) / 10.0;

        for (double x = minX; x <= maxX + 1e-12; x += stepX) {
            Point2D.Double p1 = xyToPoint(x, minY);
            Point2D.Double p2 = xyToPoint(x, maxY);
            c.draw(new Line2D.Double(p1, p2));
        }
        for (double y = minY; y <= maxY + 1e-12; y += stepY) {
            Point2D.Double p1 = xyToPoint(minX, y);
            Point2D.Double p2 = xyToPoint(maxX, y);
            c.draw(new Line2D.Double(p1, p2));
        }

        c.setStroke(oldS); c.setPaint(oldP);
    }

    private void paintAxis(Graphics2D c) {
        Stroke oldS = c.getStroke();
        Paint  oldP = c.getPaint();
        c.setStroke(new BasicStroke(1.5f));
        c.setPaint(Color.BLACK);

        if (minX <= 0 && maxX >= 0) {
            Point2D.Double t = xyToPoint(0, maxY);
            Point2D.Double b = xyToPoint(0, minY);
            c.draw(new Line2D.Double(t, b));
        }
        if (minY <= 0 && maxY >= 0) {
            Point2D.Double l = xyToPoint(minX, 0);
            Point2D.Double r = xyToPoint(maxX, 0);
            c.draw(new Line2D.Double(l, r));
        }

        c.setStroke(oldS); c.setPaint(oldP);
    }

    // ===== ЛИНИЯ:=====
    private void paintGraphLine(Graphics2D c) {
        Stroke oldS = c.getStroke();
        Paint oldP = c.getPaint();

        // Толщина линии
        float lineWidth = 4f;

        // Паттерн: длинный, короткий, короткий, длинный, длинный
        // со вставками пробелов между ними
        float[] dashPattern = {
                30f, 10f,
                10f, 10f,
                30f, 10f,
                10f, 10f,
                30f, 10f
        };

        BasicStroke dashed = new BasicStroke(
                lineWidth, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER,
                10f, dashPattern, 0f
        );

        c.setStroke(dashed);
        c.setPaint(Color.BLACK);

        // Построение линии
        GeneralPath path = new GeneralPath();
        for (int i = 0; i < graphicsData.length; i++) {
            Point2D.Double p = xyToPoint(graphicsData[i][0], graphicsData[i][1]);
            if (i == 0) path.moveTo(p.getX(), p.getY());
            else path.lineTo(p.getX(), p.getY());
        }
        c.draw(path);

        c.setStroke(oldS);
        c.setPaint(oldP);
    }



    // ===== МАРКЕР: «звёздочка» 11×11, центр в точке =====
    private void paintMarkers(Graphics2D c) {
        Stroke oldS = c.getStroke();
        Paint  oldP = c.getPaint();

        // Тонкие штрихи у «лучей» звезды
        c.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_MITER));

        for (Double[] pt : graphicsData) {
            double x = pt[0], y = pt[1];
            Point2D.Double center = xyToPoint(x, y);

            boolean highlight = areDigitsStrictlyIncreasing(y);
            c.setPaint(highlight ? Color.RED : Color.BLACK);

            int cx = (int)Math.round(center.x);
            int cy = (int)Math.round(center.y);

            // 4 осевых луча
            c.draw(new Line2D.Double(cx - MARKER_RADIUS, cy, cx + MARKER_RADIUS, cy)); // горизонталь
            c.draw(new Line2D.Double(cx, cy - MARKER_RADIUS, cx, cy + MARKER_RADIUS)); // вертикаль

            // 4 диагональных луча
            c.draw(new Line2D.Double(cx - MARKER_RADIUS, cy - MARKER_RADIUS, cx + MARKER_RADIUS, cy + MARKER_RADIUS));
            c.draw(new Line2D.Double(cx - MARKER_RADIUS, cy + MARKER_RADIUS, cx + MARKER_RADIUS, cy - MARKER_RADIUS));

            // маленькая точка в центре для акцента
            c.fill(new Rectangle2D.Double(cx - 1, cy - 1, 3, 3));
        }

        c.setStroke(oldS); c.setPaint(oldP);
    }

    /**
     * Условие: все цифры в строковом представлении y идут последовательно по возрастанию.
     * (Извлекаем только цифры; для каждой пары b == a + 1).
     */
    /**
     * Условие: все цифры в строковом представлении y идут последовательно по возрастанию.
     * (Извлекаем только цифры; для каждой пары b == a + 1).
     */
    private boolean areDigitsStrictlyIncreasing(Double value) {
        if (value == null) return false;

        // Получаем абсолютное значение и преобразуем в строку без научной нотации
        double absValue = Math.abs(value);
        String s = String.format("%.10f", absValue).replace(",", ".");

        // Убираем лишние нули в конце и точку
        s = s.replaceAll("0*$", "").replaceAll("\\.$", "");

        StringBuilder digits = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isDigit(ch)) digits.append(ch);
        }

        String d = digits.toString();
        if (d.length() < 2) return false;

        for (int i = 0; i < d.length() - 1; i++) {
            int a = d.charAt(i) - '0';
            int b = d.charAt(i + 1) - '0';
            if (b != a + 1) return false;
        }
        return true;
    }

}
