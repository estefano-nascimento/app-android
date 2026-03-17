package com.tencent.turingcam;

import android.os.Build;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes10.dex */
public class Uq36s {
    public static Object a;
    public static Method b;

    static {
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                Method declaredMethod = Class.class.getDeclaredMethod("forName", String.class);
                Method declaredMethod2 = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
                Class cls = (Class) declaredMethod.invoke(null, "dalvik.system.VMRuntime");
                Method method = (Method) declaredMethod2.invoke(cls, "getRuntime", null);
                b = (Method) declaredMethod2.invoke(cls, "setHiddenApiExemptions", new Class[]{String[].class});
                a = method.invoke(null, new Object[0]);
            } catch (Throwable unused) {
            }
        }
    }
}
