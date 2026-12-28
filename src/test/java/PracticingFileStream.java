import java.io.FileInputStream;
import java.io.IOException;

public class PracticingFileStream {
    public static void main(String[] args) {
        
        try (FileInputStream fileStream = new FileInputStream("testFile.txt")){
            readFileStream(fileStream);
        } catch (IOException e) {
            // TODO: handle exception
        }

    }

    public static void readFileStream (FileInputStream file){

        int i; // Var for save the byte

        try {
            System.out.print(file.read());
            while ((i = file.read()) != -1){
                System.out.print((char) i);
            }
            
            
        } catch (IOException e) {
                System.err.println("cant be readed by: " + e);
        }
    }
}
