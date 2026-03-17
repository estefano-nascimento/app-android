package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.Unit;
import kotlinx.coroutines.EventLoopImplBase;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0004¢\u0006\u0004\b\u000b\u0010\u0003R\u0014\u0010\t\u001a\u00020\f8%X¤\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e"}, d2 = {"Lkotlinx/coroutines/EventLoopImplPlatform;", "Lkotlinx/coroutines/EventLoop;", "<init>", "()V", "", "p0", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "p1", "", "IsEnabledMessageCompanion", "(JLkotlinx/coroutines/EventLoopImplBase$DelayedTask;)V", "Messages_gKt", "Ljava/lang/Thread;", "ColorUtilsCompanion", "()Ljava/lang/Thread;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class EventLoopImplPlatform extends EventLoop {
    /* JADX INFO: renamed from: ColorUtilsCompanion */
    protected abstract Thread getColorUtils();

    protected final void Messages_gKt() {
        Thread colorUtils = getColorUtils();
        if (Thread.currentThread() != colorUtils) {
            if ((AbstractTimeSourceKt.ColorUtils() != null ? Unit.INSTANCE : null) == null) {
                LockSupport.unpark(colorUtils);
            }
        }
    }

    protected void IsEnabledMessageCompanion(long p0, EventLoopImplBase.DelayedTask p1) {
        DefaultExecutor.INSTANCE.IsEnabledMessage(p0, p1);
    }
}
