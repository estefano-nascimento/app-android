package kotlinx.coroutines.internal;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007j\u0002`\b2\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lkotlinx/coroutines/internal/ClassValueCtorCache;", "Lkotlinx/coroutines/internal/CtorCache;", "<init>", "()V", "Ljava/lang/Class;", "", "p0", "Lkotlin/Function1;", "Lkotlinx/coroutines/internal/Ctor;", "IsEnabledMessageCompanion", "(Ljava/lang/Class;)Lkotlin/jvm/functions/Function1;", "Lkotlinx/coroutines/internal/ClassValueCtorCache$cache$1;", "ColorUtilsCompanion", "Lkotlinx/coroutines/internal/ClassValueCtorCache$cache$1;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ClassValueCtorCache extends CtorCache {
    public static final ClassValueCtorCache INSTANCE = new ClassValueCtorCache();

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private static final ClassValueCtorCache$cache$1 IsEnabledMessage = new ClassValue<Function1<? super Throwable, ? extends Throwable>>() { // from class: kotlinx.coroutines.internal.ClassValueCtorCache$cache$1
        @Override // java.lang.ClassValue
        public final /* synthetic */ Function1<? super Throwable, ? extends Throwable> computeValue(Class cls) {
            Intrinsics.checkNotNull(cls, "");
            return ExceptionsConstructorKt.ColorUtils(cls);
        }
    };

    private ClassValueCtorCache() {
    }

    @Override // kotlinx.coroutines.internal.CtorCache
    public final Function1<Throwable, Throwable> IsEnabledMessageCompanion(Class<? extends Throwable> p0) {
        return (Function1) IsEnabledMessage.get(p0);
    }
}
