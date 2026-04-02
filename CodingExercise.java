public class CodingExercise extends LearningContent {
	//FIELDS
	private String question, hint, answer;

	
	//CONSTRUCTORS
	public CodingExercise(){
		this("No Question");
	}
	public CodingExercise(String question){
		this(question, "No Hint");
	}
	public CodingExercise(String question, String hint){
		this(question, hint, "No Answer");
	}
	public CodingExercise(String question, String hint, String answer){
		super();
		this.question = question;
		this.hint = hint;
		this.answer = answer;
	}

	
	//SETTERS
	public void setQuestion(String question){
		this.question = question;
	}
	public void setHint(String hint){
		this.hint = hint;
	}
	public void setAnswer(String answer){
		this.answer = answer;
	}
	
	//GETTERS
	public String getQuestion() {
		return question;
	}
	public String getAnswer() {
		return answer;
	}

	//DEFINITIONS OF ABSTRACT METHODS
	@Override
	public void calculatePoints(){
		if (super.getIsFinished())
			super.setPoints(3);
	}

	//toString METHOD
	@Override
	public String toString(){
		return String.format("Question: %s\nHint: %s\nAnswer: %s", question, hint, answer);
	}	
}