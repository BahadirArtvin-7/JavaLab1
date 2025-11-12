import java.util.Random;

public class Main {

    // Вычисление элемента матрицы по заданной формуле
    static double calcElement(long c, float x) {

        if (c == 16) {
            double t = Math.tan(x);
            double root = Math.cbrt(t);
            double cos = Math.cos(root);
            return Math.atan(cos);
        }

        else if (c == 3 || c == 4 || c == 6 || c == 7
                || c == 10 || c == 12 || c == 15 || c == 18) {

            double exponent = 3.0 / (4.0 - x);
            double inner = Math.pow(x, exponent);
            double twoInner = 2.0 * inner;
            double squared = twoInner * twoInner;
            return Math.cos(squared);
        }

        else {
            double exp = Math.exp(x / 3.0);
            double div = exp / 2.0;
            return div * div * div;
        }
    }

    // Печать матрицы с форматированием чисел
    static void printMatrix(double[][] q) {
        for (double[] row : q) {
            for (double value : row) {
                System.out.printf("%10.5f", value);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        // Массив c из 17 целых чисел (от 3 до 19)
        long[] c = new long[17];
        for (int i = 0; i < c.length; i++) {
            c[i] = i + 3;
        }

        // Массив x из 19 случайных чисел (от -4.0 до 5.0)
        float[] x = new float[19];
        Random random = new Random();
        for (int i = 0; i < x.length; i++) {
            x[i] = -4.0f + random.nextFloat() * 9.0f;
        }

        // Двумерный массив q размером 17x19
        double[][] q = new double[c.length][x.length];

        // Заполнение матрицы по формулам
        for (int i = 0; i < c.length; i++) {
            for (int j = 0; j < x.length; j++) {
                q[i][j] = calcElement(c[i], x[j]);
            }
        }

        // Вывод результата
        printMatrix(q);
    }
}