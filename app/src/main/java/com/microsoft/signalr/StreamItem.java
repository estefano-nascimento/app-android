package com.microsoft.signalr;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class StreamItem extends HubMessage {
    private Map<String, String> headers;
    private final String invocationId;
    private final Object item;
    private final int type = HubMessageType.STREAM_ITEM.value;

    public StreamItem(Map<String, String> map, String str, Object obj) {
        if (map != null && !map.isEmpty()) {
            this.headers = map;
        }
        this.invocationId = str;
        this.item = obj;
    }

    @Override // com.microsoft.signalr.HubMessage
    public final HubMessageType getMessageType() {
        return HubMessageType.STREAM_ITEM;
    }

    public final Object getItem() {
        return this.item;
    }

    public final String getInvocationId() {
        return this.invocationId;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }
}
