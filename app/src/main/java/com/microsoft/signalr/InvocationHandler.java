package com.microsoft.signalr;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class InvocationHandler {
    private final ActionBase action;
    private final List<Type> types;

    InvocationHandler(ActionBase actionBase, Type... typeArr) {
        this.action = actionBase;
        this.types = Arrays.asList(typeArr);
    }

    public List<Type> getTypes() {
        return this.types;
    }

    public ActionBase getAction() {
        return this.action;
    }
}
