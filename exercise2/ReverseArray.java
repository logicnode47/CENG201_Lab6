/**
 * Name Surname: Furkan Bozkurt
 * Date: 23.11.2026
 */
package exercise2;

public class ReverseArray {
    public static void reverseArray(int[] arr, int left, int right) {

        //Stop when the indexes meet
        if (left >= right) {
            return;
        }
        //Swap the left and right elements
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;

        //Call the method again
        reverseArray(arr, left + 1, right - 1);
    }
    public static void displayArray(int[] arr) {

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("Original array:");
        displayArray(numbers);

        reverseArray(numbers, 0, numbers.length - 1);

        System.out.println("Reversed array:");
        displayArray(numbers);
    }
}
