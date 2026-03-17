package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.ScopeCoroutine;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R(\u0010\u0016\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Lkotlinx/coroutines/UndispatchedCoroutine;", "T", "Lkotlinx/coroutines/internal/ScopeCoroutine;", "Lkotlin/coroutines/CoroutineContext;", "p0", "Lkotlin/coroutines/Continuation;", "p1", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)V", "", "", "FlutterError", "(Ljava/lang/Object;)V", "", "ArtificialStackFrames", "()Z", "threadLocalIsSet", "Z", "Ljava/lang/ThreadLocal;", "Lkotlin/Pair;", "IsEnabledMessage", "Ljava/lang/ThreadLocal;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class UndispatchedCoroutine<T> extends ScopeCoroutine<T> {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final ThreadLocal<Pair<CoroutineContext, Object>> ColorUtilsCompanion;
    volatile boolean threadLocalIsSet;

    public UndispatchedCoroutine(CoroutineContext coroutineContext, Continuation<? super T> continuation) {
        super(coroutineContext.get(UndispatchedMarker.INSTANCE) == null ? coroutineContext.plus(UndispatchedMarker.INSTANCE) : coroutineContext, continuation);
        ThreadLocal<Pair<CoroutineContext, Object>> threadLocal = new ThreadLocal<>();
        this.ColorUtilsCompanion = threadLocal;
        if (continuation.getColorUtilsCompanion().get(ContinuationInterceptor.INSTANCE) instanceof CoroutineDispatcher) {
            return;
        }
        Object objColorUtilsCompanion = ThreadContextKt.ColorUtilsCompanion(coroutineContext, null);
        ThreadContextKt.IsEnabledMessageCompanion(coroutineContext, objColorUtilsCompanion);
        this.threadLocalIsSet = true;
        threadLocal.set(TuplesKt.to(coroutineContext, objColorUtilsCompanion));
    }

    public final boolean ArtificialStackFrames() {
        boolean z = this.threadLocalIsSet && this.ColorUtilsCompanion.get() == null;
        this.ColorUtilsCompanion.remove();
        return !z;
    }

    @Override // kotlinx.coroutines.internal.ScopeCoroutine, kotlinx.coroutines.AbstractCoroutine
    public final void FlutterError(Object p0) {
        if (this.threadLocalIsSet) {
            Pair<CoroutineContext, Object> pair = this.ColorUtilsCompanion.get();
            if (pair != null) {
                ThreadContextKt.IsEnabledMessageCompanion(pair.component1(), pair.component2());
            }
            this.ColorUtilsCompanion.remove();
        }
        Object objIsEnabledMessage = CompletionStateKt.IsEnabledMessage(p0, this.FlutterError);
        Continuation<T> continuation = this.FlutterError;
        CoroutineContext colorUtilsCompanion = continuation.getColorUtilsCompanion();
        Object objColorUtilsCompanion = ThreadContextKt.ColorUtilsCompanion(colorUtilsCompanion, null);
        UndispatchedCoroutine<?> undispatchedCoroutineIsEnabledMessage = objColorUtilsCompanion != ThreadContextKt.FlutterError ? CoroutineContextKt.IsEnabledMessage(continuation, colorUtilsCompanion, objColorUtilsCompanion) : null;
        try {
            this.FlutterError.resumeWith(objIsEnabledMessage);
            Unit unit = Unit.INSTANCE;
        } finally {
            if (undispatchedCoroutineIsEnabledMessage == null || undispatchedCoroutineIsEnabledMessage.ArtificialStackFrames()) {
                ThreadContextKt.IsEnabledMessageCompanion(colorUtilsCompanion, objColorUtilsCompanion);
            }
        }
    }
}
