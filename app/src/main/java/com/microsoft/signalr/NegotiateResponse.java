package com.microsoft.signalr;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
class NegotiateResponse {
    private String accessToken;
    private Set<String> availableTransports = new HashSet();
    private TransportEnum chosenTransport;
    private String connectionId;
    private String connectionToken;
    private String error;
    private String finalUrl;
    private String redirectUrl;
    private int version;

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0018. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public NegotiateResponse(com.google.gson.stream.JsonReader r7) {
        /*
            Method dump skipped, instruction units count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.signalr.NegotiateResponse.<init>(com.google.gson.stream.JsonReader):void");
    }

    public NegotiateResponse(String str) {
        this.finalUrl = str;
    }

    public void setFinalUrl(String str) {
        this.finalUrl = str;
    }

    public void setChosenTransport(TransportEnum transportEnum) {
        this.chosenTransport = transportEnum;
    }

    public int getVersion() {
        return this.version;
    }

    public String getRedirectUrl() {
        return this.redirectUrl;
    }

    public String getFinalUrl() {
        return this.finalUrl;
    }

    public String getError() {
        return this.error;
    }

    public String getConnectionToken() {
        return this.connectionToken;
    }

    public String getConnectionId() {
        return this.connectionId;
    }

    public TransportEnum getChosenTransport() {
        return this.chosenTransport;
    }

    public Set<String> getAvailableTransports() {
        return this.availableTransports;
    }

    public String getAccessToken() {
        return this.accessToken;
    }
}
