package com.microsoft.signalr;

import com.google.gson.Gson;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes5.dex */
final class HandshakeProtocol {
    private static final String RECORD_SEPARATOR = "\u001e";
    private static final Gson gson = new Gson();

    HandshakeProtocol() {
    }

    public static ByteBuffer createHandshakeRequestMessage(HandshakeRequestMessage handshakeRequestMessage) {
        StringBuilder sb = new StringBuilder();
        sb.append(gson.toJson(handshakeRequestMessage));
        sb.append(RECORD_SEPARATOR);
        return ByteBuffer.wrap(sb.toString().getBytes(StandardCharsets.UTF_8));
    }

    public static HandshakeResponseMessage parseHandshakeResponse(String str) {
        return (HandshakeResponseMessage) gson.fromJson(str, HandshakeResponseMessage.class);
    }
}
