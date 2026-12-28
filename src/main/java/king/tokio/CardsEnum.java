package king.tokio;
import king.tokio.CardsActions;

public enum CardsEnum implements CardsActions{ //the implementations is forced
    
    

    
    
// constants
RECOVERY_HEAL_CARD("This card cure a player"){
    @Override
    public void recoverHealt(Player player, int recoveryStats){
        player.healPoints.recoveryStats(recoveryStats);
    };


};
    
// attributes
private String description;

private CardsEnum(String description) {
    this.description = description;
}

@Override
public void defendPlayer(Player player) {
    // default implementation
}

@Override
public void saveCard() {
    // default implementation
}

@Override
public void discardCard() {
    // default implementation
}

@Override
public void hitPlayer(Player player) {
    // default implementation
}

@Override
public void moveMepple(Mepple mepple) {
    // default implementation
}

@Override
public void executeEveryTurn() {
    // default implementation
}

@Override
public void executeOnlyOneTime() {
    // default implementation
}

@Override
public void pickACard() {
    // default implementation
}
}

