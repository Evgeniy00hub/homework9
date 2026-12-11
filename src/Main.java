import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1.");
        int[] inputArray1 = {10000, 12000, 15000, 17500, 20000};
        int[] outputArray1 = new int[4];

        int sum = 0; //определим сумму выплат
        for (int i = 0; i < inputArray1.length; i++) {
            sum = sum + inputArray1[i];
            }
        outputArray1[0] = sum; //сумму нашли и присвоили ее значение первому индексу массива outputArray1

        int max = 0; // определим максимальную из выплат
        for (int i = 0; i < inputArray1.length; i++) {
            if (inputArray1[i] > max) {
                max = inputArray1[i]; // макс. значение
            }
        }
        outputArray1[1] = max; // присвоили макс. значение второму индексу массива outputArray1

        int min = 1000000; // определим минимальную из выплат
        for (int i = 0; i < inputArray1.length; i++) {
            if (inputArray1[i] < min) {
                min = inputArray1[i]; // минимальное значение
            }
        }
        outputArray1[2] = min; // присвоили минимальное значение третьему индексу массива outputArray1

        int mean = sum / inputArray1.length; // считаем среднее значение: делим уже известную нам сумму
        //на длину массива
        outputArray1[3] = mean; // присвоили среднее значение последнему индексу массива outputArray1

        System.out.println(Arrays.toString(inputArray1));
        System.out.println(Arrays.toString(outputArray1));

        System.out.println("Задача 2.");
        double[] inputArray2 = {80000, 90000, 65000, 77000, 100000};
        double[] outputArray2 = new double[5];

        for (int i = 0; i < inputArray2.length; i++) {
           outputArray2[i] = inputArray2[i] * 0.13;
        }

        System.out.println(Arrays.toString(inputArray2));
        System.out.println(Arrays.toString(outputArray2));

        System.out.println("Задача 3.");
    }
}