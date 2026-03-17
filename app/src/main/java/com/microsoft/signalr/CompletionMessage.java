package com.microsoft.signalr;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class CompletionMessage extends HubMessage {
    private final String error;
    private Map<String, String> headers;
    private final String invocationId;
    private final Object result;
    private final int type = HubMessageType.COMPLETION.value;

    public CompletionMessage(Map<String, String> map, String str, Object obj, String str2) {
        if (map != null && !map.isEmpty()) {
            this.headers = map;
        }
        if (str2 != null && obj != null) {
            throw new IllegalArgumentException("Expected either 'error' or 'result' to be provided, but not both.");
        }
        this.invocationId = str;
        this.result = obj;
        this.error = str2;
    }

    @Override // com.microsoft.signalr.HubMessage
    public final HubMessageType getMessageType() {
        return HubMessageType.values()[this.type - 1];
    }

    public final Object getResult() {
        return this.result;
    }

    public final String getInvocationId() {
        return this.invocationId;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final String getError() {
        return this.error;
    }
}
