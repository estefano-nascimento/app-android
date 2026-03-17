package com.microsoft.signalr;

/* JADX INFO: loaded from: classes5.dex */
public abstract class HubConnectionBuilder {
    public abstract HubConnection build();

    public static HttpHubConnectionBuilder create(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("A valid url is required.");
        }
        return new HttpHubConnectionBuilder(str);
    }
}
