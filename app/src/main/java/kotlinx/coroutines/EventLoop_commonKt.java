package kotlinx.coroutines;

import kotlin.Metadata;
import kotlinx.coroutines.internal.Symbol;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001a\u0017\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\"\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007\"\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007*\u001e\b\u0002\u0010\u000b\u001a\u0004\b\u0000\u0010\t\"\b\u0012\u0004\u0012\u00028\u00000\n2\b\u0012\u0004\u0012\u00028\u00000\n"}, d2 = {"", "p0", "IsEnabledMessage", "(J)J", "FlutterError", "Lkotlinx/coroutines/internal/Symbol;", "ColorUtilsCompanion", "Lkotlinx/coroutines/internal/Symbol;", "IsEnabledMessageCompanion", "T", "Lkotlinx/coroutines/internal/LockFreeTaskQueueCore;", "Queue"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class EventLoop_commonKt {
    private static final Symbol IsEnabledMessageCompanion = new Symbol("REMOVED_TASK");
    private static final Symbol ColorUtilsCompanion = new Symbol("CLOSED_EMPTY");

    public static final long FlutterError(long j) {
        if (j <= 0) {
            return 0L;
        }
        if (j >= 9223372036854L) {
            return Long.MAX_VALUE;
        }
        return 1000000 * j;
    }

    public static final long IsEnabledMessage(long j) {
        return j / 1000000;
    }
}
