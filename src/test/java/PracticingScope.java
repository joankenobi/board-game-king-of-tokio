public class PracticingScope {
    public static void main(String[] args) {
    
       int x = 5;

       {

        int y = 6;
        
    }
    try {
        int z = 6;
        System.out.println(z);
        
    } catch (Exception e) {
        System.out.println("error de scope: " + e);
        
    }
    
    
    }

}
