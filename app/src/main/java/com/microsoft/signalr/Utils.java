package com.microsoft.signalr;

import com.dynatrace.android.agent.Global;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;

/* JADX INFO: loaded from: classes5.dex */
class Utils {
    Utils() {
    }

    public static String appendQueryString(String str, String str2) {
        if (str.contains(Global.QUESTION)) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("&");
            sb.append(str2);
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(Global.QUESTION);
        sb2.append(str2);
        return sb2.toString();
    }

    public static Class<?> typeToClass(Type type) {
        while (type != null) {
            if (type instanceof Class) {
                return (Class) type;
            }
            if (type instanceof GenericArrayType) {
                return Array.newInstance(typeToClass(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
            }
            if (type instanceof ParameterizedType) {
                type = ((ParameterizedType) type).getRawType();
            } else {
                if (type instanceof TypeVariable) {
                    Type[] bounds = ((TypeVariable) type).getBounds();
                    return bounds.length == 0 ? Object.class : typeToClass(bounds[0]);
                }
                if (type instanceof WildcardType) {
                    Type[] upperBounds = ((WildcardType) type).getUpperBounds();
                    return upperBounds.length == 0 ? Object.class : typeToClass(upperBounds[0]);
                }
                StringBuilder sb = new StringBuilder("Cannot handle type class: ");
                sb.append(type.getClass());
                throw new UnsupportedOperationException(sb.toString());
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T cast(Class<?> cls, Object obj) {
        return cls.isPrimitive() ? obj : (T) cls.cast(obj);
    }

    public static <T> T cast(Type type, Object obj) {
        return (T) cast(typeToClass(type), obj);
    }
}
