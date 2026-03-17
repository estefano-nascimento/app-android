package com.facetec.sdk;

import android.os.Process;
import android.os.SystemClock;
import com.facetec.sdk.ez;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Random;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* JADX INFO: loaded from: classes4.dex */
public final class fl {
    public static int c;
    public static int e;
    private final Map<Type, em<?>> a;
    private final boolean b;
    private final List<ez> d;

    public fl(Map<Type, em<?>> map, boolean z, List<ez> list) {
        this.a = map;
        this.b = z;
        this.d = list;
    }

    static String b(Class<?> cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            StringBuilder sb = new StringBuilder("Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ");
            sb.append(cls.getName());
            return sb.toString();
        }
        if (!Modifier.isAbstract(modifiers)) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder("Abstract classes can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: ");
        sb2.append(cls.getName());
        return sb2.toString();
    }

    public final <T> fs<T> d(gw<T> gwVar) {
        fs<T> anonymousClass16;
        final Type typeB = gwVar.b();
        final Class<? super T> clsA = gwVar.a();
        final em<?> emVar = this.a.get(typeB);
        if (emVar != null) {
            return new fs<T>() { // from class: com.facetec.sdk.fl.2
                @Override // com.facetec.sdk.fs
                public final T e() {
                    return (T) emVar.d();
                }
            };
        }
        final em<?> emVar2 = this.a.get(clsA);
        if (emVar2 != null) {
            return new fs<T>() { // from class: com.facetec.sdk.fl.12
                @Override // com.facetec.sdk.fs
                public final T e() {
                    return (T) emVar2.d();
                }
            };
        }
        fs<T> anonymousClass10 = null;
        if (EnumSet.class.isAssignableFrom(clsA)) {
            anonymousClass16 = new AnonymousClass16<>(typeB);
        } else {
            anonymousClass16 = clsA == EnumMap.class ? new fs<T>() { // from class: com.facetec.sdk.fl.17
                @Override // com.facetec.sdk.fs
                public final T e() {
                    Type type = typeB;
                    if (type instanceof ParameterizedType) {
                        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                        if (type2 instanceof Class) {
                            return (T) new EnumMap((Class) type2);
                        }
                        StringBuilder sb = new StringBuilder("Invalid EnumMap type: ");
                        sb.append(typeB.toString());
                        throw new et(sb.toString());
                    }
                    StringBuilder sb2 = new StringBuilder("Invalid EnumMap type: ");
                    sb2.append(typeB.toString());
                    throw new et(sb2.toString());
                }
            } : null;
        }
        if (anonymousClass16 != null) {
            return anonymousClass16;
        }
        ez.a aVarD = ft.d(this.d, clsA);
        fs<T> fsVarD = d(clsA, aVarD);
        if (fsVarD != null) {
            return fsVarD;
        }
        if (Collection.class.isAssignableFrom(clsA)) {
            if (SortedSet.class.isAssignableFrom(clsA)) {
                anonymousClass10 = new fs<T>() { // from class: com.facetec.sdk.fl.4
                    @Override // com.facetec.sdk.fs
                    public final T e() {
                        return (T) new TreeSet();
                    }
                };
            } else if (Set.class.isAssignableFrom(clsA)) {
                anonymousClass10 = new fs<T>() { // from class: com.facetec.sdk.fl.1
                    @Override // com.facetec.sdk.fs
                    public final T e() {
                        return (T) new LinkedHashSet();
                    }
                };
            } else if (Queue.class.isAssignableFrom(clsA)) {
                anonymousClass10 = new fs<T>() { // from class: com.facetec.sdk.fl.5
                    @Override // com.facetec.sdk.fs
                    public final T e() {
                        return (T) new ArrayDeque();
                    }
                };
            } else {
                anonymousClass10 = new fs<T>() { // from class: com.facetec.sdk.fl.3
                    @Override // com.facetec.sdk.fs
                    public final T e() {
                        return (T) new ArrayList();
                    }
                };
            }
        } else if (Map.class.isAssignableFrom(clsA)) {
            if (ConcurrentNavigableMap.class.isAssignableFrom(clsA)) {
                anonymousClass10 = new fs<T>() { // from class: com.facetec.sdk.fl.8
                    @Override // com.facetec.sdk.fs
                    public final T e() {
                        return (T) new ConcurrentSkipListMap();
                    }
                };
            } else if (ConcurrentMap.class.isAssignableFrom(clsA)) {
                anonymousClass10 = new fs<T>() { // from class: com.facetec.sdk.fl.6
                    @Override // com.facetec.sdk.fs
                    public final T e() {
                        return (T) new ConcurrentHashMap();
                    }
                };
            } else if (SortedMap.class.isAssignableFrom(clsA)) {
                anonymousClass10 = new fs<T>() { // from class: com.facetec.sdk.fl.7
                    @Override // com.facetec.sdk.fs
                    public final T e() {
                        return (T) new TreeMap();
                    }
                };
            } else if ((typeB instanceof ParameterizedType) && !String.class.isAssignableFrom(gw.d(((ParameterizedType) typeB).getActualTypeArguments()[0]).a())) {
                anonymousClass10 = new fs<T>() { // from class: com.facetec.sdk.fl.9
                    @Override // com.facetec.sdk.fs
                    public final T e() {
                        return (T) new LinkedHashMap();
                    }
                };
            } else {
                anonymousClass10 = new AnonymousClass10<>();
            }
        }
        if (anonymousClass10 != null) {
            return anonymousClass10;
        }
        final String strB = b(clsA);
        if (strB != null) {
            return new fs<T>() { // from class: com.facetec.sdk.fl.15
                @Override // com.facetec.sdk.fs
                public final T e() {
                    throw new et(strB);
                }
            };
        }
        if (aVarD != ez.a.ALLOW) {
            StringBuilder sb = new StringBuilder("Unable to create instance of ");
            sb.append(clsA);
            sb.append("; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection.");
            final String string = sb.toString();
            return new fs<T>() { // from class: com.facetec.sdk.fl.14
                @Override // com.facetec.sdk.fs
                public final T e() {
                    throw new et(string);
                }
            };
        }
        if (this.b) {
            return new fs<T>() { // from class: com.facetec.sdk.fl.13
                @Override // com.facetec.sdk.fs
                public final T e() {
                    try {
                        return (T) fu.e.a(clsA);
                    } catch (Exception e2) {
                        StringBuilder sb2 = new StringBuilder("Unable to create instance of ");
                        sb2.append(clsA);
                        sb2.append(". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.");
                        throw new RuntimeException(sb2.toString(), e2);
                    }
                }
            };
        }
        StringBuilder sb2 = new StringBuilder("Unable to create instance of ");
        sb2.append(clsA);
        sb2.append("; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.");
        final String string2 = sb2.toString();
        return new fs<T>() { // from class: com.facetec.sdk.fl.11
            @Override // com.facetec.sdk.fs
            public final T e() {
                throw new et(string2);
            }
        };
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.facetec.sdk.fl$16, reason: invalid class name */
    final class AnonymousClass16<T> implements fs<T> {
        public static int b;
        public static int e;
        private /* synthetic */ Type d;

        AnonymousClass16(Type type) {
            this.d = type;
        }

        @Override // com.facetec.sdk.fs
        public final T e() {
            Type type = this.d;
            if (type instanceof ParameterizedType) {
                Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                if (type2 instanceof Class) {
                    return (T) EnumSet.noneOf((Class) type2);
                }
                StringBuilder sb = new StringBuilder("Invalid EnumSet type: ");
                sb.append(this.d.toString());
                throw new et(sb.toString());
            }
            StringBuilder sb2 = new StringBuilder("Invalid EnumSet type: ");
            sb2.append(this.d.toString());
            throw new et(sb2.toString());
        }

        public static int c() {
            int i = b;
            b = i + 1;
            if (i % 5019868 != 0) {
                return e;
            }
            int iMyPid = Process.myPid();
            e = iMyPid;
            return iMyPid;
        }
    }

    private static <T> fs<T> d(Class<? super T> cls, ez.a aVar) {
        String strE;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        try {
            final Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            if (aVar != ez.a.ALLOW && (!ft.e(declaredConstructor, null) || (aVar == ez.a.BLOCK_ALL && !Modifier.isPublic(declaredConstructor.getModifiers())))) {
                StringBuilder sb = new StringBuilder("Unable to invoke no-args constructor of ");
                sb.append(cls);
                sb.append("; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.");
                final String string = sb.toString();
                return new fs<T>() { // from class: com.facetec.sdk.fl.20
                    @Override // com.facetec.sdk.fs
                    public final T e() {
                        throw new et(string);
                    }
                };
            }
            if (aVar == ez.a.ALLOW && (strE = gr.e(declaredConstructor)) != null) {
                return new AnonymousClass18(strE);
            }
            return new fs<T>() { // from class: com.facetec.sdk.fl.19
                @Override // com.facetec.sdk.fs
                public final T e() {
                    try {
                        return (T) declaredConstructor.newInstance(new Object[0]);
                    } catch (IllegalAccessException e2) {
                        throw gr.b(e2);
                    } catch (InstantiationException e3) {
                        StringBuilder sb2 = new StringBuilder("Failed to invoke constructor '");
                        sb2.append(gr.d(declaredConstructor));
                        sb2.append("' with no args");
                        throw new RuntimeException(sb2.toString(), e3);
                    } catch (InvocationTargetException e4) {
                        StringBuilder sb3 = new StringBuilder("Failed to invoke constructor '");
                        sb3.append(gr.d(declaredConstructor));
                        sb3.append("' with no args");
                        throw new RuntimeException(sb3.toString(), e4.getCause());
                    }
                }
            };
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.facetec.sdk.fl$18, reason: invalid class name */
    final class AnonymousClass18<T> implements fs<T> {
        public static int a;
        public static int e;
        private /* synthetic */ String b;

        AnonymousClass18(String str) {
            this.b = str;
        }

        @Override // com.facetec.sdk.fs
        public final T e() {
            throw new et(this.b);
        }

        public static int d() {
            int i = a;
            a = i + 1;
            if (i % 9164946 != 0) {
                return e;
            }
            int iMyPid = Process.myPid();
            e = iMyPid;
            return iMyPid;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.facetec.sdk.fl$10, reason: invalid class name */
    final class AnonymousClass10<T> implements fs<T> {
        public static int b;
        public static int c;

        AnonymousClass10() {
        }

        @Override // com.facetec.sdk.fs
        public final T e() {
            return (T) new fp();
        }

        public static int a() {
            int i = c;
            c = i + 1;
            if (i % 9663180 != 0) {
                return b;
            }
            int iUptimeMillis = (int) SystemClock.uptimeMillis();
            b = iUptimeMillis;
            return iUptimeMillis;
        }
    }

    public final String toString() {
        return this.a.toString();
    }

    public static int d() {
        int i = e;
        e = i + 1;
        if (i % 5362595 != 0) {
            return c;
        }
        int iNextInt = new Random().nextInt();
        c = iNextInt;
        return iNextInt;
    }
}
