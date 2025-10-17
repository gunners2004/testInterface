package org.example;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Playable song = new MusicPlayer("Linkin Park");
        Playable video = new VideoPlayer("Fighting Club");

        MedioController medioController = new MedioController();

        System.out.println("Video and Music Player is playing");

        medioController.playMedia(song);
        medioController.playMedia(video);

    }
}