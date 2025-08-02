import javax.swing.*;
import java.awt.*;

public class SortPanel extends JPanel {
    public int[] array;
    public int[] colorIndex;
    public final Color[] COLORS = {Color.CYAN, Color.RED, Color.ORANGE, Color.GREEN};
    public int barWidth = 20;

    public SortPanel() {
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(950, 480));
    }

    public void generateArray(int size) {
        array = new int[size];
        colorIndex = new int[size];
        barWidth = Math.max(5, 900 / size);
        for (int i = 0; i < size; i++) {
            array[i] = (int) (Math.random() * 400 + 50);
            colorIndex[i] = 0;
        }
        repaint();
    }

    public void setColor(int i, int color) {
        if (i >= 0 && i < colorIndex.length) colorIndex[i] = color;
    }

    public void resetColor(int i) {
        if (i >= 0 && i < colorIndex.length) colorIndex[i] = 0;
    }

    public void swap(int i, int j) {
        int tmp = array[i];
        array[i] = array[j];
        array[j] = tmp;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (array == null) return;

        for (int i = 0; i < array.length; i++) {
            g.setColor(COLORS[colorIndex[i]]);
            g.fillRect(i * barWidth + 25, 450 - array[i], barWidth - 2, array[i]);
            g.setColor(Color.BLACK);
            g.drawRect(i * barWidth + 25, 450 - array[i], barWidth - 2, array[i]);
        }
    }
}
