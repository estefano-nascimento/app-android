package com.microsoft.signalr;

import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class CancelInvocationMessage extends HubMessage {
    private Map<String, String> headers;
    private final String invocationId;
    private final int type = HubMessageType.CANCEL_INVOCATION.value;

    public CancelInvocationMessage(Map<String, String> map, String str) {
        if (map != null && !map.isEmpty()) {
            this.headers = map;
        }
        this.invocationId = str;
    }

    @Override // com.microsoft.signalr.HubMessage
    public final HubMessageType getMessageType() {
        return HubMessageType.CANCEL_INVOCATION;
    }

    public final String getInvocationId() {
        return this.invocationId;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }
}
