package androidx.room;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
class TransactionExecutor implements Executor {
    private Runnable ColorUtils;
    private final ArrayDeque<Runnable> ColorUtilsCompanion = new ArrayDeque<>();
    private final Executor IsEnabledMessage;

    TransactionExecutor(Executor executor) {
        this.IsEnabledMessage = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(final Runnable runnable) {
        synchronized (this) {
            this.ColorUtilsCompanion.offer(new Runnable() { // from class: androidx.room.TransactionExecutor.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        runnable.run();
                    } finally {
                        TransactionExecutor.this.ColorUtils();
                    }
                }
            });
            if (this.ColorUtils == null) {
                ColorUtils();
            }
        }
    }

    final void ColorUtils() {
        synchronized (this) {
            Runnable runnablePoll = this.ColorUtilsCompanion.poll();
            this.ColorUtils = runnablePoll;
            if (runnablePoll != null) {
                this.IsEnabledMessage.execute(runnablePoll);
            }
        }
    }
}
