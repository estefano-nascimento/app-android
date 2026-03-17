package com.microsoft.signalr;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes5.dex */
class CallbackMap {
    private final Map<String, List<InvocationHandler>> handlers = new HashMap();
    private final ReentrantLock lock = new ReentrantLock();

    CallbackMap() {
    }

    public InvocationHandler put(String str, ActionBase actionBase, Type... typeArr) {
        try {
            this.lock.lock();
            InvocationHandler invocationHandler = new InvocationHandler(actionBase, typeArr);
            if (!this.handlers.containsKey(str)) {
                this.handlers.put(str, new ArrayList());
            }
            this.handlers.get(str).add(invocationHandler);
            return invocationHandler;
        } finally {
            this.lock.unlock();
        }
    }

    public List<InvocationHandler> get(String str) {
        try {
            this.lock.lock();
            return this.handlers.get(str);
        } finally {
            this.lock.unlock();
        }
    }

    public void remove(String str) {
        try {
            this.lock.lock();
            this.handlers.remove(str);
        } finally {
            this.lock.unlock();
        }
    }
}
