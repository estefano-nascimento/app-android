package kotlinx.serialization.internal;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001aQ\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\"\u0010\u0006\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00050\u0004\"\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u001d\u0010\u000b\u001a\u00020\n2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\r\u001a\u0004\u0018\u00010\u0000*\u0006\u0012\u0002\b\u00030\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a+\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\tH\u0000¢\u0006\u0004\b\u0007\u0010\u000f\u001aO\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\"\u0010\u0003\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00050\u0004\"\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0005H\u0000¢\u0006\u0004\b\u0010\u0010\b\u001aO\u0010\u0011\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\t2\"\u0010\u0003\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u00050\u0004\"\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0005H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\r\u001a\u00020\n*\u00020\u00002\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\tH\u0000¢\u0006\u0004\b\r\u0010\u0013\u001a\u0017\u0010\u0010\u001a\u00020\u0014*\u0006\u0012\u0002\b\u00030\tH\u0000¢\u0006\u0004\b\u0010\u0010\u0015\u001aM\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\n\b\u0001\u0010\u0016*\u0004\u0018\u00018\u0000*\u0012\u0012\u0004\u0012\u00028\u00010\u0017j\b\u0012\u0004\u0012\u00028\u0001`\u00182\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0000¢\u0006\u0004\b\u0011\u0010\u0019"}, d2 = {"", "T", "Ljava/lang/Class;", "p0", "", "Lkotlinx/serialization/KSerializer;", "p1", "IsEnabledMessage", "(Ljava/lang/Class;[Lkotlinx/serialization/KSerializer;)Lkotlinx/serialization/KSerializer;", "Lkotlin/reflect/KClass;", "", "IsEnabledMessageCompanion", "(Lkotlin/reflect/KClass;)Z", "ColorUtilsCompanion", "(Ljava/lang/Class;)Ljava/lang/Object;", "(Lkotlin/reflect/KClass;)Lkotlinx/serialization/KSerializer;", "ColorUtils", "FlutterError", "(Lkotlin/reflect/KClass;[Lkotlinx/serialization/KSerializer;)Lkotlinx/serialization/KSerializer;", "(Ljava/lang/Object;Lkotlin/reflect/KClass;)Z", "", "(Lkotlin/reflect/KClass;)Ljava/lang/Void;", "E", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", "(Ljava/util/ArrayList;Lkotlin/reflect/KClass;)[Ljava/lang/Object;"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class PlatformKt {
    public static final <T> KSerializer<T> IsEnabledMessage(KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "");
        KSerializer[] kSerializerArr = new KSerializer[0];
        Intrinsics.checkNotNullParameter(kClass, "");
        Intrinsics.checkNotNullParameter(kSerializerArr, "");
        return ColorUtils(JvmClassMappingKt.getJavaClass((KClass) kClass), (KSerializer[]) Arrays.copyOf(kSerializerArr, 0));
    }

    public static final <T, E extends T> E[] FlutterError(ArrayList<E> arrayList, KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(arrayList, "");
        Intrinsics.checkNotNullParameter(kClass, "");
        Object objNewInstance = Array.newInstance((Class<?>) JvmClassMappingKt.getJavaClass((KClass) kClass), arrayList.size());
        Intrinsics.checkNotNull(objNewInstance, "");
        E[] eArr = (E[]) arrayList.toArray((Object[]) objNewInstance);
        Intrinsics.checkNotNullExpressionValue(eArr, "");
        return eArr;
    }

    public static final Void ColorUtils(KClass<?> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "");
        Platform_commonKt.ColorUtils(kClass);
        throw new KotlinNothingValueException();
    }

    public static final <T> KSerializer<T> FlutterError(KClass<T> kClass, KSerializer<Object>... kSerializerArr) {
        Intrinsics.checkNotNullParameter(kClass, "");
        Intrinsics.checkNotNullParameter(kSerializerArr, "");
        return ColorUtils(JvmClassMappingKt.getJavaClass((KClass) kClass), (KSerializer[]) Arrays.copyOf(kSerializerArr, kSerializerArr.length));
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b8, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0141, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static <T> kotlinx.serialization.KSerializer<T> ColorUtils(java.lang.Class<T> r14, kotlinx.serialization.KSerializer<java.lang.Object>... r15) throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instruction units count: 401
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.internal.PlatformKt.ColorUtils(java.lang.Class, kotlinx.serialization.KSerializer[]):kotlinx.serialization.KSerializer");
    }

    private static final <T> KSerializer<T> IsEnabledMessage(Class<?> cls, KSerializer<Object>... kSerializerArr) throws IllegalAccessException, InvocationTargetException {
        Class[] clsArr;
        Object objColorUtilsCompanion = ColorUtilsCompanion(cls);
        if (objColorUtilsCompanion == null) {
            return null;
        }
        try {
            if (kSerializerArr.length != 0) {
                int length = kSerializerArr.length;
                Class[] clsArr2 = new Class[length];
                for (int i = 0; i < length; i++) {
                    clsArr2[i] = KSerializer.class;
                }
                clsArr = clsArr2;
            } else {
                clsArr = new Class[0];
            }
            Object objInvoke = objColorUtilsCompanion.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(objColorUtilsCompanion, Arrays.copyOf(kSerializerArr, kSerializerArr.length));
            if (objInvoke instanceof KSerializer) {
                return (KSerializer) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                throw e;
            }
            String message = cause.getMessage();
            if (message == null) {
                message = e.getMessage();
            }
            throw new InvocationTargetException(cause, message);
        }
    }

    private static final Object ColorUtilsCompanion(Class<?> cls) {
        try {
            Field declaredField = cls.getDeclaredField("Companion");
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final boolean ColorUtilsCompanion(Object obj, KClass<?> kClass) {
        Intrinsics.checkNotNullParameter(obj, "");
        Intrinsics.checkNotNullParameter(kClass, "");
        return JvmClassMappingKt.getJavaObjectType(kClass).isInstance(obj);
    }

    public static final boolean IsEnabledMessageCompanion(KClass<Object> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "");
        return JvmClassMappingKt.getJavaClass((KClass) kClass).isArray();
    }
}
