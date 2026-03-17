package kotlinx.coroutines;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0006\u001a\u00020\u00028\u0015X\u0094\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lkotlinx/coroutines/BlockingEventLoop;", "Lkotlinx/coroutines/EventLoopImplBase;", "Ljava/lang/Thread;", "p0", "<init>", "(Ljava/lang/Thread;)V", "ColorUtils", "Ljava/lang/Thread;", "ColorUtilsCompanion", "()Ljava/lang/Thread;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BlockingEventLoop extends EventLoopImplBase {
    private final Thread ColorUtils;

    public BlockingEventLoop(Thread thread) {
        this.ColorUtils = thread;
    }

    @Override // kotlinx.coroutines.EventLoopImplPlatform
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    protected final Thread getColorUtils() {
        return this.ColorUtils;
    }
}
