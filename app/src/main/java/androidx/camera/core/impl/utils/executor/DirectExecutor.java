package androidx.camera.core.impl.utils.executor;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class DirectExecutor implements Executor {
    private static volatile DirectExecutor ColorUtilsCompanion;

    DirectExecutor() {
    }

    static Executor ColorUtils() {
        if (ColorUtilsCompanion != null) {
            return ColorUtilsCompanion;
        }
        synchronized (DirectExecutor.class) {
            if (ColorUtilsCompanion == null) {
                ColorUtilsCompanion = new DirectExecutor();
            }
        }
        return ColorUtilsCompanion;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
