import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== SORTING ALGORITHMS =====");
        System.out.println("1. Bubble Sort");
        System.out.println("2. Selection Sort");
        System.out.println("3. Insertion Sort");

        System.out.print("\nChoose Sorting Algorithm: ");
        int choice = sc.nextInt();

        System.out.print("Enter Array Size: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Array size must be positive.");
            sc.close();
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter Array Elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("\nOriginal Array: ");
        displayArray(arr);

        switch (choice) {

            case 1:
                BubbleSort.bubbleSort(arr, n);

                System.out.println("\nAlgorithm: Bubble Sort");
                displayComplexity(
                        "O(n)",
                        "O(n^2)",
                        "O(n^2)",
                        "O(1)"
                );
                break;

            case 2:
                SelectionSort.selectionSort(arr, n);

                System.out.println("\nAlgorithm: Selection Sort");
                displayComplexity(
                        "O(n^2)",
                        "O(n^2)",
                        "O(n^2)",
                        "O(1)"
                );
                break;

            case 3:
                InsertionSort.insertionSort(arr, n);

                System.out.println("\nAlgorithm: Insertion Sort");
                displayComplexity(
                        "O(n)",
                        "O(n^2)",
                        "O(n^2)",
                        "O(1)"
                );
                break;

            default:
                System.out.println("Invalid choice!");
                sc.close();
                return;
        }

        System.out.print("\nSorted Array: ");
        displayArray(arr);

        sc.close();
    }

    // Display array elements
    public static void displayArray(int[] arr) {

        for (int num : arr) {
            System.out.print(num + " ");
        }

        System.out.println();
    }

    // Display time and space complexities
    public static void displayComplexity(
            String best,
            String average,
            String worst,
            String space) {

        System.out.println("\nTime & Space Complexity:");
        System.out.println("Best Case  : " + best);
        System.out.println("Average    : " + average);
        System.out.println("Worst Case : " + worst);
        System.out.println("Space      : " + space);
    }
}
