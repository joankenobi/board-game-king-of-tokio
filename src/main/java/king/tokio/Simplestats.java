package king.tokio;

public class Simplestats {

    protected static int statsPoints;
    protected static int maxStats;


    public Simplestats(int initialStats){
        if (validationInit(initialStats)){
            statsPoints = initialStats;
            System.out.println("init stats is " + statsPoints);
        }
    }

    //behavior

    public boolean validationInit(int initialStats){
        return initialStats > 0;
    }

    public static void takeStatsPoints (int pointsTaked){
        if (pointsTaked < statsPoints) {
            statsPoints -= pointsTaked;
        } else {
            statsPoints = 0;
        }
    }

        public void recoveryStats(int recover){
        if (statsPoints + recover > maxStats ){
            statsPoints = maxStats;
        } else{
            statsPoints += recover;
        }
    }

    //getter
    public int getStatsPoints(){
        return statsPoints;
    }
}
