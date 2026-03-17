package kotlin.reflect.jvm.internal;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a7\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0016\u0010\u0004\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\"\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"", "V", "Lkotlin/Function1;", "Ljava/lang/Class;", "compute", "Lkotlin/reflect/jvm/internal/CacheByClass;", "createCache", "(Lkotlin/jvm/functions/Function1;)Lkotlin/reflect/jvm/internal/CacheByClass;", "", "useClassValue", "Z"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class CacheByClassKt {
    private static final boolean useClassValue;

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
        useClassValue = ((Boolean) objM1872constructorimpl2).booleanValue();
    }

    public static final <V> CacheByClass<V> createCache(Function1<? super Class<?>, ? extends V> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        return useClassValue ? new ClassValueCache<>(function1) : new ConcurrentHashMapCache<>(function1);
    }
}
