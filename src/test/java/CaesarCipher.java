import java.util.Scanner;

public class CaesarCipher {
    public static void main(String[] arg){

        try(Scanner mySc=new Scanner(System.in)) {
            
            String imput=mySc.nextLine();
            //int shift= Integer.parseInt(imput);
            int shift= Integer.parseInt(mySc.nextLine().trim());
            
            char[] charSplitImp = imput.toLowerCase().toCharArray();
            String cipher="";

            for(char let:charSplitImp){
                if (let == ' ') {
                    continue;
                }
                char newC = (char) (let +  shift) <= 'z'? (char) (let +  shift) : (char) (let +  shift - 'z'+ 'a' - 1);
                cipher = cipher + String.valueOf(newC);
            }

            System.err.println(cipher);

            
        } catch (Exception e) {
            throw e;
        }
            


    }
}
