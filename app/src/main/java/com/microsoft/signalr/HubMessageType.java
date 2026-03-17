package com.microsoft.signalr;

/* JADX INFO: loaded from: classes5.dex */
public enum HubMessageType {
    INVOCATION(1),
    STREAM_ITEM(2),
    COMPLETION(3),
    STREAM_INVOCATION(4),
    CANCEL_INVOCATION(5),
    PING(6),
    CLOSE(7),
    INVOCATION_BINDING_FAILURE(-1),
    STREAM_BINDING_FAILURE(-2);

    public int value;

    HubMessageType(int i) {
        this.value = i;
    }
}
