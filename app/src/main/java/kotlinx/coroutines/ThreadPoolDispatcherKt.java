package kotlinx.coroutines;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "p0", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lkotlinx/coroutines/ExecutorCoroutineDispatcher;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ThreadPoolDispatcherKt {
    public static /* synthetic */ Thread IsEnabledMessage(int i, String str, AtomicInteger atomicInteger, Runnable runnable) {
        if (i != 1) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append('-');
            sb.append(atomicInteger.incrementAndGet());
            str = sb.toString();
        }
        Thread thread = new Thread(runnable, str);
        thread.setDaemon(true);
        return thread;
    }

    public static final ExecutorCoroutineDispatcher IsEnabledMessageCompanion(final String str) {
        final AtomicInteger atomicInteger = new AtomicInteger();
        final int i = 1;
        return ExecutorsKt.FlutterError(Executors.newScheduledThreadPool(1, new ThreadFactory(i, str, atomicInteger) { // from class: kotlinx.coroutines.ThreadPoolDispatcherKt$$ExternalSyntheticLambda0
            public final /* synthetic */ int ColorUtilsCompanion = 1;
            public final /* synthetic */ AtomicInteger FlutterError;
            public final /* synthetic */ String IsEnabledMessage;

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return ThreadPoolDispatcherKt.IsEnabledMessage(this.ColorUtilsCompanion, this.IsEnabledMessage, this.FlutterError, runnable);
            }

            {
                this.IsEnabledMessage = str;
                this.FlutterError = atomicInteger;
            }
        }));
    }
}
