package com.facetec.sdk;

import android.os.Process;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public final class gr {
    private static final d b;

    static {
        d bVar;
        byte b2 = 0;
        try {
            bVar = new a(b2);
        } catch (NoSuchMethodException unused) {
            bVar = new b(b2);
        }
        b = bVar;
    }

    public static void b(AccessibleObject accessibleObject) throws et {
        try {
            accessibleObject.setAccessible(true);
        } catch (Exception e) {
            String strA = a(accessibleObject, false);
            StringBuilder sb = new StringBuilder("Failed making ");
            sb.append(strA);
            sb.append(" accessible; either increase its visibility or write a custom TypeAdapter for its declaring type.");
            throw new et(sb.toString(), e);
        }
    }

    public static String a(AccessibleObject accessibleObject, boolean z) {
        String string;
        if (accessibleObject instanceof Field) {
            Field field = (Field) accessibleObject;
            StringBuilder sb = new StringBuilder("field '");
            sb.append(field.getDeclaringClass().getName());
            sb.append("#");
            sb.append(field.getName());
            sb.append("'");
            string = sb.toString();
        } else if (accessibleObject instanceof Method) {
            Method method = (Method) accessibleObject;
            StringBuilder sb2 = new StringBuilder(method.getName());
            c(method, sb2);
            String string2 = sb2.toString();
            StringBuilder sb3 = new StringBuilder("method '");
            sb3.append(method.getDeclaringClass().getName());
            sb3.append("#");
            sb3.append(string2);
            sb3.append("'");
            string = sb3.toString();
        } else if (accessibleObject instanceof Constructor) {
            StringBuilder sb4 = new StringBuilder("constructor '");
            sb4.append(d((Constructor) accessibleObject));
            sb4.append("'");
            string = sb4.toString();
        } else {
            StringBuilder sb5 = new StringBuilder("<unknown AccessibleObject> ");
            sb5.append(accessibleObject.toString());
            string = sb5.toString();
        }
        if (!z || !Character.isLowerCase(string.charAt(0))) {
            return string;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(Character.toUpperCase(string.charAt(0)));
        sb6.append(string.substring(1));
        return sb6.toString();
    }

    public static String d(Constructor<?> constructor) {
        StringBuilder sb = new StringBuilder(constructor.getDeclaringClass().getName());
        c(constructor, sb);
        return sb.toString();
    }

    private static void c(AccessibleObject accessibleObject, StringBuilder sb) {
        Class<?>[] parameterTypes;
        sb.append('(');
        if (accessibleObject instanceof Method) {
            parameterTypes = ((Method) accessibleObject).getParameterTypes();
        } else {
            parameterTypes = ((Constructor) accessibleObject).getParameterTypes();
        }
        for (int i = 0; i < parameterTypes.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(parameterTypes[i].getSimpleName());
        }
        sb.append(')');
    }

    public static String e(Constructor<?> constructor) {
        try {
            constructor.setAccessible(true);
            return null;
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("Failed making constructor '");
            sb.append(d(constructor));
            sb.append("' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: ");
            sb.append(e.getMessage());
            return sb.toString();
        }
    }

    public static boolean e(Class<?> cls) {
        return b.a(cls);
    }

    public static String[] b(Class<?> cls) {
        return b.c(cls);
    }

    public static Method e(Class<?> cls, Field field) {
        return b.d(cls, field);
    }

    public static <T> Constructor<T> a(Class<T> cls) {
        return b.b(cls);
    }

    public static RuntimeException b(IllegalAccessException illegalAccessException) {
        throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", illegalAccessException);
    }

    static abstract class d {
        abstract boolean a(Class<?> cls);

        abstract <T> Constructor<T> b(Class<T> cls);

        abstract String[] c(Class<?> cls);

        public abstract Method d(Class<?> cls, Field field);

        private d() {
        }

        /* synthetic */ d(byte b) {
            this();
        }
    }

    static final class a extends d {
        private final Method a;
        private final Method b;
        private final Method c;
        private final Method e;

        /* synthetic */ a(byte b) throws NoSuchMethodException {
            this();
        }

        private a() throws NoSuchMethodException {
            super((byte) 0);
            this.c = Class.class.getMethod("isRecord", new Class[0]);
            Method method = Class.class.getMethod("getRecordComponents", new Class[0]);
            this.e = method;
            Class<?> componentType = method.getReturnType().getComponentType();
            this.a = componentType.getMethod("getName", new Class[0]);
            this.b = componentType.getMethod("getType", new Class[0]);
        }

        @Override // com.facetec.sdk.gr.d
        final boolean a(Class<?> cls) {
            try {
                return ((Boolean) this.c.invoke(cls, new Object[0])).booleanValue();
            } catch (ReflectiveOperationException e) {
                throw gr.c(e);
            }
        }

        @Override // com.facetec.sdk.gr.d
        final String[] c(Class<?> cls) {
            try {
                Object[] objArr = (Object[]) this.e.invoke(cls, new Object[0]);
                String[] strArr = new String[objArr.length];
                for (int i = 0; i < objArr.length; i++) {
                    strArr[i] = (String) this.a.invoke(objArr[i], new Object[0]);
                }
                return strArr;
            } catch (ReflectiveOperationException e) {
                throw gr.c(e);
            }
        }

        @Override // com.facetec.sdk.gr.d
        public final <T> Constructor<T> b(Class<T> cls) {
            try {
                Object[] objArr = (Object[]) this.e.invoke(cls, new Object[0]);
                Class<?>[] clsArr = new Class[objArr.length];
                for (int i = 0; i < objArr.length; i++) {
                    clsArr[i] = (Class) this.b.invoke(objArr[i], new Object[0]);
                }
                return cls.getDeclaredConstructor(clsArr);
            } catch (ReflectiveOperationException e) {
                throw gr.c(e);
            }
        }

        @Override // com.facetec.sdk.gr.d
        public final Method d(Class<?> cls, Field field) {
            try {
                return cls.getMethod(field.getName(), new Class[0]);
            } catch (ReflectiveOperationException e) {
                throw gr.c(e);
            }
        }
    }

    static final class b extends d {
        public static int b;
        public static int d;

        @Override // com.facetec.sdk.gr.d
        final boolean a(Class<?> cls) {
            return false;
        }

        private b() {
            super((byte) 0);
        }

        /* synthetic */ b(byte b2) {
            this();
        }

        @Override // com.facetec.sdk.gr.d
        final String[] c(Class<?> cls) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // com.facetec.sdk.gr.d
        final <T> Constructor<T> b(Class<T> cls) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // com.facetec.sdk.gr.d
        public final Method d(Class<?> cls, Field field) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        public static int c() {
            int i = b;
            b = i + 1;
            if (i % 7623540 != 0) {
                return d;
            }
            int iMyUid = Process.myUid();
            d = iMyUid;
            return iMyUid;
        }
    }

    static /* synthetic */ RuntimeException c(ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.10). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", reflectiveOperationException);
    }
}
