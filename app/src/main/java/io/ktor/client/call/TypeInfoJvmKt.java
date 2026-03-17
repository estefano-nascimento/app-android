package io.ktor.client.call;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0002\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\u0086\b¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\b\u001a\u00020\u0007*\u00020\u00042\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0000¢\u0006\u0004\b\b\u0010\t*\n\u0010\u000b\"\u00020\n2\u00020\n"}, d2 = {"T", "Lio/ktor/client/call/TypeInfo;", "typeInfo", "()Lio/ktor/client/call/TypeInfo;", "", "Lkotlin/reflect/KClass;", "type", "", "instanceOf", "(Ljava/lang/Object;Lkotlin/reflect/KClass;)Z", "Ljava/lang/reflect/Type;", "FlutterError"}, k = 2, mv = {1, 4, 1})
public final class TypeInfoJvmKt {
    public static final /* synthetic */ <T> TypeInfo typeInfo() {
        Intrinsics.needClassReification();
        Type genericSuperclass = new TypeBase<T>() { // from class: io.ktor.client.call.TypeInfoJvmKt$typeInfo$base$1
        }.getClass().getGenericSuperclass();
        Intrinsics.checkNotNull(genericSuperclass);
        if (genericSuperclass != null) {
            Type[] actualTypeArguments = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
            Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "");
            Object objFirst = ArraysKt.first(actualTypeArguments);
            Intrinsics.checkNotNull(objFirst);
            Intrinsics.reifiedOperationMarker(4, "T");
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
            Intrinsics.reifiedOperationMarker(6, "T");
            return new TypeInfo(orCreateKotlinClass, (Type) objFirst, null);
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
    }

    public static final boolean instanceOf(Object obj, KClass<?> kClass) {
        Intrinsics.checkNotNullParameter(obj, "");
        Intrinsics.checkNotNullParameter(kClass, "");
        return JvmClassMappingKt.getJavaClass((KClass) kClass).isInstance(obj);
    }
}
