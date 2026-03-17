package kotlinx.serialization.internal;

import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlinx.serialization.KSerializer;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a;\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\u001e\u0010\u0004\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00030\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001aI\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0004\b\u0000\u0010\u00002,\u0010\u0004\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00030\bH\u0000¢\u0006\u0004\b\r\u0010\u000e\"\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010"}, d2 = {"T", "Lkotlin/Function1;", "Lkotlin/reflect/KClass;", "Lkotlinx/serialization/KSerializer;", "p0", "Lkotlinx/serialization/internal/SerializerCache;", "ColorUtils", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/serialization/internal/SerializerCache;", "Lkotlin/Function2;", "", "", "Lkotlin/reflect/KType;", "Lkotlinx/serialization/internal/ParametrizedSerializerCache;", "IsEnabledMessageCompanion", "(Lkotlin/jvm/functions/Function2;)Lkotlinx/serialization/internal/ParametrizedSerializerCache;", "", "Z", "IsEnabledMessage"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class CachingKt {
    private static final boolean ColorUtils;

    static {
        Object objM1872constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(Class.forName("java.lang.ClassValue"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m1879isSuccessimpl(objM1872constructorimpl)) {
            Result.Companion companion3 = Result.INSTANCE;
            objM1872constructorimpl = Boolean.TRUE;
        }
        Object objM1872constructorimpl2 = Result.m1872constructorimpl(objM1872constructorimpl);
        if (Result.m1878isFailureimpl(objM1872constructorimpl2)) {
            objM1872constructorimpl2 = Boolean.FALSE;
        }
        ColorUtils = ((Boolean) objM1872constructorimpl2).booleanValue();
    }

    public static final <T> SerializerCache<T> ColorUtils(Function1<? super KClass<?>, ? extends KSerializer<T>> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        return ColorUtils ? new ClassValueCache<>(function1) : new ConcurrentHashMapCache<>(function1);
    }

    public static final <T> ParametrizedSerializerCache<T> IsEnabledMessageCompanion(Function2<? super KClass<Object>, ? super List<? extends KType>, ? extends KSerializer<T>> function2) {
        Intrinsics.checkNotNullParameter(function2, "");
        return ColorUtils ? new ClassValueParametrizedCache<>(function2) : new ConcurrentHashMapParametrizedCache<>(function2);
    }
}
