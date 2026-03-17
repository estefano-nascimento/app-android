package androidx.core.provider;

import android.os.Handler;
import android.os.Process;
import androidx.core.util.Consumer;
import androidx.core.util.Preconditions;
import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import com.google.android.recaptcha.RecaptchaDefinitions;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
class RequestExecutor {
    private RequestExecutor() {
    }

    static <T> void IsEnabledMessageCompanion(Executor executor, Callable<T> callable, Consumer<T> consumer) {
        executor.execute(new ReplyRunnable(CalleeHandler.ColorUtils(), callable, consumer));
    }

    static <T> T ColorUtilsCompanion(ExecutorService executorService, Callable<T> callable, int i) throws InterruptedException {
        try {
            return executorService.submit(callable).get(i, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            throw e;
        } catch (ExecutionException e2) {
            throw new RuntimeException(e2);
        } catch (TimeoutException unused) {
            throw new InterruptedException(SignalConstants.EventDataKeys.RuleEngine.TIMEOUT);
        }
    }

    static ThreadPoolExecutor ColorUtilsCompanion(String str) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, RecaptchaDefinitions.DEFAULT_TIMEOUT_INIT, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new DefaultThreadFactory(str, 10));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class HandlerExecutor implements Executor {
        private final Handler ColorUtilsCompanion;

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.ColorUtilsCompanion.post((Runnable) Preconditions.IsEnabledMessage(runnable))) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(this.ColorUtilsCompanion);
            sb.append(" is shutting down");
            throw new RejectedExecutionException(sb.toString());
        }
    }

    static class ReplyRunnable<T> implements Runnable {
        private Callable<T> FlutterError;
        private Consumer<T> IsEnabledMessage;
        private Handler IsEnabledMessageCompanion;

        ReplyRunnable(Handler handler, Callable<T> callable, Consumer<T> consumer) {
            this.FlutterError = callable;
            this.IsEnabledMessage = consumer;
            this.IsEnabledMessageCompanion = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            final T tCall;
            try {
                tCall = this.FlutterError.call();
            } catch (Exception unused) {
                tCall = null;
            }
            final Consumer<T> consumer = this.IsEnabledMessage;
            this.IsEnabledMessageCompanion.post(new Runnable() { // from class: androidx.core.provider.RequestExecutor.ReplyRunnable.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public void run() {
                    consumer.accept(tCall);
                }
            });
        }
    }

    static class DefaultThreadFactory implements ThreadFactory {
        private int ColorUtilsCompanion = 10;
        private String FlutterError;

        DefaultThreadFactory(String str, int i) {
            this.FlutterError = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new ProcessPriorityThread(runnable, this.FlutterError, this.ColorUtilsCompanion);
        }

        static class ProcessPriorityThread extends Thread {
            private final int IsEnabledMessage;

            ProcessPriorityThread(Runnable runnable, String str, int i) {
                super(runnable, str);
                this.IsEnabledMessage = i;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.IsEnabledMessage);
                super.run();
            }
        }
    }
}
