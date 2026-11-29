import java.util.ArrayList;
import java.util.Random;

public class CardList {
  
  private ArrayList<Card> cards;
  
  public CardList() {
    cards = new ArrayList<Card>();
  }
  
  public void addCard(Card currentCard) {
    cards.add(currentCard);
  }
  
  public Card getCard(int i) {
    return cards.get(i);
  }
  
  public int getSize() {
    return cards.size();
  }
  
  public void shuffle() {
    Random rand = new Random();
    
    for (int i = cards.size() - 1; i >= 1; --i) {
      int j = rand.nextInt(i + 1);
      Card temp = cards.get(i);
      cards.set(i, cards.get(j));
      cards.set(j, temp);
    }
  }
  
  public void printCards() {
    for (int i = 0; i < cards.size(); ++ i) {
      System.out.println(cards.get(i).getCard());
    }
  }
}
