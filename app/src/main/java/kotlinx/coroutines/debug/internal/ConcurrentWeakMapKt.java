package kotlinx.coroutines.debug.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.Symbol;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u0014\u0010\u0004\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0002\"\u0014\u0010\u0001\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/debug/internal/Marked;", "ColorUtils", "Lkotlinx/coroutines/debug/internal/Marked;", "ColorUtilsCompanion", "IsEnabledMessage", "Lkotlinx/coroutines/internal/Symbol;", "Lkotlinx/coroutines/internal/Symbol;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ConcurrentWeakMapKt {
    private static final Symbol ColorUtilsCompanion = new Symbol("REHASH");
    private static final Marked ColorUtils = new Marked(null);
    private static final Marked IsEnabledMessage = new Marked(Boolean.TRUE);

    public static final /* synthetic */ Marked FlutterError(Object obj) {
        return obj == null ? ColorUtils : Intrinsics.areEqual(obj, Boolean.TRUE) ? IsEnabledMessage : new Marked(obj);
    }

    public static final /* synthetic */ Void ColorUtilsCompanion() {
        throw new UnsupportedOperationException("not implemented");
    }
}
