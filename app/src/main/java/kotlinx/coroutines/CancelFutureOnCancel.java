package kotlinx.coroutines;

import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lkotlinx/coroutines/CancelFutureOnCancel;", "Lkotlinx/coroutines/CancelHandler;", "Ljava/util/concurrent/Future;", "p0", "<init>", "(Ljava/util/concurrent/Future;)V", "", "", "ColorUtilsCompanion", "(Ljava/lang/Throwable;)V", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/util/concurrent/Future;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class CancelFutureOnCancel extends CancelHandler {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Future<?> ColorUtils;

    public CancelFutureOnCancel(Future<?> future) {
        this.ColorUtils = future;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Throwable th) {
        if (th != null) {
            this.ColorUtils.cancel(false);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.CancelHandlerBase
    public final void ColorUtilsCompanion(Throwable p0) {
        if (p0 != null) {
            this.ColorUtils.cancel(false);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CancelFutureOnCancel[");
        sb.append(this.ColorUtils);
        sb.append(']');
        return sb.toString();
    }
}
