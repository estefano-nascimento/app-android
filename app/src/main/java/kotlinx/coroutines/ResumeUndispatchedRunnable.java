package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lkotlinx/coroutines/ResumeUndispatchedRunnable;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/ColorUtils;", "Lkotlinx/coroutines/CoroutineDispatcher;", "p0", "Lkotlinx/coroutines/CancellableContinuation;", "", "p1", "<init>", "(Lkotlinx/coroutines/CoroutineDispatcher;Lkotlinx/coroutines/CancellableContinuation;)V", "run", "()V", "ColorUtils", "Lkotlinx/coroutines/CancellableContinuation;", "ColorUtilsCompanion", "Lkotlinx/coroutines/CoroutineDispatcher;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ResumeUndispatchedRunnable implements Runnable {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final CancellableContinuation<Unit> ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final CoroutineDispatcher IsEnabledMessage;

    /* JADX WARN: Multi-variable type inference failed */
    public ResumeUndispatchedRunnable(CoroutineDispatcher coroutineDispatcher, CancellableContinuation<? super Unit> cancellableContinuation) {
        this.IsEnabledMessage = coroutineDispatcher;
        this.ColorUtilsCompanion = cancellableContinuation;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.ColorUtilsCompanion.IsEnabledMessage(this.IsEnabledMessage, Unit.INSTANCE);
    }
}
