package org.example;

public class AudioPlayer implements Audio{
    @Override
    public void playAudio(String file) {
        System.out.println("Playing " + file);
    }

    @Override
    public void pauseAudio() {
        System.out.println("Pausing Audio");
    }

    @Override
    public void stopAudio() {
        System.out.println("Stopping Audio");
    }
}
