
import java.util.*;

public class Main {

    public static int[] rearrangeArray(int[] arr) {

        ArrayList<Integer> positive = new ArrayList<>();
        ArrayList<Integer> negative = new ArrayList<>();

        // Separate positive and negative elements
        for (int num : arr) {

            if (num > 0) {
                positive.add(num);
            } else {
                negative.add(num);
            }
        }

        int[] result = new int[arr.length];

        int i = 0;
        int p = 0;
        int n = 0;

        // Add positive and negative alternately
        while (p < positive.size() && n < negative.size()) {

            result[i] = positive.get(p);
            p++;
            i++;

            result[i] = negative.get(n);
            n++;
            i++;
        }

        // Add remaining positive elements
        while (p < positive.size()) {

            result[i] = positive.get(p);
            p++;
            i++;
        }

        // Add remaining negative elements
        while (n < negative.size()) {

            result[i] = negative.get(n);
            n++;
            i++;
        }

        return result;
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, -3, -4, -5, 6};

        System.out.println(Arrays.toString(rearrangeArray(arr)));
    }
}
