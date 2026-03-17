package androidx.work.impl.utils.taskexecutor;

import android.os.Handler;
import android.os.Looper;
import androidx.work.impl.utils.SerialExecutor;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class WorkManagerTaskExecutor implements TaskExecutor {
    private final SerialExecutor ColorUtils;
    final Handler ColorUtilsCompanion = new Handler(Looper.getMainLooper());
    private final Executor IsEnabledMessageCompanion = new Executor() { // from class: androidx.work.impl.utils.taskexecutor.WorkManagerTaskExecutor.1
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            WorkManagerTaskExecutor.this.ColorUtilsCompanion.post(runnable);
        }
    };

    public WorkManagerTaskExecutor(Executor executor) {
        this.ColorUtils = new SerialExecutor(executor);
    }

    @Override // androidx.work.impl.utils.taskexecutor.TaskExecutor
    public final void IsEnabledMessageCompanion(Runnable runnable) {
        this.ColorUtils.execute(runnable);
    }

    @Override // androidx.work.impl.utils.taskexecutor.TaskExecutor
    public final Executor IsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // androidx.work.impl.utils.taskexecutor.TaskExecutor
    public final SerialExecutor ColorUtilsCompanion() {
        return this.ColorUtils;
    }
}
