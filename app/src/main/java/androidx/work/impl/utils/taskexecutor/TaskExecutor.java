package androidx.work.impl.utils.taskexecutor;

import androidx.work.impl.utils.SerialExecutor;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public interface TaskExecutor {
    SerialExecutor ColorUtilsCompanion();

    Executor IsEnabledMessageCompanion();

    void IsEnabledMessageCompanion(Runnable runnable);
}
