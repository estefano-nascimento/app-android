package androidx.compose.runtime;

import androidx.compose.runtime.internal.ThreadMap;
import androidx.compose.runtime.internal.ThreadMap_jvmKt;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u000bR$\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\r0\fj\b\u0012\u0004\u0012\u00020\r`\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000b"}, d2 = {"Landroidx/compose/runtime/SnapshotThreadLocal;", "T", "", "<init>", "()V", "FlutterError", "()Ljava/lang/Object;", "p0", "", "IsEnabledMessage", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/runtime/internal/ThreadMap;", "Landroidx/compose/runtime/IsEnabledMessage;", "ColorUtils", "Ljava/util/concurrent/atomic/AtomicReference;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SnapshotThreadLocal<T> {
    private T FlutterError;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final AtomicReference<ThreadMap> IsEnabledMessage = new AtomicReference<>(ThreadMap_jvmKt.IsEnabledMessageCompanion());
    private final Object IsEnabledMessageCompanion = new Object();

    public final T FlutterError() {
        if (Thread.currentThread().getId() == ActualAndroid_androidKt.ColorUtils()) {
            return this.FlutterError;
        }
        ThreadMap threadMap = this.IsEnabledMessage.get();
        int iIsEnabledMessage = threadMap.IsEnabledMessage(Thread.currentThread().getId());
        if (iIsEnabledMessage >= 0) {
            return (T) threadMap.IsEnabledMessage[iIsEnabledMessage];
        }
        return null;
    }

    public final void IsEnabledMessage(T p0) {
        long id = Thread.currentThread().getId();
        if (id == ActualAndroid_androidKt.ColorUtils()) {
            this.FlutterError = p0;
            return;
        }
        synchronized (this.IsEnabledMessageCompanion) {
            ThreadMap threadMap = this.IsEnabledMessage.get();
            int iIsEnabledMessage = threadMap.IsEnabledMessage(id);
            if (iIsEnabledMessage < 0) {
                this.IsEnabledMessage.set(threadMap.FlutterError(id, p0));
                Unit unit = Unit.INSTANCE;
            } else {
                threadMap.IsEnabledMessage[iIsEnabledMessage] = p0;
            }
        }
    }
}
