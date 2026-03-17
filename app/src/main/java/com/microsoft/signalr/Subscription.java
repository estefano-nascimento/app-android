package com.microsoft.signalr;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class Subscription {
    private final InvocationHandler handler;
    private final CallbackMap handlers;
    private final String target;

    Subscription(CallbackMap callbackMap, InvocationHandler invocationHandler, String str) {
        this.handlers = callbackMap;
        this.handler = invocationHandler;
        this.target = str;
    }

    public void unsubscribe() {
        List<InvocationHandler> list = this.handlers.get(this.target);
        if (list != null) {
            list.remove(this.handler);
        }
    }
}
