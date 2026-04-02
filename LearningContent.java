public abstract class LearningContent {
	//FIELDS
	private String title, description;
	private boolean isFinished;
	private int points;

	
	//CONSTRUCTORS
	public LearningContent(){
		this("No Title");
	}
	public LearningContent(String title){
		this(title, "No Description");
	}
	public LearningContent(String title, String description){
		this(title, description, false);
	}
	public LearningContent(String title, String description, boolean isFinished){
		this(title, description, false, 0);
	}
	public LearningContent(String title, String description, boolean isFinished, int points){
		this.title = title;
		this.description = description;
		this.isFinished = isFinished;
		this.points = points;
	}


	//SETTERS
	public void setTitle(String title){
		this.title = title;
	}
	public void setDescription(String description){
		this.description = description;
	}
	public void setPoints(int points){
		this.points = points;
	}
	public void setIsFinished(boolean isFinished){
		this.isFinished = isFinished;
	}

	//GETTERS
	public String getTitle(){
		return title;
	}
	public String getDescription(){
		return description;
	}
	public int getPoints(){
		return points;
	}
	public boolean getIsFinished(){
		return isFinished;
	}

	//ABSTRACT METHODS
	public abstract void calculatePoints();

	//toString METHOD
	public String toString(){
		return String.format("----------%s----------\nDescription: %s\nIs Finished?: %b\nTotal Points: %d", title, description, isFinished, points);
	}	
}