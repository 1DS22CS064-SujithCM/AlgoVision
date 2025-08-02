import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SortController {
    private SortPanel panel;
    private JPanel controlPanel;
    private JTextField inputField;
    private JComboBox<String> algorithmBox;
    private JSlider speedSlider;
    private JButton startButton, stopButton, resetButton;

    private volatile boolean sorting = false;
    private volatile boolean stopRequested = false;
    private int speed = 50;

    public SortController(SortPanel panel) {
        this.panel = panel;
        setupControls();
        panel.generateArray(30);
    }

    public JPanel getControlPanel() {
        return controlPanel;
    }

    private void setupControls() {
        controlPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));

        inputField = new JTextField("30", 5);

        algorithmBox = new JComboBox<>(new String[]{
            "Bubble Sort", "Selection Sort", "Insertion Sort", "Quick Sort", "Merge Sort"
        });

        // Updated: Fixed discrete values: 0, 25, 50, 75, 100
        speedSlider = new JSlider(0, 100, 50);
        speedSlider.setMajorTickSpacing(25);
        speedSlider.setPaintTicks(true);
        speedSlider.setPaintLabels(true);
        speedSlider.setSnapToTicks(true);
        speedSlider.addChangeListener(e -> speed = 100 - speedSlider.getValue());

        startButton = new JButton("Start");
        stopButton = new JButton("Stop");
        resetButton = new JButton("Reset");

        startButton.addActionListener(e -> {
            if (!sorting) {
                sorting = true;
                stopRequested = false;
                new Thread(this::startSorting).start();
            }
        });

        stopButton.addActionListener(e -> {
            stopRequested = true;
            sorting = false;
        });

        resetButton.addActionListener(e -> {
            if (!sorting) {
                try {
                    int size = Integer.parseInt(inputField.getText());
                    panel.generateArray(size);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Invalid number of blocks");
                }
            }
        });

        controlPanel.add(new JLabel("Blocks:"));
        controlPanel.add(inputField);
        controlPanel.add(new JLabel("Algorithm:"));
        controlPanel.add(algorithmBox);
        controlPanel.add(new JLabel("Speed:"));
        controlPanel.add(speedSlider);
        controlPanel.add(startButton);
        controlPanel.add(stopButton);
        controlPanel.add(resetButton);
    }

    private void startSorting() {
        String algo = (String) algorithmBox.getSelectedItem();
        Runnable algorithm = () -> {};

        switch (algo) {
            case "Bubble Sort" -> algorithm = () ->
                SortingAlgorithms.bubbleSort(panel, speed, () -> stopRequested);
            case "Selection Sort" -> algorithm = () ->
                SortingAlgorithms.selectionSort(panel, speed, () -> stopRequested);
            case "Insertion Sort" -> algorithm = () ->
                SortingAlgorithms.insertionSort(panel, speed, () -> stopRequested);
            case "Quick Sort" -> algorithm = () ->
                SortingAlgorithms.quickSort(panel, 0, panel.array.length - 1, speed, () -> stopRequested);
            case "Merge Sort" -> algorithm = () ->
                SortingAlgorithms.mergeSort(panel, 0, panel.array.length - 1, speed, () -> stopRequested);
        }

        algorithm.run();

        if (!stopRequested) {
            for (int i = 0; i < panel.array.length; i++) {
                panel.setColor(i, 3); // Mark as sorted
            }
            panel.repaint();
        }

        sorting = false;
    }
}
