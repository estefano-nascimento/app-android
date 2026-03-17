package kotlinx.coroutines;

import kotlin.Metadata;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.internal.ThreadLocalKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\u0003J\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\b\u001a\u00020\u00048AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006R(\u0010\u000f\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00040\fj\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\r8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e"}, d2 = {"Lkotlinx/coroutines/ThreadLocalEventLoop;", "", "<init>", "()V", "Lkotlinx/coroutines/EventLoop;", "ColorUtilsCompanion", "()Lkotlinx/coroutines/EventLoop;", "", "IsEnabledMessageCompanion", "p0", "IsEnabledMessage", "(Lkotlinx/coroutines/EventLoop;)V", "Ljava/lang/ThreadLocal;", "Lkotlinx/coroutines/internal/IsEnabledMessage;", "Ljava/lang/ThreadLocal;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ThreadLocalEventLoop {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private static final ThreadLocal<EventLoop> ColorUtils;
    public static final ThreadLocalEventLoop INSTANCE = new ThreadLocalEventLoop();

    private ThreadLocalEventLoop() {
    }

    static {
        new Symbol("ThreadLocalEventLoop");
        ColorUtils = ThreadLocalKt.IsEnabledMessageCompanion();
    }

    public static EventLoop IsEnabledMessage() {
        ThreadLocal<EventLoop> threadLocal = ColorUtils;
        EventLoop eventLoop = threadLocal.get();
        if (eventLoop != null) {
            return eventLoop;
        }
        EventLoop eventLoopIsEnabledMessageCompanion = EventLoopKt.IsEnabledMessageCompanion();
        threadLocal.set(eventLoopIsEnabledMessageCompanion);
        return eventLoopIsEnabledMessageCompanion;
    }

    public static EventLoop ColorUtilsCompanion() {
        return ColorUtils.get();
    }

    public static void IsEnabledMessageCompanion() {
        ColorUtils.set(null);
    }

    public static void IsEnabledMessage(EventLoop p0) {
        ColorUtils.set(p0);
    }
}
