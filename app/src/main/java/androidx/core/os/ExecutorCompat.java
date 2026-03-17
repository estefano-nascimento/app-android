package androidx.core.os;

import android.os.Handler;
import androidx.core.util.Preconditions;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes2.dex */
public final class ExecutorCompat {
    public static Executor ColorUtils(Handler handler) {
        return new HandlerExecutor(handler);
    }

    private ExecutorCompat() {
    }

    static class HandlerExecutor implements Executor {
        private final Handler FlutterError;

        HandlerExecutor(Handler handler) {
            this.FlutterError = (Handler) Preconditions.IsEnabledMessage(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.FlutterError.post((Runnable) Preconditions.IsEnabledMessage(runnable))) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(this.FlutterError);
            sb.append(" is shutting down");
            throw new RejectedExecutionException(sb.toString());
        }
    }
}
