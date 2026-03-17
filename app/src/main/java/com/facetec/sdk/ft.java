package com.facetec.sdk;

import com.facetec.sdk.ez;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
public final class ft {
    public static int a;
    public static int e;

    public static boolean d(Class<?> cls) {
        return d(cls.getName());
    }

    private static boolean d(String str) {
        return str.startsWith("java.") || str.startsWith("javax.");
    }

    public static boolean a(String str) {
        return str.startsWith("android.") || str.startsWith("androidx.") || d(str);
    }

    public static ez.a d(List<ez> list, Class<?> cls) {
        Iterator<ez> it = list.iterator();
        while (it.hasNext()) {
            ez.a aVarA = it.next().a(cls);
            if (aVarA != ez.a.INDECISIVE) {
                return aVarA;
            }
        }
        return ez.a.ALLOW;
    }

    public static boolean e(AccessibleObject accessibleObject, Object obj) {
        return c.a.a(accessibleObject, obj);
    }

    static abstract class c {
        public static final c a;

        public abstract boolean a(AccessibleObject accessibleObject, Object obj);

        private c() {
        }

        /* synthetic */ c(byte b) {
            this();
        }

        static {
            c cVar;
            if (fj.c()) {
                try {
                    final Method declaredMethod = AccessibleObject.class.getDeclaredMethod("canAccess", Object.class);
                    cVar = new c() { // from class: com.facetec.sdk.ft.c.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super((byte) 0);
                        }

                        @Override // com.facetec.sdk.ft.c
                        public final boolean a(AccessibleObject accessibleObject, Object obj) {
                            try {
                                return ((Boolean) declaredMethod.invoke(accessibleObject, obj)).booleanValue();
                            } catch (Exception e) {
                                throw new RuntimeException("Failed invoking canAccess", e);
                            }
                        }
                    };
                } catch (NoSuchMethodException unused) {
                    cVar = null;
                }
            } else {
                cVar = null;
            }
            if (cVar == null) {
                cVar = new c() { // from class: com.facetec.sdk.ft.c.5
                    @Override // com.facetec.sdk.ft.c
                    public final boolean a(AccessibleObject accessibleObject, Object obj) {
                        return true;
                    }
                };
            }
            a = cVar;
        }
    }

    public static int c() {
        int i = a;
        a = i + 1;
        if (i % 9041463 != 0) {
            return e;
        }
        int iNextInt = new Random().nextInt();
        e = iNextInt;
        return iNextInt;
    }
}
