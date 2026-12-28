package king.tokio;

import java.util.Arrays;
import java.util.List;

public class Dice {

    String[] faces;
    
    public Dice(int faces){
        this.faces = new String[faces];
    };

    public String roll(){
        int n = (int) (Math.random()*(this.faces.length + 1));
        return this.faces[n];
    }

}
