import java.util.Scanner;
import java.util.List;
import java.util.Collections;
import java.util.Arrays;
import java.util.function.BiConsumer;

@FunctionalInterface
interface StringListFunction {
    String calculate(String[] stringList1, String[] stringList2);
}

public class AnagramCheck {
    static public void main(String[] arg) {

        // an anagrama is a word which have the same letters and the samen number of
        // them listen/silent
        try (Scanner myScanner = new Scanner(System.in);) {

            String[] word1List = myScanner.nextLine().split("");
            String[] word2List = myScanner.nextLine().split("");

            Arrays.sort(word1List);
            Arrays.sort(word2List);

            // Consumer<String[]> method = (w1) -> {n.equals(word2List)?
            if (word1List.length != word2List.length) {
                System.out.println("Are not Anagram");
            }

            // System.out.println("Yes"): System.out.println("No");};
            StringListFunction methodFuntionalInterfase = (w1, w2) -> w1.length == w2.length && Arrays.equals(w1,w2) ? "Yes" : "No";
            
            // BiConsumer<String[], String[]> method = (w1, w2) -> {
            //     if (Arrays.equals(w1,w2)) {
            //         System.out.println("Yes");
            //     }else{
            //         System.out.println("No");
            //     }
            // };

            //method.accept(word1List, word2List);

            System.out.println(methodFuntionalInterfase.calculate(word1List, word2List));

        } catch (Exception e) {
            throw e;
        }

    }
}
