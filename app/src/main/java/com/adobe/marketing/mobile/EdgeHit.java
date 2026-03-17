package com.adobe.marketing.mobile;

import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
class EdgeHit {
    private final String datastreamId;
    private final EdgeEndpoint edgeEndpoint;
    private final JSONObject payload;
    private final String requestId = UUID.randomUUID().toString();

    EdgeHit(String str, JSONObject jSONObject, EdgeEndpoint edgeEndpoint) {
        this.datastreamId = str;
        this.payload = jSONObject;
        this.edgeEndpoint = edgeEndpoint;
    }

    String getRequestId() {
        return this.requestId;
    }

    JSONObject getPayload() {
        return this.payload;
    }

    EdgeEndpoint getEdgeEndpoint() {
        return this.edgeEndpoint;
    }

    String getDatastreamId() {
        return this.datastreamId;
    }
}
