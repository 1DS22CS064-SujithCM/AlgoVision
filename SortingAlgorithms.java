import java.util.Arrays;

public class SortingAlgorithms {

    public static void bubbleSort(SortPanel p, int speed, StopChecker stop) {
        try {
            for (int i = 0; i < p.array.length - 1 && !stop.stop(); i++) {
                for (int j = 0; j < p.array.length - i - 1 && !stop.stop(); j++) {
                    p.setColor(j, 1); p.setColor(j + 1, 1); p.repaint(); Thread.sleep(speed);
                    if (p.array[j] > p.array[j + 1]) {
                        p.setColor(j, 2); p.setColor(j + 1, 2);
                        p.swap(j, j + 1); p.repaint(); Thread.sleep(speed);
                    }
                    p.resetColor(j); p.resetColor(j + 1);
                }
            }
        } catch (InterruptedException ignored) {}
    }

    public static void selectionSort(SortPanel p, int speed, StopChecker stop) {
        try {
            for (int i = 0; i < p.array.length - 1 && !stop.stop(); i++) {
                int min = i;
                for (int j = i + 1; j < p.array.length && !stop.stop(); j++) {
                    p.setColor(j, 1); p.setColor(min, 1); p.repaint(); Thread.sleep(speed);
                    if (p.array[j] < p.array[min]) min = j;
                    p.resetColor(j); p.resetColor(min);
                }
                p.swap(i, min); p.setColor(i, 3); p.repaint();
            }
        } catch (InterruptedException ignored) {}
    }

    public static void insertionSort(SortPanel p, int speed, StopChecker stop) {
        try {
            for (int i = 1; i < p.array.length && !stop.stop(); i++) {
                int key = p.array[i];
                int j = i - 1;
                while (j >= 0 && p.array[j] > key && !stop.stop()) {
                    p.setColor(j, 2);
                    p.array[j + 1] = p.array[j];
                    p.repaint(); Thread.sleep(speed);
                    p.resetColor(j);
                    j--;
                }
                p.array[j + 1] = key;
            }
        } catch (InterruptedException ignored) {}
    }

    public static void quickSort(SortPanel p, int low, int high, int speed, StopChecker stop) {
        if (low < high && !stop.stop()) {
            int pi = partition(p, low, high, speed, stop);
            quickSort(p, low, pi - 1, speed, stop);
            quickSort(p, pi + 1, high, speed, stop);
        }
    }

    private static int partition(SortPanel p, int low, int high, int speed, StopChecker stop) {
        int pivot = p.array[high];
        p.setColor(high, 1);
        int i = low - 1;
        try {
            for (int j = low; j < high && !stop.stop(); j++) {
                p.setColor(j, 1); p.repaint(); Thread.sleep(speed);
                if (p.array[j] < pivot) {
                    i++;
                    p.swap(i, j); p.repaint(); Thread.sleep(speed);
                }
                p.resetColor(j);
            }
        } catch (InterruptedException ignored) {}
        p.swap(i + 1, high);
        p.resetColor(high);
        return i + 1;
    }

    public static void mergeSort(SortPanel p, int l, int r, int speed, StopChecker stop) {
        if (l < r && !stop.stop()) {
            int mid = (l + r) / 2;
            mergeSort(p, l, mid, speed, stop);
            mergeSort(p, mid + 1, r, speed, stop);
            merge(p, l, mid, r, speed, stop);
        }
    }

    private static void merge(SortPanel p, int l, int mid, int r, int speed, StopChecker stop) {
        try {
            int n1 = mid - l + 1;
            int n2 = r - mid;

            int[] L = Arrays.copyOfRange(p.array, l, mid + 1);
            int[] R = Arrays.copyOfRange(p.array, mid + 1, r + 1);

            int i = 0, j = 0, k = l;
            while (i < n1 && j < n2 && !stop.stop()) {
                if (L[i] <= R[j]) {
                    p.array[k] = L[i++];
                } else {
                    p.array[k] = R[j++];
                }
                p.setColor(k, 2); p.repaint(); Thread.sleep(speed);
                p.resetColor(k);
                k++;
            }
            while (i < n1 && !stop.stop()) p.array[k++] = L[i++];
            while (j < n2 && !stop.stop()) p.array[k++] = R[j++];
        } catch (InterruptedException ignored) {}
    }

    public interface StopChecker {
        boolean stop();
    }
}
