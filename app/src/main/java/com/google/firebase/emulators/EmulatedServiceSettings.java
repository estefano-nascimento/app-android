package com.google.firebase.emulators;

/* JADX INFO: loaded from: classes5.dex */
public final class EmulatedServiceSettings {
    private final String host;
    private final int port;

    public EmulatedServiceSettings(String str, int i) {
        this.host = str;
        this.port = i;
    }

    public final int getPort() {
        return this.port;
    }

    public final String getHost() {
        return this.host;
    }
}
