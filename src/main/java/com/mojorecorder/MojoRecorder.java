package com.mojorecorder;

import net.fabricmc.api.ClientModInitializer;

public class MojoRecorder implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        System.out.println("[Mojo Recorder] Initialized!");
    }
}
