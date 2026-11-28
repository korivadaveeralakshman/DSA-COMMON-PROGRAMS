public class SmallestElement {
    
    public static int findSmallest(int[] arr) {
        
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array must not be empty or null");
        }

        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i]; 
            }
        }

        return min;
    }

    public static void main(String[] args) {
    
        int[] numArr1 = {25, 14, 56, 15, 36, 56, 77, 18, 29, 49};
        int[] numArr2 = {-5, -1, -10, 0, 5};

        System.out.println("Test 1 - Smallest element: " + findSmallest(numArr1)); 
        System.out.println("Test 2 - Smallest element: " + findSmallest(numArr2)); 
    }
}