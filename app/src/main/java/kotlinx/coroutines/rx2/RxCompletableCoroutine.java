package kotlinx.coroutines.rx2;

import io.reactivex.CompletableEmitter;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.AbstractCoroutine;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lkotlinx/coroutines/rx2/RxCompletableCoroutine;", "Lkotlinx/coroutines/AbstractCoroutine;", "", "Lkotlin/coroutines/CoroutineContext;", "p0", "Lio/reactivex/CompletableEmitter;", "p1", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lio/reactivex/CompletableEmitter;)V", "", "", "FlutterError", "(Ljava/lang/Throwable;Z)V", "IsEnabledMessage", "Lio/reactivex/CompletableEmitter;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class RxCompletableCoroutine extends AbstractCoroutine<Unit> {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CompletableEmitter IsEnabledMessageCompanion;

    @Override // kotlinx.coroutines.AbstractCoroutine
    public final /* synthetic */ void a_(Unit unit) {
        try {
            this.IsEnabledMessageCompanion.onComplete();
        } catch (Throwable th) {
            RxCancellableKt.ColorUtils(th, getColorUtilsCompanion());
        }
    }

    public RxCompletableCoroutine(CoroutineContext coroutineContext, CompletableEmitter completableEmitter) {
        super(coroutineContext, false, true);
        this.IsEnabledMessageCompanion = completableEmitter;
    }

    @Override // kotlinx.coroutines.AbstractCoroutine
    public final void FlutterError(Throwable p0, boolean p1) {
        try {
            if (this.IsEnabledMessageCompanion.tryOnError(p0)) {
                return;
            }
        } catch (Throwable th) {
            ExceptionsKt.addSuppressed(p0, th);
        }
        RxCancellableKt.ColorUtils(p0, getColorUtilsCompanion());
    }
}
