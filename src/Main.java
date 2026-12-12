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
        int[] inputArray3 = {1000, 3000, 6000, 9000, 4500};
        for (int i = 0; i < inputArray3.length; i++) {
            if (inputArray3[i] >= 5000) {
                boolean bonus = true;
                System.out.println("Бонусы выше 5000: " + inputArray3[i]);
            } else {
                boolean bonus = false;
            }
        }
        int[] outputArray3 = {6000, 9000};

        System.out.println(Arrays.toString(inputArray3));
        System.out.println(Arrays.toString(outputArray3));

        System.out.println("Задача 4.");
        int[] inputArray4 = {5700, 3200, -300, 700, 7600};
        System.out.println(Arrays.toString(inputArray4));
        boolean[] outputArray4 = new boolean[] {true};
        for (int i = 0; i < inputArray4.length; i++) {
            if (inputArray4[i] < 0) {
                boolean credit = false;
                outputArray4 = new boolean[]{credit};
                System.out.println(Arrays.toString(outputArray4));
                break;
            } else {
                System.out.println(Arrays.toString(outputArray4));
            }
        }

        System.out.println("Задача 5.");
        int[] inputArray5 = {20000, -10000, 0, 15000, -3000};
        int[] outputArray5 = new int[0];
        int i1 = 0;
        for (int i = 0; i < inputArray5.length; i++) {
            if (inputArray5[i] > 0) {
                i1++;
            }
        }
        System.out.println(Arrays.toString(inputArray4));
        System.out.println("outputArray5: " + i1 + " месяца были рентабельными");
    }
}