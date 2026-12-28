package king.tokio;
import king.tokio.HealStats;
import king.tokio.StartsStats;

public class Player {
    // number id for controller the players numbers
    // name
    // heal points
    // ernegy points
    // hands cards relation for cards in the hands
    // discards card relation for cards discarted
    // cards effects actives
    // turns played
    // firts player

    private final int number;
    private final String name;
    public HealStats healPoints;
    public StartsStats startPoints;

    public Player(int number, String name){
        this.number = number;
        this.name = name;
        this.healPoints = new HealStats(10);
        this.startPoints = new StartsStats();
    };

    public String getName() {
        return name;
    }

    
}
