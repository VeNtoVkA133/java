package progects.java;
import java.util.Scanner;

public class Lab6_Dvymerni {
    
    public static void main(String[] args) {
        int n = 5; // порядок матрицы
        int[][] matrix = new int[n][n];
        
        // Ввод матрицы
        inputMatrix(matrix);
        
        // Вывод матрицы
        System.out.println("\nВведенная матрица:");
        printMatrix(matrix);
        
        // Проверка на магический квадрат
        if (isMagicSquare(matrix)) {
            System.out.println("V Это МАГИЧЕСКИЙ КВАДРАТ!");
        } else {
            System.out.println("X Это НЕ магический квадрат");
        }
    }
    
    
    //Метод для ввода матрицы с клавиатуры

    public static void inputMatrix(int[][] matrix) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите элементы матрицы " + matrix.length + "x" + matrix.length + ":");
        
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.printf("Элемент [%d][%d]: ", i, j);
                matrix[i][j] = scanner.nextInt();
            }
        }
        scanner.close();
    }
    
    //Метод для проверки, является ли матрица магическим квадратом

    public static boolean isMagicSquare(int[][] matrix) {
        int n = matrix.length;
        
        // 1. Проверка, что используются числа от 1 до n^2
        if (!containsNumbers1ToNSquared(matrix)) {
            System.out.println("Ошибка: матрица должна содержать числа от 1 до " + (n*n));
            return false;
        }
        
        // 2. Вычисление магической суммы
        int magicSum = n * (n * n + 1) / 2;
        System.out.println("Магическая сумма: " + magicSum);
        
        // 3. Проверка сумм строк
        System.out.println("\nПроверка сумм строк:");
        for (int i = 0; i < n; i++) {
            int rowSum = 0;
            for (int j = 0; j < n; j++) {
                rowSum += matrix[i][j];
            }
            System.out.printf("Строка %d: сумма = %d %s\n", 
                i, rowSum, (rowSum == magicSum ? "V" : "X"));
            if (rowSum != magicSum) {
                return false;
            }
        }
        
        // 4. Проверка сумм столбцов
        System.out.println("\nПроверка сумм столбцов:");
        for (int j = 0; j < n; j++) {
            int colSum = 0;
            for (int i = 0; i < n; i++) {
                colSum += matrix[i][j];
            }
            System.out.printf("Столбец %d: сумма = %d %s\n", 
                j, colSum, (colSum == magicSum ? "V" : "X"));
            if (colSum != magicSum) {
                return false;
            }
        }
        
        // 5. Проверка главной диагонали
        int mainDiagonalSum = 0;
        for (int i = 0; i < n; i++) {
            mainDiagonalSum += matrix[i][i];
        }
        System.out.printf("\nГлавная диагональ: сумма = %d %s\n", 
            mainDiagonalSum, (mainDiagonalSum == magicSum ? "V" : "X"));
        if (mainDiagonalSum != magicSum) {
            return false;
        }
        
        // 6. Проверка побочной диагонали
        int secondaryDiagonalSum = 0;
        for (int i = 0; i < n; i++) {
            secondaryDiagonalSum += matrix[i][n - 1 - i];
        }
        System.out.printf("Побочная диагональ: сумма = %d %s\n", 
            secondaryDiagonalSum, (secondaryDiagonalSum == magicSum ? "V" : "X"));
        if (secondaryDiagonalSum != magicSum) {
            return false;
        }
        
        return true;
    }
    
    
     //Проверка, что матрица содержит все числа от 1 до n^2
    
    public static boolean containsNumbers1ToNSquared(int[][] matrix) {
        int n = matrix.length;
        boolean[] found = new boolean[n * n + 1];
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int num = matrix[i][j];
                if (num < 1 || num > n * n || found[num]) {
                    return false; // Число вне диапазона или повторяется
                }
                found[num] = true;
            }
        }
        
        // Проверяем, что все числа от 1 до n^2 найдены
        for (int i = 1; i <= n * n; i++) {
            if (!found[i]) {
                return false;
            }
        }
        
        return true;
    }
    
    
    //Метод для вывода матрицы

    public static void printMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.printf("%3d", matrix[i][j]);
            }
            System.out.println();
        }
    }
}