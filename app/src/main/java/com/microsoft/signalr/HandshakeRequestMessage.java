package com.microsoft.signalr;

/* JADX INFO: loaded from: classes5.dex */
final class HandshakeRequestMessage {
    private final String protocol;
    private final int version;

    public HandshakeRequestMessage(String str, int i) {
        this.protocol = str;
        this.version = i;
    }
}
