import javax.swing.*;
import java.awt.*;

public class SortingVisualizer extends JFrame {
    private SortPanel sortPanel;
    private SortController controller;

    public SortingVisualizer() {
        setTitle("Sorting Visualizer");
        setSize(1000, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        sortPanel = new SortPanel();
        controller = new SortController(sortPanel);

        add(sortPanel, BorderLayout.CENTER);
        add(controller.getControlPanel(), BorderLayout.SOUTH);

        setVisible(true);
    }
}
