package com.microsoft.signalr;

/* JADX INFO: loaded from: classes5.dex */
public class InvocationBindingFailureMessage extends HubMessage {
    private final Exception exception;
    private final String invocationId;
    private final String target;

    public InvocationBindingFailureMessage(String str, String str2, Exception exc) {
        this.invocationId = str;
        this.target = str2;
        this.exception = exc;
    }

    @Override // com.microsoft.signalr.HubMessage
    public HubMessageType getMessageType() {
        return HubMessageType.INVOCATION_BINDING_FAILURE;
    }

    public String getTarget() {
        return this.target;
    }

    public String getInvocationId() {
        return this.invocationId;
    }

    public Exception getException() {
        return this.exception;
    }
}
