package com.tencent.turingcam;

import android.text.TextUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;

/* JADX INFO: loaded from: classes10.dex */
public class oqKCa {
    public static HashMap<String, Class<?>> a = new HashMap<>();
    public static HashMap<Class<?>, HashMap<String, Field>> b = new HashMap<>();
    public static HashMap<Class<?>, HashMap<String, Method>> c = new HashMap<>();

    public static Object a(String str, String str2) {
        Class<?> cls;
        try {
            try {
                cls = a.get(str);
                if (cls == null) {
                    cls = Class.forName(str);
                }
                a.put(str, cls);
            } catch (Throwable th) {
                th.printStackTrace();
                cls = null;
            }
            return a(cls, str2, (Object) null);
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object a(java.lang.Class<?> r3, java.lang.String r4, java.lang.Object r5) {
        /*
            r0 = 0
            if (r3 == 0) goto L31
            java.util.HashMap<java.lang.Class<?>, java.util.HashMap<java.lang.String, java.lang.reflect.Field>> r1 = com.tencent.turingcam.oqKCa.b     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r1 = r1.get(r3)     // Catch: java.lang.Throwable -> L2d
            java.util.HashMap r1 = (java.util.HashMap) r1     // Catch: java.lang.Throwable -> L2d
            if (r1 != 0) goto L17
            java.util.HashMap r1 = new java.util.HashMap     // Catch: java.lang.Throwable -> L2d
            r1.<init>()     // Catch: java.lang.Throwable -> L2d
            java.util.HashMap<java.lang.Class<?>, java.util.HashMap<java.lang.String, java.lang.reflect.Field>> r2 = com.tencent.turingcam.oqKCa.b     // Catch: java.lang.Throwable -> L2d
            r2.put(r3, r1)     // Catch: java.lang.Throwable -> L2d
        L17:
            java.lang.Object r2 = r1.get(r4)     // Catch: java.lang.Throwable -> L2d
            java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2     // Catch: java.lang.Throwable -> L2d
            if (r2 != 0) goto L23
            java.lang.reflect.Field r2 = r3.getDeclaredField(r4)     // Catch: java.lang.Throwable -> L2d
        L23:
            if (r2 == 0) goto L31
            r3 = 1
            r2.setAccessible(r3)     // Catch: java.lang.Throwable -> L2d
            r1.put(r4, r2)     // Catch: java.lang.Throwable -> L2d
            goto L32
        L2d:
            r3 = move-exception
            r3.printStackTrace()     // Catch: java.lang.Throwable -> L3a
        L31:
            r2 = r0
        L32:
            if (r2 != 0) goto L35
            return r0
        L35:
            java.lang.Object r3 = r2.get(r5)     // Catch: java.lang.Throwable -> L3a
            return r3
        L3a:
            r3 = move-exception
            r3.printStackTrace()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.turingcam.oqKCa.a(java.lang.Class, java.lang.String, java.lang.Object):java.lang.Object");
    }

    public static Method a(Class<?> cls, String str, Class<?>... clsArr) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            StringBuffer stringBuffer = new StringBuffer(str);
            if (clsArr != null) {
                for (Class<?> cls2 : clsArr) {
                    stringBuffer.append("+");
                    stringBuffer.append(cls2.getName());
                }
            }
            String string = stringBuffer.toString();
            HashMap<String, Method> map = c.get(cls);
            if (map == null) {
                map = new HashMap<>();
                c.put(cls, map);
            }
            Method declaredMethod = map.get(string);
            if (declaredMethod == null) {
                declaredMethod = cls.getDeclaredMethod(str, clsArr);
            }
            if (declaredMethod == null) {
                return null;
            }
            declaredMethod.setAccessible(true);
            map.put(string, declaredMethod);
            return declaredMethod;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
