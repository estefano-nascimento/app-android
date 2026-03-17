package com.tencent.turingcam;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes10.dex */
public class pZo7n {
    public static Object a(Class<?> cls, String str, Object obj) {
        Field declaredField;
        try {
            declaredField = cls.getDeclaredField(str);
        } catch (Throwable unused) {
        }
        if (declaredField != null) {
            declaredField.setAccessible(true);
        } else {
            declaredField = null;
        }
        if (declaredField == null) {
            return null;
        }
        try {
            return declaredField.get(obj);
        } catch (Throwable unused2) {
            return null;
        }
    }
}
