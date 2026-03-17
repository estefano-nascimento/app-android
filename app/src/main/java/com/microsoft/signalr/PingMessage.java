package com.microsoft.signalr;

/* JADX INFO: loaded from: classes5.dex */
public class PingMessage extends HubMessage {
    private static PingMessage instance = new PingMessage();
    private final int type = HubMessageType.PING.value;

    private PingMessage() {
    }

    @Override // com.microsoft.signalr.HubMessage
    public HubMessageType getMessageType() {
        return HubMessageType.PING;
    }

    public static PingMessage getInstance() {
        return instance;
    }
}
