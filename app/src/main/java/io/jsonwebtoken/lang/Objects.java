package io.jsonwebtoken.lang;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes10.dex */
public final class Objects {
    private Objects() {
    }

    public static Object[] IsEnabledMessageCompanion(Object obj) {
        if (obj instanceof Object[]) {
            return (Object[]) obj;
        }
        if (obj == null) {
            return new Object[0];
        }
        if (!obj.getClass().isArray()) {
            StringBuilder sb = new StringBuilder("Source is not an array: ");
            sb.append(obj);
            throw new IllegalArgumentException(sb.toString());
        }
        int length = Array.getLength(obj);
        if (length == 0) {
            return new Object[0];
        }
        Object[] objArr = (Object[]) Array.newInstance(Array.get(obj, 0).getClass(), length);
        for (int i = 0; i < length; i++) {
            objArr[i] = Array.get(obj, i);
        }
        return objArr;
    }
}
