package com.microsoft.signalr;

/* JADX INFO: loaded from: classes5.dex */
final class HandshakeResponseMessage {
    private final String error;

    public HandshakeResponseMessage() {
        this(null);
    }

    public HandshakeResponseMessage(String str) {
        this.error = str;
    }

    public final String getHandshakeError() {
        return this.error;
    }
}
