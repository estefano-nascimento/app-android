package kotlinx.coroutines.rx2;

import io.reactivex.SingleEmitter;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.AbstractCoroutine;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lkotlinx/coroutines/rx2/RxSingleCoroutine;", "", "T", "Lkotlinx/coroutines/AbstractCoroutine;", "Lkotlin/coroutines/CoroutineContext;", "p0", "Lio/reactivex/SingleEmitter;", "p1", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lio/reactivex/SingleEmitter;)V", "", "", "", "FlutterError", "(Ljava/lang/Throwable;Z)V", "a_", "(Ljava/lang/Object;)V", "ColorUtilsCompanion", "Lio/reactivex/SingleEmitter;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class RxSingleCoroutine<T> extends AbstractCoroutine<T> {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SingleEmitter<T> IsEnabledMessageCompanion;

    public RxSingleCoroutine(CoroutineContext coroutineContext, SingleEmitter<T> singleEmitter) {
        super(coroutineContext, false, true);
        this.IsEnabledMessageCompanion = singleEmitter;
    }

    @Override // kotlinx.coroutines.AbstractCoroutine
    public final void a_(T p0) {
        try {
            this.IsEnabledMessageCompanion.onSuccess(p0);
        } catch (Throwable th) {
            RxCancellableKt.ColorUtils(th, getColorUtilsCompanion());
        }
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
