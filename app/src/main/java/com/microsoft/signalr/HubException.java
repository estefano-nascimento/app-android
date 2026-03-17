package com.microsoft.signalr;

/* JADX INFO: loaded from: classes5.dex */
public class HubException extends RuntimeException {
    private static final long serialVersionUID = -572019264269821519L;

    public HubException() {
    }

    public HubException(String str) {
        super(str);
    }

    public HubException(String str, Exception exc) {
        super(str, exc);
    }
}
