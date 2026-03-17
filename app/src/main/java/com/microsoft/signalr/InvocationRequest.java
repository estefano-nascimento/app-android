package com.microsoft.signalr;

import io.reactivex.subjects.ReplaySubject;
import io.reactivex.subjects.Subject;
import java.lang.reflect.Type;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes5.dex */
class InvocationRequest {
    private final String invocationId;
    private final Subject<Object> pendingCall = ReplaySubject.IsEnabledMessage();
    private final Type returnType;

    InvocationRequest(Type type, String str) {
        this.returnType = type;
        this.invocationId = str;
    }

    public void complete(CompletionMessage completionMessage) {
        if (completionMessage.getError() == null) {
            if (completionMessage.getResult() != null) {
                this.pendingCall.onNext(completionMessage.getResult());
            }
            this.pendingCall.onComplete();
            return;
        }
        this.pendingCall.onError(new HubException(completionMessage.getError()));
    }

    public void addItem(StreamItem streamItem) {
        if (streamItem.getItem() != null) {
            this.pendingCall.onNext(streamItem.getItem());
        }
    }

    public void fail(Exception exc) {
        this.pendingCall.onError(exc);
    }

    public void cancel() {
        this.pendingCall.onError(new CancellationException("Invocation was canceled."));
    }

    public Type getReturnType() {
        return this.returnType;
    }

    public Subject<Object> getPendingCall() {
        return this.pendingCall;
    }

    public String getInvocationId() {
        return this.invocationId;
    }
}
