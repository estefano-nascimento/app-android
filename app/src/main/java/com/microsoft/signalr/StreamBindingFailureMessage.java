package com.microsoft.signalr;

/* JADX INFO: loaded from: classes10.dex */
public class StreamBindingFailureMessage extends HubMessage {
    private final Exception exception;
    private final String invocationId;

    public StreamBindingFailureMessage(String str, Exception exc) {
        this.invocationId = str;
        this.exception = exc;
    }

    @Override // com.microsoft.signalr.HubMessage
    public HubMessageType getMessageType() {
        return HubMessageType.STREAM_BINDING_FAILURE;
    }

    public String getInvocationId() {
        return this.invocationId;
    }

    public Exception getException() {
        return this.exception;
    }
}
