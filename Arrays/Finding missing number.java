
public class Main {

    public static int missingNumber(int[] arr) {

        int n = arr.length;

        int expectedSum = n * (n + 1) / 2;

        int actualSum = 0;

        for (int i = 0; i < n; i++) {
            actualSum += arr[i];
        }

        return expectedSum - actualSum;
    }

    public static void main(String[] args) {

        int[] arr = {3, 0, 1};

        System.out.println("Missing Number: " + missingNumber(arr));
    }
}
