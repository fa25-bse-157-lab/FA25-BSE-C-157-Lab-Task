public class FlashCard {
	//FIELDS
	private String question, answer;
	private boolean cardIsFinished;


	//CONSTRUCTORS
	FlashCard(){
		this("No Question");
	}
	FlashCard(String question){
		this(question, "No Answer");
	}
	FlashCard(String question, String answer){
		this(question, answer, false);
	}
	FlashCard(String question, String answer, boolean cardIsFinished){
		this.question = question;
		this.answer = answer;
		this.cardIsFinished = cardIsFinished;
	}


	//SETTERS
	public void setQuestion(String question) {this.question = question;}
	public void setAnswer(String answer) {this.answer = answer;}
	
	//GETTERS
	public String getQuestion() {return question;}
	public String getAnswer() {return answer;}
	
	//toString METHOD
	public String toString(){
		return String.format("Question: %s\nAnswer: %s, Card Finished?: %b", question, answer, cardIsFinished);
	}
}