package com.squareup.moshi;

import com.squareup.moshi.internal.Util;
import java.lang.annotation.Annotation;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.reflect.TypesJVMKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001b\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0018\u0010\u0002\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\u0086\b¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0018\u0010\u0004\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\u0086\b¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0007\u001a\u00020\u0006*\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\u0007\u001a\u00020\u0006*\u0006\u0012\u0002\b\u00030\t¢\u0006\u0004\b\u0007\u0010\n\u001a\u0011\u0010\u0007\u001a\u00020\u0006*\u00020\u000b¢\u0006\u0004\b\u0007\u0010\f\u001a.\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000e\"\n\b\u0000\u0010\u0000\u0018\u0001*\u00020\r*\b\u0012\u0004\u0012\u00020\r0\u000eH\u0086\b¢\u0006\u0004\b\u000f\u0010\u0010\"\u0019\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0011*\u00020\u00058G¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"T", "Ljava/lang/reflect/WildcardType;", "subtypeOf", "()Ljava/lang/reflect/WildcardType;", "supertypeOf", "Ljava/lang/reflect/Type;", "Ljava/lang/reflect/GenericArrayType;", "asArrayType", "(Ljava/lang/reflect/Type;)Ljava/lang/reflect/GenericArrayType;", "Lkotlin/reflect/KClass;", "(Lkotlin/reflect/KClass;)Ljava/lang/reflect/GenericArrayType;", "Lkotlin/reflect/KType;", "(Lkotlin/reflect/KType;)Ljava/lang/reflect/GenericArrayType;", "", "", "nextAnnotations", "(Ljava/util/Set;)Ljava/util/Set;", "Ljava/lang/Class;", "getRawType", "(Ljava/lang/reflect/Type;)Ljava/lang/Class;", "rawType"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class _MoshiKotlinTypesExtensionsKt {
    public static final Class<?> getRawType(Type type) {
        Intrinsics.checkNotNullParameter(type, "");
        Class<?> rawType = Types.getRawType(type);
        Intrinsics.checkNotNullExpressionValue(rawType, "");
        return rawType;
    }

    public static final /* synthetic */ <T extends Annotation> Set<Annotation> nextAnnotations(Set<? extends Annotation> set) {
        Intrinsics.checkNotNullParameter(set, "");
        Intrinsics.reifiedOperationMarker(4, "T");
        return Types.nextAnnotations(set, Annotation.class);
    }

    public static final /* synthetic */ <T> WildcardType subtypeOf() {
        Intrinsics.reifiedOperationMarker(6, "T");
        Class javaType = TypesJVMKt.getJavaType((KType) null);
        if (javaType instanceof Class) {
            Class clsBoxIfPrimitive = Util.boxIfPrimitive((Class) javaType);
            Intrinsics.checkNotNullExpressionValue(clsBoxIfPrimitive, "");
            javaType = clsBoxIfPrimitive;
        }
        WildcardType wildcardTypeSubtypeOf = Types.subtypeOf(javaType);
        Intrinsics.checkNotNullExpressionValue(wildcardTypeSubtypeOf, "");
        return wildcardTypeSubtypeOf;
    }

    public static final /* synthetic */ <T> WildcardType supertypeOf() {
        Intrinsics.reifiedOperationMarker(6, "T");
        Class javaType = TypesJVMKt.getJavaType((KType) null);
        if (javaType instanceof Class) {
            Class clsBoxIfPrimitive = Util.boxIfPrimitive((Class) javaType);
            Intrinsics.checkNotNullExpressionValue(clsBoxIfPrimitive, "");
            javaType = clsBoxIfPrimitive;
        }
        WildcardType wildcardTypeSupertypeOf = Types.supertypeOf(javaType);
        Intrinsics.checkNotNullExpressionValue(wildcardTypeSupertypeOf, "");
        return wildcardTypeSupertypeOf;
    }

    public static final GenericArrayType asArrayType(KType kType) {
        Intrinsics.checkNotNullParameter(kType, "");
        return asArrayType(TypesJVMKt.getJavaType(kType));
    }

    public static final GenericArrayType asArrayType(KClass<?> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "");
        return asArrayType(JvmClassMappingKt.getJavaClass((KClass) kClass));
    }

    public static final GenericArrayType asArrayType(Type type) {
        Intrinsics.checkNotNullParameter(type, "");
        GenericArrayType genericArrayTypeArrayOf = Types.arrayOf(type);
        Intrinsics.checkNotNullExpressionValue(genericArrayTypeArrayOf, "");
        return genericArrayTypeArrayOf;
    }
}
