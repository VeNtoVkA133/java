package progects.java;
import java.util.Scanner;

public class Lab5_odnomera {

    public static void main(String[] args) {
        int[] A = new int[5];
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < A.length; i++) {
            System.out.print("Введите " + (i + 1) + " элемент массива А:");
            A[i] = scanner.nextInt();
        }

        int[] B = new int[5];
        for (int i = 0; i < B.length; i++) {
            System.out.print("Введите " + (i + 1) + " элемент массива B:");
            B[i] = scanner.nextInt();
        }

        System.out.print("Ваш массив A: ");
        for (int num : A) {
            System.out.print(num + " ");
        }
        System.out.print("Ваш массив B: ");
        for (int num : B) {
            System.out.print(num + " ");
        }

        int A1 = scitatel(A);
        int B1 = scitatel(B);
        if (A1 > B1){
            System.out.print("В массиве А больше положительных элементов");
        }
        else if ( A1 < B1){
            System.out.print("В массиве B больше положительных элементов");
        }
        else
        {
                        System.out.print("В обоих массивах одинаковое количество положительных элементов");
        }

        int Badcount = 0;
        int CLength = A1+B1;
        int[] C = new int[CLength];
        for( int i = 0; i < A.length; i++)
        {
            if (A[i] <= 0)
            {
                Badcount++;
            }
            else
            {
                C[i - Badcount] = A[i];
            }
        }
                for( int i = A1 ; i < B.length + A1; i++)
        {
            if (B[i-A1] <= 0)
            {
                Badcount++;
            }
            else
            {
                C[i - Badcount + A1 - 1] = B[i-A1];
            }
        }
        System.out.print("Ваш массив c: ");
        for (int num : C) {
            System.out.print(num + " ");
        }
    }

    public static int scitatel(int[] A) {
        int x = 0;
        for (int i = 0; i < A.length; i++)
        {
            if (A[i] > 0)
            {
                x++;
            }
        }
        return x;
    }

}