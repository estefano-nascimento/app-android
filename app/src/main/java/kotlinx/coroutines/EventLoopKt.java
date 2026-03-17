package kotlinx.coroutines;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\r\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/EventLoop;", "IsEnabledMessageCompanion", "()Lkotlinx/coroutines/EventLoop;", "", "IsEnabledMessage", "()J"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class EventLoopKt {
    public static final EventLoop IsEnabledMessageCompanion() {
        return new BlockingEventLoop(Thread.currentThread());
    }

    public static final long IsEnabledMessage() {
        ThreadLocalEventLoop threadLocalEventLoop = ThreadLocalEventLoop.INSTANCE;
        EventLoop eventLoopColorUtilsCompanion = ThreadLocalEventLoop.ColorUtilsCompanion();
        if (eventLoopColorUtilsCompanion != null) {
            return eventLoopColorUtilsCompanion.IsEnabledMessageCompanion();
        }
        return Long.MAX_VALUE;
    }
}
