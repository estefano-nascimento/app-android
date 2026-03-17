package kotlinx.coroutines.rx2;

import io.reactivex.MaybeEmitter;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.AbstractCoroutine;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lkotlinx/coroutines/rx2/RxMaybeCoroutine;", "T", "Lkotlinx/coroutines/AbstractCoroutine;", "Lkotlin/coroutines/CoroutineContext;", "p0", "Lio/reactivex/MaybeEmitter;", "p1", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lio/reactivex/MaybeEmitter;)V", "", "", "", "FlutterError", "(Ljava/lang/Throwable;Z)V", "a_", "(Ljava/lang/Object;)V", "IsEnabledMessageCompanion", "Lio/reactivex/MaybeEmitter;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class RxMaybeCoroutine<T> extends AbstractCoroutine<T> {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MaybeEmitter<T> FlutterError;

    public RxMaybeCoroutine(CoroutineContext coroutineContext, MaybeEmitter<T> maybeEmitter) {
        super(coroutineContext, false, true);
        this.FlutterError = maybeEmitter;
    }

    @Override // kotlinx.coroutines.AbstractCoroutine
    public final void a_(T p0) {
        try {
            if (p0 == null) {
                this.FlutterError.onComplete();
            } else {
                this.FlutterError.onSuccess(p0);
            }
        } catch (Throwable th) {
            RxCancellableKt.ColorUtils(th, getColorUtilsCompanion());
        }
    }

    @Override // kotlinx.coroutines.AbstractCoroutine
    public final void FlutterError(Throwable p0, boolean p1) {
        try {
            if (this.FlutterError.tryOnError(p0)) {
                return;
            }
        } catch (Throwable th) {
            ExceptionsKt.addSuppressed(p0, th);
        }
        RxCancellableKt.ColorUtils(p0, getColorUtilsCompanion());
    }
}
