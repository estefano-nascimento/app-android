package com.facetec.sdk;

import com.dynatrace.android.agent.Global;
import com.google.maps.android.BuildConfig;
import com.tencent.youtu.sdkkitframework.common.WeJson;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Properties;

/* JADX INFO: loaded from: classes4.dex */
public final class fn {
    private static /* synthetic */ boolean d = true;
    static final Type[] e = new Type[0];

    private fn() {
        throw new UnsupportedOperationException();
    }

    private static ParameterizedType a(Type type, Type type2, Type... typeArr) {
        return new d(type, type2, typeArr);
    }

    private static GenericArrayType h(Type type) {
        return new b(type);
    }

    private static WildcardType i(Type type) {
        return new a(type instanceof WildcardType ? ((WildcardType) type).getUpperBounds() : new Type[]{type}, e);
    }

    private static WildcardType f(Type type) {
        return new a(new Type[]{Object.class}, type instanceof WildcardType ? ((WildcardType) type).getLowerBounds() : new Type[]{type});
    }

    public static Type d(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            boolean zIsArray = cls.isArray();
            Type bVar = cls;
            if (zIsArray) {
                bVar = new b(d(cls.getComponentType()));
            }
            return bVar;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new d(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return new b(((GenericArrayType) type).getGenericComponentType());
        }
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        return new a(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
    }

    public static Class<?> e(Type type) {
        while (!(type instanceof Class)) {
            if (type instanceof ParameterizedType) {
                Type rawType = ((ParameterizedType) type).getRawType();
                fk.b(rawType instanceof Class);
                return (Class) rawType;
            }
            if (type instanceof GenericArrayType) {
                return Array.newInstance(e(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
            }
            if (type instanceof TypeVariable) {
                return Object.class;
            }
            if (type instanceof WildcardType) {
                Type[] upperBounds = ((WildcardType) type).getUpperBounds();
                if (!d && upperBounds.length != 1) {
                    throw new AssertionError();
                }
                type = upperBounds[0];
            } else {
                String name = type == null ? BuildConfig.TRAVIS : type.getClass().getName();
                StringBuilder sb = new StringBuilder("Expected a Class, ParameterizedType, or GenericArrayType, but <");
                sb.append(type);
                sb.append("> is of type ");
                sb.append(name);
                throw new IllegalArgumentException(sb.toString());
            }
        }
        return (Class) type;
    }

    private static boolean d(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static boolean a(Type type, Type type2) {
        while (type != type2) {
            if (type instanceof Class) {
                return type.equals(type2);
            }
            if (type instanceof ParameterizedType) {
                if (!(type2 instanceof ParameterizedType)) {
                    return false;
                }
                ParameterizedType parameterizedType = (ParameterizedType) type;
                ParameterizedType parameterizedType2 = (ParameterizedType) type2;
                return d(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
            }
            if (type instanceof GenericArrayType) {
                if (!(type2 instanceof GenericArrayType)) {
                    return false;
                }
                type = ((GenericArrayType) type).getGenericComponentType();
                type2 = ((GenericArrayType) type2).getGenericComponentType();
            } else {
                if (type instanceof WildcardType) {
                    if (!(type2 instanceof WildcardType)) {
                        return false;
                    }
                    WildcardType wildcardType = (WildcardType) type;
                    WildcardType wildcardType2 = (WildcardType) type2;
                    return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
                }
                if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
                    return false;
                }
                TypeVariable typeVariable = (TypeVariable) type;
                TypeVariable typeVariable2 = (TypeVariable) type2;
                return typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName());
            }
        }
        return true;
    }

    public static String c(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0037 A[LOOP:2: B:19:0x0037->B:28:0x0051, LOOP_START, PHI: r5
      0x0037: PHI (r5v2 java.lang.Class<?>) = (r5v1 java.lang.Class<?>), (r5v4 java.lang.Class<?>) binds: [B:18:0x0035, B:28:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0053 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.reflect.Type d(java.lang.reflect.Type r4, java.lang.Class<?> r5, java.lang.Class<?> r6) {
        /*
        L0:
            if (r6 != r5) goto L3
            return r4
        L3:
            boolean r4 = r6.isInterface()
            if (r4 == 0) goto L31
            java.lang.Class[] r4 = r5.getInterfaces()
            int r0 = r4.length
            r1 = 0
        Lf:
            if (r1 >= r0) goto L31
            r2 = r4[r1]
            if (r2 != r6) goto L1c
            java.lang.reflect.Type[] r4 = r5.getGenericInterfaces()
            r4 = r4[r1]
            return r4
        L1c:
            boolean r2 = r6.isAssignableFrom(r2)
            if (r2 == 0) goto L2e
            java.lang.reflect.Type[] r5 = r5.getGenericInterfaces()
            r5 = r5[r1]
            r4 = r4[r1]
        L2a:
            r3 = r5
            r5 = r4
            r4 = r3
            goto L0
        L2e:
            int r1 = r1 + 1
            goto Lf
        L31:
            boolean r4 = r5.isInterface()
            if (r4 != 0) goto L53
        L37:
            java.lang.Class<java.lang.Object> r4 = java.lang.Object.class
            if (r5 == r4) goto L53
            java.lang.Class r4 = r5.getSuperclass()
            if (r4 != r6) goto L46
            java.lang.reflect.Type r4 = r5.getGenericSuperclass()
            return r4
        L46:
            boolean r0 = r6.isAssignableFrom(r4)
            if (r0 == 0) goto L51
            java.lang.reflect.Type r5 = r5.getGenericSuperclass()
            goto L2a
        L51:
            r5 = r4
            goto L37
        L53:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fn.d(java.lang.reflect.Type, java.lang.Class, java.lang.Class):java.lang.reflect.Type");
    }

    private static Type a(Type type, Class<?> cls, Class<?> cls2) {
        if (type instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type).getUpperBounds();
            if (!d && upperBounds.length != 1) {
                throw new AssertionError();
            }
            type = upperBounds[0];
        }
        fk.b(cls2.isAssignableFrom(cls));
        return c(type, cls, d(type, cls, cls2));
    }

    public static Type a(Type type) {
        if (type instanceof GenericArrayType) {
            return ((GenericArrayType) type).getGenericComponentType();
        }
        return ((Class) type).getComponentType();
    }

    public static Type a(Type type, Class<?> cls) {
        Type typeA = a(type, cls, (Class<?>) Collection.class);
        if (typeA instanceof ParameterizedType) {
            return ((ParameterizedType) typeA).getActualTypeArguments()[0];
        }
        return Object.class;
    }

    public static Type[] b(Type type, Class<?> cls) {
        if (type == Properties.class) {
            return new Type[]{String.class, String.class};
        }
        Type typeA = a(type, cls, (Class<?>) Map.class);
        return typeA instanceof ParameterizedType ? ((ParameterizedType) typeA).getActualTypeArguments() : new Type[]{Object.class, Object.class};
    }

    public static Type c(Type type, Class<?> cls, Type type2) {
        return c(type, cls, type2, new HashMap());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0048  */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object, java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.reflect.ParameterizedType] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.reflect.GenericArrayType] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.Map, java.util.Map<java.lang.reflect.TypeVariable<?>, java.lang.reflect.Type>] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.reflect.Type c(java.lang.reflect.Type r9, java.lang.Class<?> r10, java.lang.reflect.Type r11, java.util.Map<java.lang.reflect.TypeVariable<?>, java.lang.reflect.Type> r12) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fn.c(java.lang.reflect.Type, java.lang.Class, java.lang.reflect.Type, java.util.Map):java.lang.reflect.Type");
    }

    private static Type c(Type type, Class<?> cls, TypeVariable<?> typeVariable) {
        Class<?> clsC = c(typeVariable);
        if (clsC == null) {
            return typeVariable;
        }
        Type typeD = d(type, cls, clsC);
        if (!(typeD instanceof ParameterizedType)) {
            return typeVariable;
        }
        return ((ParameterizedType) typeD).getActualTypeArguments()[a(clsC.getTypeParameters(), typeVariable)];
    }

    private static int a(Object[] objArr, Object obj) {
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            if (obj.equals(objArr[i])) {
                return i;
            }
        }
        throw new NoSuchElementException();
    }

    private static Class<?> c(TypeVariable<?> typeVariable) {
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }

    static void b(Type type) {
        fk.b(((type instanceof Class) && ((Class) type).isPrimitive()) ? false : true);
    }

    static final class d implements Serializable, ParameterizedType {
        private final Type b;
        private final Type c;
        private final Type[] d;

        @Override // java.lang.reflect.ParameterizedType
        public final Type getOwnerType() {
            return this.b;
        }

        @Override // java.lang.reflect.ParameterizedType
        public final Type getRawType() {
            return this.c;
        }

        public d(Type type, Type type2, Type... typeArr) {
            Objects.requireNonNull(type2);
            if (type2 instanceof Class) {
                Class cls = (Class) type2;
                boolean z = true;
                boolean z2 = Modifier.isStatic(cls.getModifiers()) || cls.getEnclosingClass() == null;
                if (type == null && !z2) {
                    z = false;
                }
                fk.b(z);
            }
            this.b = type == null ? null : fn.d(type);
            this.c = fn.d(type2);
            Type[] typeArr2 = (Type[]) typeArr.clone();
            this.d = typeArr2;
            int length = typeArr2.length;
            for (int i = 0; i < length; i++) {
                Objects.requireNonNull(this.d[i]);
                fn.b(this.d[i]);
                Type[] typeArr3 = this.d;
                typeArr3[i] = fn.d(typeArr3[i]);
            }
        }

        @Override // java.lang.reflect.ParameterizedType
        public final Type[] getActualTypeArguments() {
            return (Type[]) this.d.clone();
        }

        public final boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && fn.a(this, (ParameterizedType) obj);
        }

        public final int hashCode() {
            int iHashCode = Arrays.hashCode(this.d);
            int iHashCode2 = this.c.hashCode();
            Type type = this.b;
            return (iHashCode ^ iHashCode2) ^ (type != null ? type.hashCode() : 0);
        }

        public final String toString() {
            int length = this.d.length;
            if (length == 0) {
                return fn.c(this.c);
            }
            StringBuilder sb = new StringBuilder((length + 1) * 30);
            sb.append(fn.c(this.c));
            sb.append("<");
            sb.append(fn.c(this.d[0]));
            for (int i = 1; i < length; i++) {
                sb.append(", ");
                sb.append(fn.c(this.d[i]));
            }
            sb.append(">");
            return sb.toString();
        }
    }

    static final class b implements Serializable, GenericArrayType {
        private final Type e;

        @Override // java.lang.reflect.GenericArrayType
        public final Type getGenericComponentType() {
            return this.e;
        }

        public b(Type type) {
            Objects.requireNonNull(type);
            this.e = fn.d(type);
        }

        public final boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && fn.a(this, (GenericArrayType) obj);
        }

        public final int hashCode() {
            return this.e.hashCode();
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(fn.c(this.e));
            sb.append(WeJson.EMPTY_ARR);
            return sb.toString();
        }
    }

    static final class a implements Serializable, WildcardType {
        private final Type a;
        private final Type e;

        @Override // java.lang.reflect.WildcardType
        public final Type[] getUpperBounds() {
            return new Type[]{this.a};
        }

        public a(Type[] typeArr, Type[] typeArr2) {
            fk.b(typeArr2.length <= 1);
            fk.b(typeArr.length == 1);
            if (typeArr2.length == 1) {
                Objects.requireNonNull(typeArr2[0]);
                fn.b(typeArr2[0]);
                fk.b(typeArr[0] == Object.class);
                this.e = fn.d(typeArr2[0]);
                this.a = Object.class;
                return;
            }
            Objects.requireNonNull(typeArr[0]);
            fn.b(typeArr[0]);
            this.e = null;
            this.a = fn.d(typeArr[0]);
        }

        @Override // java.lang.reflect.WildcardType
        public final Type[] getLowerBounds() {
            Type type = this.e;
            return type != null ? new Type[]{type} : fn.e;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof WildcardType) && fn.a(this, (WildcardType) obj);
        }

        public final int hashCode() {
            Type type = this.e;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.a.hashCode() + 31);
        }

        public final String toString() {
            if (this.e != null) {
                StringBuilder sb = new StringBuilder("? super ");
                sb.append(fn.c(this.e));
                return sb.toString();
            }
            if (this.a == Object.class) {
                return Global.QUESTION;
            }
            StringBuilder sb2 = new StringBuilder("? extends ");
            sb2.append(fn.c(this.a));
            return sb2.toString();
        }
    }
}
