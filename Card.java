
public class Card {
  public int cardValue;
  public String cardType;
  
  public Card(int cardValue, String cardType) {
    this.cardValue = cardValue;
    this.cardType = cardType;
  }
  
  public void setCard(int cardValue, String cardType) {
    this.cardValue = cardValue;
    this.cardType = cardType;
  }
  
  public String getCard() {
    return Integer.toString(cardValue) + " of " + cardType;
  }
}
