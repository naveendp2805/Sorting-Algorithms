import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] originalArray = null;

        while(true) {

            System.out.println("===== SORTING ALGORITHMS =====");
            System.out.println("1. Bubble Sort");
            System.out.println("2. Selection Sort");
            System.out.println("3. Insertion Sort");
            System.out.println("4. Merge Sort");
            System.out.println("5. Quick Sort");
            System.out.println("6: Heap Sort");
            System.out.println("7. Exit");

            System.out.print("\nChoose Sorting Algorithm: ");
            int choice = sc.nextInt();

            //Exit
            if(choice == 7) {
                System.out.println("Exiting....");
                break;
            }

            //Invalid Option
            if(choice < 1 || choice > 6) {
                System.out.println("Invalid choice!");
                continue;
            }

            boolean newArray = true;

            if(originalArray != null) {
                System.out.println("\n1. Use Same Array");
                System.out.println("2. Enter Different Array");

                System.out.print("Choose an option: ");
                int arrayChoice = sc.nextInt();

                if(arrayChoice == 1) {
                    newArray = false;
                } else if(arrayChoice != 2) {
                    System.out.println("Invalid choice!");
                    continue;
                }
            }

            if(newArray) {
                System.out.print("Enter Array Size: ");
                int n = sc.nextInt();

                if (n <= 0) {
                    System.out.println("Array size must be positive.");
                    continue;
                }

                originalArray = new int[n];

                System.out.println("Enter Array Elements:");
                for (int i = 0; i < n; i++) {
                    originalArray[i] = sc.nextInt();
                }
            }

            int[] arr = originalArray.clone();
            int n = arr.length;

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

                case 4:
                    MergeSort.mergeSort(arr, 0, n-1);

                    System.out.println("\nAlgorithm: Merge Sort");

                    displayComplexity(
                            "O(n log n)",
                            "O(n log n)",
                            "O(n log n)",
                            "O(n)"
                    );
                    break;

                case 5:
                    QuickSort.quickSort(arr, 0, n-1);

                    System.out.println("\nAlgorithm: Quick Sort");

                    displayComplexity(
                            "O(n log n)",
                            "O(n log n)",
                            "O(n^2)",
                            "O(log n) average, O(n) worst"
                    );
                    break;

                case 6:
                    HeapSort.heapSort(arr, n);

                    System.out.println("\nAlgorithm: Heap Sort");

                    displayComplexity(
                            "O(n log n)",
                            "O(n log n)",
                            "O(n log n)",
                            "O(log n)"
                    );
                    break;

            }

            System.out.print("\nSorted Array: ");
            displayArray(arr);
        }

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
