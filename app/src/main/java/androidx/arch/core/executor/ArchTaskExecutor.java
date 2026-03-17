package androidx.arch.core.executor;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class ArchTaskExecutor extends TaskExecutor {
    private static volatile ArchTaskExecutor FlutterError;
    private final TaskExecutor ColorUtils;
    public TaskExecutor IsEnabledMessage;
    private static final Executor ColorUtilsCompanion = new Executor() { // from class: androidx.arch.core.executor.ArchTaskExecutor$$ExternalSyntheticLambda0
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            ArchTaskExecutor.FlutterError().IsEnabledMessage.ColorUtilsCompanion(runnable);
        }
    };
    private static final Executor IsEnabledMessageCompanion = new Executor() { // from class: androidx.arch.core.executor.ArchTaskExecutor$$ExternalSyntheticLambda1
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            ArchTaskExecutor.FlutterError().IsEnabledMessage.IsEnabledMessageCompanion(runnable);
        }
    };

    private ArchTaskExecutor() {
        DefaultTaskExecutor defaultTaskExecutor = new DefaultTaskExecutor();
        this.ColorUtils = defaultTaskExecutor;
        this.IsEnabledMessage = defaultTaskExecutor;
    }

    public static ArchTaskExecutor FlutterError() {
        if (FlutterError != null) {
            return FlutterError;
        }
        synchronized (ArchTaskExecutor.class) {
            if (FlutterError == null) {
                FlutterError = new ArchTaskExecutor();
            }
        }
        return FlutterError;
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    public final void IsEnabledMessageCompanion(Runnable runnable) {
        this.IsEnabledMessage.IsEnabledMessageCompanion(runnable);
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    public final void ColorUtilsCompanion(Runnable runnable) {
        this.IsEnabledMessage.ColorUtilsCompanion(runnable);
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    public final boolean IsEnabledMessage() {
        return this.IsEnabledMessage.IsEnabledMessage();
    }

    public static Executor ColorUtilsCompanion() {
        return IsEnabledMessageCompanion;
    }
}
