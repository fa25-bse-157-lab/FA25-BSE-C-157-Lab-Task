public abstract class FlashCardSet extends LearningContent {
	//FIELDS
	private String cards;

	//CONSTRUCTORS
	public FlashCardSet(){
		this(new FlashCard(), new FlashCard(), new FlashCard());
	}

	public FlashCardSet(FlashCard card1, FlashCard card2, FlashCard card3){
		super();
		this.card1 = card1;
		this.card2 = card2;
		this.card3 = card3;
	}

	//DEFINITIONS OF ABSTRACT METHODS
	@Override
	public void calculatePoints(){
		if (isFinished())
			setPoints(getPoints() + 1);
	}

	//toString METHOD
	@Override
	public String toString(){
		return String.format("-----Flash Card Set-----\n%s\n%s\n%s", card1, card2, card3);
	}
}