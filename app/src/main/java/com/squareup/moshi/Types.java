package com.squareup.moshi;

import com.dynatrace.android.agent.Global;
import com.google.maps.android.BuildConfig;
import com.squareup.moshi.internal.Util;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
public final class Types {
    private Types() {
    }

    public static String generatedJsonAdapterName(Class<?> cls) {
        if (cls.getAnnotation(JsonClass.class) == null) {
            StringBuilder sb = new StringBuilder("Class does not have a JsonClass annotation: ");
            sb.append(cls);
            throw new IllegalArgumentException(sb.toString());
        }
        return generatedJsonAdapterName(cls.getName());
    }

    public static String generatedJsonAdapterName(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str.replace("$", Global.UNDERSCORE));
        sb.append("JsonAdapter");
        return sb.toString();
    }

    @Nullable
    public static Set<? extends Annotation> nextAnnotations(Set<? extends Annotation> set, Class<? extends Annotation> cls) {
        if (!cls.isAnnotationPresent(JsonQualifier.class)) {
            StringBuilder sb = new StringBuilder();
            sb.append(cls);
            sb.append(" is not a JsonQualifier.");
            throw new IllegalArgumentException(sb.toString());
        }
        if (set.isEmpty()) {
            return null;
        }
        for (Annotation annotation : set) {
            if (cls.equals(annotation.annotationType())) {
                LinkedHashSet linkedHashSet = new LinkedHashSet(set);
                linkedHashSet.remove(annotation);
                return Collections.unmodifiableSet(linkedHashSet);
            }
        }
        return null;
    }

    public static ParameterizedType newParameterizedType(Type type, Type... typeArr) {
        if (typeArr.length == 0) {
            StringBuilder sb = new StringBuilder("Missing type arguments for ");
            sb.append(type);
            throw new IllegalArgumentException(sb.toString());
        }
        return new Util.ParameterizedTypeImpl(null, type, typeArr);
    }

    public static ParameterizedType newParameterizedTypeWithOwner(Type type, Type type2, Type... typeArr) {
        if (typeArr.length == 0) {
            StringBuilder sb = new StringBuilder("Missing type arguments for ");
            sb.append(type2);
            throw new IllegalArgumentException(sb.toString());
        }
        return new Util.ParameterizedTypeImpl(type, type2, typeArr);
    }

    public static GenericArrayType arrayOf(Type type) {
        return new Util.GenericArrayTypeImpl(type);
    }

    public static WildcardType subtypeOf(Type type) {
        return new Util.WildcardTypeImpl(type instanceof WildcardType ? ((WildcardType) type).getUpperBounds() : new Type[]{type}, Util.EMPTY_TYPE_ARRAY);
    }

    public static WildcardType supertypeOf(Type type) {
        return new Util.WildcardTypeImpl(new Type[]{Object.class}, type instanceof WildcardType ? ((WildcardType) type).getLowerBounds() : new Type[]{type});
    }

    public static Class<?> getRawType(Type type) {
        while (!(type instanceof Class)) {
            if (type instanceof ParameterizedType) {
                return (Class) ((ParameterizedType) type).getRawType();
            }
            if (type instanceof GenericArrayType) {
                return Array.newInstance(getRawType(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
            }
            if (type instanceof TypeVariable) {
                return Object.class;
            }
            if (type instanceof WildcardType) {
                type = ((WildcardType) type).getUpperBounds()[0];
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

    public static Type collectionElementType(Type type, Class<?> cls) {
        Type supertype = getSupertype(type, cls, Collection.class);
        if (supertype instanceof WildcardType) {
            supertype = ((WildcardType) supertype).getUpperBounds()[0];
        }
        if (supertype instanceof ParameterizedType) {
            return ((ParameterizedType) supertype).getActualTypeArguments()[0];
        }
        return Object.class;
    }

    public static boolean equals(@Nullable Type type, @Nullable Type type2) {
        Type[] actualTypeArguments;
        Type[] actualTypeArguments2;
        while (type != type2) {
            if (type instanceof Class) {
                if (type2 instanceof GenericArrayType) {
                    type = ((Class) type).getComponentType();
                    type2 = ((GenericArrayType) type2).getGenericComponentType();
                } else {
                    return type.equals(type2);
                }
            } else {
                if (type instanceof ParameterizedType) {
                    if (!(type2 instanceof ParameterizedType)) {
                        return false;
                    }
                    ParameterizedType parameterizedType = (ParameterizedType) type;
                    ParameterizedType parameterizedType2 = (ParameterizedType) type2;
                    if (parameterizedType instanceof Util.ParameterizedTypeImpl) {
                        actualTypeArguments = ((Util.ParameterizedTypeImpl) parameterizedType).typeArguments;
                    } else {
                        actualTypeArguments = parameterizedType.getActualTypeArguments();
                    }
                    if (parameterizedType2 instanceof Util.ParameterizedTypeImpl) {
                        actualTypeArguments2 = ((Util.ParameterizedTypeImpl) parameterizedType2).typeArguments;
                    } else {
                        actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
                    }
                    return equals(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(actualTypeArguments, actualTypeArguments2);
                }
                if (type instanceof GenericArrayType) {
                    if (type2 instanceof Class) {
                        Class<?> componentType = ((Class) type2).getComponentType();
                        type2 = ((GenericArrayType) type).getGenericComponentType();
                        type = componentType;
                    } else {
                        if (!(type2 instanceof GenericArrayType)) {
                            return false;
                        }
                        type = ((GenericArrayType) type).getGenericComponentType();
                        type2 = ((GenericArrayType) type2).getGenericComponentType();
                    }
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
        }
        return true;
    }

    @Deprecated
    public static Set<? extends Annotation> getFieldJsonQualifierAnnotations(Class<?> cls, String str) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            declaredField.setAccessible(true);
            Annotation[] declaredAnnotations = declaredField.getDeclaredAnnotations();
            LinkedHashSet linkedHashSet = new LinkedHashSet(declaredAnnotations.length);
            for (Annotation annotation : declaredAnnotations) {
                if (annotation.annotationType().isAnnotationPresent(JsonQualifier.class)) {
                    linkedHashSet.add(annotation);
                }
            }
            return Collections.unmodifiableSet(linkedHashSet);
        } catch (NoSuchFieldException e) {
            StringBuilder sb = new StringBuilder("Could not access field ");
            sb.append(str);
            sb.append(" on class ");
            sb.append(cls.getCanonicalName());
            throw new IllegalArgumentException(sb.toString(), e);
        }
    }

    static <T extends Annotation> T createJsonQualifierImplementation(final Class<T> cls) {
        if (!cls.isAnnotation()) {
            StringBuilder sb = new StringBuilder();
            sb.append(cls);
            sb.append(" must be an annotation.");
            throw new IllegalArgumentException(sb.toString());
        }
        if (!cls.isAnnotationPresent(JsonQualifier.class)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(cls);
            sb2.append(" must have @JsonQualifier.");
            throw new IllegalArgumentException(sb2.toString());
        }
        if (cls.getDeclaredMethods().length != 0) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(cls);
            sb3.append(" must not declare methods.");
            throw new IllegalArgumentException(sb3.toString());
        }
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: com.squareup.moshi.Types.1
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
            @Override // java.lang.reflect.InvocationHandler
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.lang.Object invoke(java.lang.Object r7, java.lang.reflect.Method r8, java.lang.Object[] r9) throws java.lang.Throwable {
                /*
                    r6 = this;
                    java.lang.String r0 = r8.getName()
                    r0.hashCode()
                    int r1 = r0.hashCode()
                    r2 = 3
                    r3 = 2
                    r4 = 1
                    r5 = 0
                    switch(r1) {
                        case -1776922004: goto L31;
                        case -1295482945: goto L27;
                        case 147696667: goto L1d;
                        case 1444986633: goto L13;
                        default: goto L12;
                    }
                L12:
                    goto L3b
                L13:
                    java.lang.String r1 = "annotationType"
                    boolean r0 = r0.equals(r1)
                    if (r0 == 0) goto L3b
                    r0 = r2
                    goto L3c
                L1d:
                    java.lang.String r1 = "hashCode"
                    boolean r0 = r0.equals(r1)
                    if (r0 == 0) goto L3b
                    r0 = r3
                    goto L3c
                L27:
                    java.lang.String r1 = "equals"
                    boolean r0 = r0.equals(r1)
                    if (r0 == 0) goto L3b
                    r0 = r4
                    goto L3c
                L31:
                    java.lang.String r1 = "toString"
                    boolean r0 = r0.equals(r1)
                    if (r0 == 0) goto L3b
                    r0 = r5
                    goto L3c
                L3b:
                    r0 = -1
                L3c:
                    if (r0 == 0) goto L5e
                    if (r0 == r4) goto L51
                    if (r0 == r3) goto L4c
                    if (r0 == r2) goto L49
                    java.lang.Object r7 = r8.invoke(r7, r9)
                    return r7
                L49:
                    java.lang.Class r7 = r1
                    return r7
                L4c:
                    java.lang.Integer r7 = java.lang.Integer.valueOf(r5)
                    return r7
                L51:
                    r7 = r9[r5]
                    java.lang.Class r8 = r1
                    boolean r7 = r8.isInstance(r7)
                    java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
                    return r7
                L5e:
                    java.lang.StringBuilder r7 = new java.lang.StringBuilder
                    java.lang.String r8 = "@"
                    r7.<init>(r8)
                    java.lang.Class r8 = r1
                    java.lang.String r8 = r8.getName()
                    r7.append(r8)
                    java.lang.String r8 = "()"
                    r7.append(r8)
                    java.lang.String r7 = r7.toString()
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: com.squareup.moshi.Types.AnonymousClass1.invoke(java.lang.Object, java.lang.reflect.Method, java.lang.Object[]):java.lang.Object");
            }
        });
    }

    static Type[] mapKeyAndValueTypes(Type type, Class<?> cls) {
        if (type == Properties.class) {
            return new Type[]{String.class, String.class};
        }
        Type supertype = getSupertype(type, cls, Map.class);
        return supertype instanceof ParameterizedType ? ((ParameterizedType) supertype).getActualTypeArguments() : new Type[]{Object.class, Object.class};
    }

    static Type getSupertype(Type type, Class<?> cls, Class<?> cls2) {
        if (!cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException();
        }
        return Util.resolve(type, cls, Util.getGenericSupertype(type, cls, cls2));
    }

    static Type getGenericSuperclass(Type type) {
        Class<?> rawType = getRawType(type);
        return Util.resolve(type, rawType, rawType.getGenericSuperclass());
    }

    static Type arrayComponentType(Type type) {
        if (type instanceof GenericArrayType) {
            return ((GenericArrayType) type).getGenericComponentType();
        }
        if (type instanceof Class) {
            return ((Class) type).getComponentType();
        }
        return null;
    }
}
