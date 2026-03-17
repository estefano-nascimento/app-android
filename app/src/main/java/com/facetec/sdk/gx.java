package com.facetec.sdk;

import com.facetec.sdk.ge;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: classes4.dex */
public final class gx {
    public static Type b(Type type, Object obj) {
        return obj != null ? (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class)) ? obj.getClass() : type : type;
    }

    public static boolean a(fd fdVar) {
        return ((fdVar instanceof ha) || (fdVar instanceof ge.a)) ? false : true;
    }
}
