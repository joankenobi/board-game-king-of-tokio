import java.util.Scanner;
import java.util.Arrays;
import java.util.Collections;
import java.util.stream.Collectors;
import java.util.List;
import java.util.ArrayList;
public class GetUnique {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) numbers[i] = Integer.parseInt(sc.nextLine().trim());

        // Count and print unique numbers
        var arrayNumbers = Arrays.stream(numbers).boxed().collect(Collectors.toList());
        var setNumbers = Arrays.stream(numbers).boxed().collect(Collectors.toSet());
        int uniques=0;
        for(int u =0, v=0; u < setNumbers.size() ; u++ ){
            int f = Collections.frequency(arrayNumbers, setNumbers.toArray()[u]);
            if (f==1) {
                v++;
            }
            uniques=v;
        };
        System.out.println("Unique: " + uniques);
    }
}

