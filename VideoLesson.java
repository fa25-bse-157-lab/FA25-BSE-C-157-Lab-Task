public class VideoLesson extends LearningContent {
	//FIELDS
	private String videoURL;
	private double length;
		

	//CONSTRUCTORS
	public VideoLesson(){
		this("https://example.com");
	}
	public VideoLesson(String videoURL){
		this(videoURL, -1);
	}
	public VideoLesson(String video, double length){
		super();
		this.videoURL = videoURL;
		this.length = length;
	}

	//METHODS
	public void playVideo(){
		System.out.println("The video is played");
	}
	public void pauseVideo(){
		System.out.println("The video is paused");
	}

	
	//SETTERS
	public void setVideoURL(String videoURL){
		this.videoURL = videoURL;
	}
	public void setLength(double length){
		if(length > 0)
			this.length = length;
	}
	
	//GETTERS
	public String getVideoURL(){
		return videoURL;
	}
	public double getLength(){
		return length;
	}

	//DEFINITIONS OF ABSTRACT METHODS
	@Override
	public void calculatePoints(){
		if (super.getIsFinished())
			super.setPoints(5);
	}
		

	//toString METHOD
	@Override
	public String toString(){
		return String.format("Video URL: %s\nVideo Length: %s", videoURL, length);
	}	
}