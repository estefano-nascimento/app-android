package androidx.paging;

import io.reactivex.Scheduler;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Landroidx/paging/ScheduledExecutor;", "Lio/reactivex/Scheduler;", "Ljava/util/concurrent/Executor;", "Lio/reactivex/Scheduler$Worker;", "createWorker", "()Lio/reactivex/Scheduler$Worker;", "Ljava/lang/Runnable;", "p0", "", "execute", "(Ljava/lang/Runnable;)V", "IsEnabledMessageCompanion", "Ljava/util/concurrent/Executor;", "ColorUtilsCompanion", "FlutterError", "Lio/reactivex/Scheduler;"}, k = 1, mv = {1, 4, 2})
public final class ScheduledExecutor extends Scheduler implements Executor {
    private final Scheduler FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Executor ColorUtilsCompanion;

    /* JADX INFO: renamed from: androidx.paging.ScheduledExecutor$1, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\n\u0010\u0001\u001a\u0006*\u00020\u00000\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ljava/lang/Runnable;", "p0", "", "execute", "(Ljava/lang/Runnable;)V"}, k = 3, mv = {1, 4, 2})
    static final class AnonymousClass1 implements Executor {
        final /* synthetic */ Scheduler.Worker $IsEnabledMessage;

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.$IsEnabledMessage.schedule(runnable);
        }
    }

    @Override // io.reactivex.Scheduler
    public final Scheduler.Worker createWorker() {
        Scheduler.Worker workerCreateWorker = this.FlutterError.createWorker();
        Intrinsics.checkNotNullExpressionValue(workerCreateWorker, "");
        return workerCreateWorker;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion.execute(p0);
    }
}
