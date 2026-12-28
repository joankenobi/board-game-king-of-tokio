package king.tokio;
import king.tokio.Mepple;
import king.tokio.Player;

public interface CardsActions {
    
    /*
    - the cards can:
        - move meple
        - recover life
        - execute every turn
        - execute only one time
        - be discarted
        - be saved
        - hit a player
        - defend a player
        - be picked

    */
   void moveMepple(Mepple mepple);
   void recoverHealt(Player player, int recoveryStats);
   void executeOnlyOneTime();
   void executeEveryTurn();
   void discardCard();
   void saveCard();
   void hitPlayer(Player player);
   void defendPlayer(Player player);
   void pickACard();


}
