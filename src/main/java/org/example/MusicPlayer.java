package org.example;

public class MusicPlayer implements Playable{
    private String songsTitle;

    public MusicPlayer(String songsTitle) {
        this.songsTitle = songsTitle;
    }

    @Override
	public void play() {
        System.out.println("Music Player is playing"+this.songsTitle);
    }
}
