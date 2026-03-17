package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.OpDescriptor;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00028\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0016\u0010\r\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158UX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017"}, d2 = {"Lkotlinx/coroutines/BlockingCoroutine;", "T", "Lkotlinx/coroutines/AbstractCoroutine;", "Lkotlin/coroutines/CoroutineContext;", "p0", "Ljava/lang/Thread;", "p1", "Lkotlinx/coroutines/EventLoop;", "p2", "<init>", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Thread;Lkotlinx/coroutines/EventLoop;)V", "", "", "ColorUtils", "(Ljava/lang/Object;)V", "IsEnabledMessageCompanion", "()Ljava/lang/Object;", "Ljava/lang/Thread;", "FlutterError", "ColorUtilsCompanion", "Lkotlinx/coroutines/EventLoop;", "", "V_", "()Z", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class BlockingCoroutine<T> extends AbstractCoroutine<T> {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final EventLoop ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Thread FlutterError;

    @Override // kotlinx.coroutines.JobSupport
    protected final boolean V_() {
        return true;
    }

    public BlockingCoroutine(CoroutineContext coroutineContext, Thread thread, EventLoop eventLoop) {
        super(coroutineContext, true, true);
        this.FlutterError = thread;
        this.ColorUtils = eventLoop;
    }

    @Override // kotlinx.coroutines.JobSupport
    protected final void ColorUtils(Object p0) {
        if (Intrinsics.areEqual(Thread.currentThread(), this.FlutterError)) {
            return;
        }
        Thread thread = this.FlutterError;
        if ((AbstractTimeSourceKt.ColorUtils() != null ? Unit.INSTANCE : null) == null) {
            LockSupport.unpark(thread);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final T IsEnabledMessageCompanion() throws Throwable {
        Object obj;
        AbstractTimeSourceKt.ColorUtils();
        try {
            EventLoop eventLoop = this.ColorUtils;
            if (eventLoop != null) {
                EventLoop.FlutterError(eventLoop);
            }
            while (!Thread.interrupted()) {
                try {
                    EventLoop eventLoop2 = this.ColorUtils;
                    long jIsEnabledMessageCompanion = eventLoop2 != null ? eventLoop2.IsEnabledMessageCompanion() : Long.MAX_VALUE;
                    if (!isCompleted()) {
                        if ((AbstractTimeSourceKt.ColorUtils() != null ? Unit.INSTANCE : null) == null) {
                            LockSupport.parkNanos(this, jIsEnabledMessageCompanion);
                        }
                    } else {
                        AbstractTimeSourceKt.ColorUtils();
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = JobSupport.ColorUtils;
                        while (true) {
                            obj = atomicReferenceFieldUpdater.get(this);
                            if (!(obj instanceof OpDescriptor)) {
                                break;
                            }
                            ((OpDescriptor) obj).IsEnabledMessageCompanion(this);
                        }
                        T t = (T) JobSupportKt.ColorUtilsCompanion(obj);
                        CompletedExceptionally completedExceptionally = t instanceof CompletedExceptionally ? (CompletedExceptionally) t : null;
                        if (completedExceptionally == null) {
                            return t;
                        }
                        throw completedExceptionally.FlutterError;
                    }
                } finally {
                    EventLoop eventLoop3 = this.ColorUtils;
                    if (eventLoop3 != null) {
                        eventLoop3.FlutterError(false);
                    }
                }
            }
            InterruptedException interruptedException = new InterruptedException();
            IsEnabledMessage((Throwable) interruptedException);
            throw interruptedException;
        } catch (Throwable th) {
            AbstractTimeSourceKt.ColorUtils();
            throw th;
        }
    }
}
