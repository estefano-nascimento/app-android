package kotlinx.coroutines.scheduling;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b \u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0003\u0010\tR\u0016\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lkotlinx/coroutines/scheduling/Task;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/ColorUtils;", "<init>", "()V", "", "p0", "Lkotlinx/coroutines/scheduling/TaskContext;", "p1", "(JLkotlinx/coroutines/scheduling/TaskContext;)V", "Messages_gKt", "J", "ColorUtils", "WakelockPlusApiCompanion", "Lkotlinx/coroutines/scheduling/TaskContext;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class Task implements Runnable {

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    public long ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    public TaskContext IsEnabledMessage;

    public Task(long j, TaskContext taskContext) {
        this.ColorUtils = j;
        this.IsEnabledMessage = taskContext;
    }

    public Task() {
        this(0L, TasksKt.Messages_gKt);
    }
}
