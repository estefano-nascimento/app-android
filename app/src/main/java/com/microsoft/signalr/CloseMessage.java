package com.microsoft.signalr;

/* JADX INFO: loaded from: classes5.dex */
public final class CloseMessage extends HubMessage {
    private final boolean allowReconnect;
    private final String error;

    @Override // com.microsoft.signalr.HubMessage
    public final HubMessageType getMessageType() {
        return HubMessageType.CLOSE;
    }

    public CloseMessage() {
        this(null, false);
    }

    public CloseMessage(String str) {
        this(str, false);
    }

    public CloseMessage(boolean z) {
        this(null, z);
    }

    public CloseMessage(String str, boolean z) {
        this.error = str;
        this.allowReconnect = z;
    }

    public final String getError() {
        return this.error;
    }

    public final boolean getAllowReconnect() {
        return this.allowReconnect;
    }
}
