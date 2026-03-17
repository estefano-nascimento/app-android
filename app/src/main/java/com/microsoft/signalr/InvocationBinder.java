package com.microsoft.signalr;

import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface InvocationBinder {
    List<Type> getParameterTypes(String str);

    Type getReturnType(String str);
}
