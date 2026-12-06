package dev.mojorecorder;

public final class RecordingManager {

    private static boolean recording = false;

    private RecordingManager() {
    }

    public static void start() {
        if (recording) return;

        recording = true;
    }

    public static void stop() {
        if (!recording) return;

        recording = false;
    }

    public static boolean isRecording() {
        return recording;
    }

    public static void toggle() {
        if (recording) {
            stop();
        } else {
            start();
        }
    }
}
