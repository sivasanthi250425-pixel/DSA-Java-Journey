
import java.util.*;

public class Main {

    public static ArrayList<Integer> leaders(int[] arr) {

        ArrayList<Integer> result = new ArrayList<>();

        int n = arr.length;

        int max = arr[n - 1];

        result.add(max);

        for (int i = n - 2; i >= 0; i--) {

            if (arr[i] >= max) {

                result.add(arr[i]);

                max = arr[i];
            }
        }

        Collections.reverse(result);

        return result;
    }

    public static void main(String[] args) {

        int[] arr = {10, 22, 12, 3, 0, 6};

        System.out.println(leaders(arr));
    }
}
