import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.util.Scanner;
import java.io.IOException;

public class PracticingFile {
    public static void main(String[] args) {
    
        File myFile = new File("testFile.java");

        try {
            myFile.createNewFile();
            System.out.println("file created");
        } catch (IOException e) {
            System.out.println("file not created by the error: " + e);
        }   
    
        writeFile(myFile);
        ReadFile(myFile);

        myFile.delete();
        
    }

    public static void writeFile(File file){

        try {
            
            if(file.canWrite()){
                FileWriter myFileWriter = new FileWriter(file, true);
                myFileWriter.write(" yo escribí /n este texto"); 
                myFileWriter.close();
                System.out.println("file writed");
            };
            
        } catch (IOException e) {
            System.out.println("file did not write");
        }

    };

    public static void ReadFile(File file){

        try (Scanner myScanner = new Scanner(file)){
            
            while(myScanner.hasNextLine()){
                String data = myScanner.nextLine();
                System.out.println(data);
            };
            
        } catch (IOException e) {
            System.out.println("file did not readed");
        }

    };


    
}
