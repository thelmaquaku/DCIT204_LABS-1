import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);

        // 1. Get array size
        System.out.print("Enter array size: ");
        int size= scanner.nextInt();
        int[] arr= new int[size];

        // 2. Get array elements
        for (int i = 0; i < size; i++) {
            System.out.print("Enter array element: " + (i+1) + ": ");
            arr[i]= scanner.nextInt();
        }

        // 3. Get target
        System.out.print("Enter target value: ");
        int target= scanner.nextInt();

        // 4. Linear Search
        int linearResult = Algorithms.linearSearch(arr, target);

        // 5. sort for Binary Search
        int[] sortedArr= arr.clone();
        Arrays.sort(sortedArr);
        int binaryResult = Algorithms.binarySearch(sortedArr, target);

        // 6. Output results
        System.out.printf("Linear search result: %d\n", linearResult);
        if (linearResult != -1) {
            System.out.println("Found at index: " + linearResult);
        }
        else {
            System.out.println("Not found");
        }
        System.out.println("Binary search result: %d/n");
        if (binaryResult != -1) {
            System.out.println("Found at index: " + binaryResult + "(Sorted array)");
        }
        else {
            System.out.println("Not found");
        }
        scanner.close();
    }
}