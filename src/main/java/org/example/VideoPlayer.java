package org.example;

public class VideoPlayer implements Playable{
    private String videoTitle;

    public VideoPlayer(String videoTitle) {
        this.videoTitle = videoTitle;
    }

    @Override
	public void play() {
        System.out.println("Video Player is playing"+this.videoTitle);
    }
}
