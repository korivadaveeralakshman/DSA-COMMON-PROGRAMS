public class Solution {
    
    public static int findLargest(int[] numbers) {
    
        int max = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i]; 
            }
        }
        
        return max;
    }

    public static void main(String[] args) {
        
        int[] array1 = {3, 7, 2, 9, 5};
        System.out.println("Largest element: " + findLargest(array1)); 

        int[] array2 = {-10, -3, -45, -2, -8};
        System.out.println("Largest element: " + findLargest(array2)); 
    }
}