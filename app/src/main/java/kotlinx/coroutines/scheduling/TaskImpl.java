package kotlinx.coroutines.scheduling;

import kotlin.Metadata;
import kotlinx.coroutines.DebugStringsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B#\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0013\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lkotlinx/coroutines/scheduling/TaskImpl;", "Lkotlinx/coroutines/scheduling/Task;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/ColorUtils;", "p0", "", "p1", "Lkotlinx/coroutines/scheduling/TaskContext;", "p2", "<init>", "(Ljava/lang/Runnable;JLkotlinx/coroutines/scheduling/TaskContext;)V", "", "run", "()V", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/Runnable;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TaskImpl extends Task {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final Runnable IsEnabledMessageCompanion;

    public TaskImpl(Runnable runnable, long j, TaskContext taskContext) {
        super(j, taskContext);
        this.IsEnabledMessageCompanion = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.IsEnabledMessageCompanion.run();
        } finally {
            this.IsEnabledMessage.IsEnabledMessage();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        sb.append(DebugStringsKt.FlutterError(this.IsEnabledMessageCompanion));
        sb.append('@');
        sb.append(DebugStringsKt.IsEnabledMessage(this.IsEnabledMessageCompanion));
        sb.append(", ");
        sb.append(this.ColorUtils);
        sb.append(", ");
        sb.append(this.IsEnabledMessage);
        sb.append(']');
        return sb.toString();
    }
}
