public class Shuffle {
  public static void main(String[] args) {
    
    // Hearts
    Card aceOfHearts = new Card(1, "Hearts");
    Card twoOfHearts = new Card(2, "Hearts");
    Card threeOfHearts = new Card(3, "Hearts");
    Card fourOfHearts = new Card(4, "Hearts");
    Card fiveOfHearts = new Card(5, "Hearts");
    Card sixOfHearts = new Card(6, "Hearts");
    Card sevenOfHearts = new Card(7, "Hearts");
    Card eightOfHearts = new Card(8, "Hearts");
    Card nineOfHearts = new Card(9, "Hearts");
    Card tenOfHearts = new Card(10, "Hearts");
    Card jackOfHearts = new Card(11, "Hearts");
    Card queenOfHearts = new Card(12, "Hearts");
    Card kingOfHearts = new Card(13, "Hearts");

    // Diamonds
    Card aceOfDiamonds = new Card(1, "Diamonds");
    Card twoOfDiamonds = new Card(2, "Diamonds");
    Card threeOfDiamonds = new Card(3, "Diamonds");
    Card fourOfDiamonds = new Card(4, "Diamonds");
    Card fiveOfDiamonds = new Card(5, "Diamonds");
    Card sixOfDiamonds = new Card(6, "Diamonds");
    Card sevenOfDiamonds = new Card(7, "Diamonds");
    Card eightOfDiamonds = new Card(8, "Diamonds");
    Card nineOfDiamonds = new Card(9, "Diamonds");
    Card tenOfDiamonds = new Card(10, "Diamonds");
    Card jackOfDiamonds = new Card(11, "Diamonds");
    Card queenOfDiamonds = new Card(12, "Diamonds");
    Card kingOfDiamonds = new Card(13, "Diamonds");

    // Clubs
    Card aceOfClubs = new Card(1, "Clubs");
    Card twoOfClubs = new Card(2, "Clubs");
    Card threeOfClubs = new Card(3, "Clubs");
    Card fourOfClubs = new Card(4, "Clubs");
    Card fiveOfClubs = new Card(5, "Clubs");
    Card sixOfClubs = new Card(6, "Clubs");
    Card sevenOfClubs = new Card(7, "Clubs");
    Card eightOfClubs = new Card(8, "Clubs");
    Card nineOfClubs = new Card(9, "Clubs");
    Card tenOfClubs = new Card(10, "Clubs");
    Card jackOfClubs = new Card(11, "Clubs");
    Card queenOfClubs = new Card(12, "Clubs");
    Card kingOfClubs = new Card(13, "Clubs");

    // Spades
    Card aceOfSpades = new Card(1, "Spades");
    Card twoOfSpades = new Card(2, "Spades");
    Card threeOfSpades = new Card(3, "Spades");
    Card fourOfSpades = new Card(4, "Spades");
    Card fiveOfSpades = new Card(5, "Spades");
    Card sixOfSpades = new Card(6, "Spades");
    Card sevenOfSpades = new Card(7, "Spades");
    Card eightOfSpades = new Card(8, "Spades");
    Card nineOfSpades = new Card(9, "Spades");
    Card tenOfSpades = new Card(10, "Spades");
    Card jackOfSpades = new Card(11, "Spades");
    Card queenOfSpades = new Card(12, "Spades");
    Card kingOfSpades = new Card(13, "Spades");
    
    CardList cardList = new CardList();
    
    // Hearts
    cardList.addCard(aceOfHearts);
    cardList.addCard(twoOfHearts);
    cardList.addCard(threeOfHearts);
    cardList.addCard(fourOfHearts);
    cardList.addCard(fiveOfHearts);
    cardList.addCard(sixOfHearts);
    cardList.addCard(sevenOfHearts);
    cardList.addCard(eightOfHearts);
    cardList.addCard(nineOfHearts);
    cardList.addCard(tenOfHearts);
    cardList.addCard(jackOfHearts);
    cardList.addCard(queenOfHearts);
    cardList.addCard(kingOfHearts);

    // Diamonds
    cardList.addCard(aceOfDiamonds);
    cardList.addCard(twoOfDiamonds);
    cardList.addCard(threeOfDiamonds);
    cardList.addCard(fourOfDiamonds);
    cardList.addCard(fiveOfDiamonds);
    cardList.addCard(sixOfDiamonds);
    cardList.addCard(sevenOfDiamonds);
    cardList.addCard(eightOfDiamonds);
    cardList.addCard(nineOfDiamonds);
    cardList.addCard(tenOfDiamonds);
    cardList.addCard(jackOfDiamonds);
    cardList.addCard(queenOfDiamonds);
    cardList.addCard(kingOfDiamonds);

    // Clubs
    cardList.addCard(aceOfClubs);
    cardList.addCard(twoOfClubs);
    cardList.addCard(threeOfClubs);
    cardList.addCard(fourOfClubs);
    cardList.addCard(fiveOfClubs);
    cardList.addCard(sixOfClubs);
    cardList.addCard(sevenOfClubs);
    cardList.addCard(eightOfClubs);
    cardList.addCard(nineOfClubs);
    cardList.addCard(tenOfClubs);
    cardList.addCard(jackOfClubs);
    cardList.addCard(queenOfClubs);
    cardList.addCard(kingOfClubs);

    // Spades
    cardList.addCard(aceOfSpades);
    cardList.addCard(twoOfSpades);
    cardList.addCard(threeOfSpades);
    cardList.addCard(fourOfSpades);
    cardList.addCard(fiveOfSpades);
    cardList.addCard(sixOfSpades);
    cardList.addCard(sevenOfSpades);
    cardList.addCard(eightOfSpades);
    cardList.addCard(nineOfSpades);
    cardList.addCard(tenOfSpades);
    cardList.addCard(jackOfSpades);
    cardList.addCard(queenOfSpades);
    cardList.addCard(kingOfSpades);
    
    cardList.printCards();
    
    cardList.shuffle();
    
    cardList.printCards();
  }
}
