package com.adobe.marketing.mobile.util;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.SerialWorkDispatcher.WorkProcessor;
import com.samsung.android.sdk.samsungpay.v2.card.Card;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 >*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0004>?@AB\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u000bJ\u0015\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00028\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u000bJ\u0011\u0010\u0019\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u000eJ\u0011\u0010\u001c\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\r\u0010\u001d\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u000bJ\u0015\u0010 \u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020\f2\u0006\u0010&\u001a\u00020\"¢\u0006\u0004\b'\u0010%J\r\u0010(\u001a\u00020\f¢\u0006\u0004\b(\u0010\u000eJ\r\u0010)\u001a\u00020\t¢\u0006\u0004\b)\u0010\u000bR\u0014\u0010*\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010,R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b#\u0010-R\u0018\u0010&\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b&\u0010-R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010.R\u0016\u0010/\u001a\u00020\u000f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0006\u00101R%\u00107\u001a\f02R\b\u0012\u0004\u0012\u00028\u00000\u00008CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001c\u00109\u001a\b\u0012\u0002\b\u0003\u0018\u0001088\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00028\u00000;8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b<\u0010="}, d2 = {"Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher;", "T", "", "", "name", "Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher$WorkHandler;", "workHandler", "<init>", "(Ljava/lang/String;Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher$WorkHandler;)V", "", "canWork", "()Z", "", "cleanup", "()V", "Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher$State;", "getState", "()Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher$State;", "getTag", "()Ljava/lang/String;", "hasWork", "item", "offer", "(Ljava/lang/Object;)Z", CoreConstants.EventDataKeys.Lifecycle.LIFECYCLE_PAUSE, "peekWorkItem", "()Ljava/lang/Object;", "prepare", "removeWorkItem", "resume", "Ljava/util/concurrent/ExecutorService;", "executorService", "setExecutorService", "(Ljava/util/concurrent/ExecutorService;)V", "Ljava/lang/Runnable;", "finalJob", "setFinalJob", "(Ljava/lang/Runnable;)V", "initialJob", "setInitialJob", "shutdown", "start", "activenessMutex", "Ljava/lang/Object;", "Ljava/util/concurrent/ExecutorService;", "Ljava/lang/Runnable;", "Ljava/lang/String;", "state", "Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher$State;", "Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher$WorkHandler;", "Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher$WorkProcessor;", "workProcessor$delegate", "Lkotlin/Lazy;", "getWorkProcessor", "()Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher$WorkProcessor;", "workProcessor", "Ljava/util/concurrent/Future;", "workProcessorFuture", "Ljava/util/concurrent/Future;", "Ljava/util/Queue;", "workQueue", "Ljava/util/Queue;", "Companion", "State", "WorkHandler", "WorkProcessor"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class SerialWorkDispatcher<T> {
    private static final String LOG_TAG = "SerialWorkDispatcher";
    private final Object activenessMutex;
    private ExecutorService executorService;
    private volatile Runnable finalJob;
    private volatile Runnable initialJob;
    private final String name;
    private volatile State state;
    private final WorkHandler<T> workHandler;

    /* JADX INFO: renamed from: workProcessor$delegate, reason: from kotlin metadata */
    private final Lazy workProcessor;
    private Future<?> workProcessorFuture;
    private final Queue<T> workQueue;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007"}, d2 = {"Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher$State;", "", "<init>", "(Ljava/lang/String;I)V", "NOT_STARTED", Card.ACTIVE, "PAUSED", "SHUTDOWN"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public enum State {
        NOT_STARTED,
        ACTIVE,
        PAUSED,
        SHUTDOWN
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0001H&¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher$WorkHandler;", "W", "", "item", "", "doWork", "(Ljava/lang/Object;)Z"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public interface WorkHandler<W> {
        boolean doWork(W item);
    }

    protected boolean canWork() {
        return true;
    }

    public SerialWorkDispatcher(String str, WorkHandler<T> workHandler) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(workHandler, "");
        this.name = str;
        this.workHandler = workHandler;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "");
        this.executorService = executorServiceNewSingleThreadExecutor;
        this.workQueue = new ConcurrentLinkedQueue();
        this.workProcessor = LazyKt.lazy(new Function0<SerialWorkDispatcher<T>.WorkProcessor>(this) { // from class: com.adobe.marketing.mobile.util.SerialWorkDispatcher$workProcessor$2
            final /* synthetic */ SerialWorkDispatcher<T> this$0;

            @Override // kotlin.jvm.functions.Function0
            public final SerialWorkDispatcher<T>.WorkProcessor invoke() {
                return this.this$0.new WorkProcessor();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }
        });
        this.state = State.NOT_STARTED;
        this.activenessMutex = new Object();
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher$Companion;", "", "<init>", "()V", "", "LOG_TAG", "Ljava/lang/String;"}, k = 1, mv = {1, 5, 1}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final SerialWorkDispatcher<T>.WorkProcessor getWorkProcessor() {
        return (WorkProcessor) this.workProcessor.getValue();
    }

    public final boolean offer(T item) {
        synchronized (this.activenessMutex) {
            if (this.state == State.SHUTDOWN) {
                return false;
            }
            this.workQueue.offer(item);
            if (this.state == State.ACTIVE) {
                resume();
            }
            return true;
        }
    }

    private final void prepare() {
        Runnable runnable = this.initialJob;
        if (runnable == null) {
            return;
        }
        this.executorService.submit(runnable);
    }

    public final boolean start() {
        synchronized (this.activenessMutex) {
            if (this.state == State.SHUTDOWN) {
                StringBuilder sb = new StringBuilder("Cannot start SerialWorkDispatcher (");
                sb.append(this.name);
                sb.append("). Already shutdown.");
                throw new IllegalStateException(sb.toString());
            }
            if (this.state != State.NOT_STARTED) {
                String tag = getTag();
                StringBuilder sb2 = new StringBuilder("SerialWorkDispatcher (");
                sb2.append(this.name);
                sb2.append(") has already started.");
                Log.debug(CoreConstants.LOG_TAG, tag, sb2.toString(), new Object[0]);
                return false;
            }
            this.state = State.ACTIVE;
            prepare();
            resume();
            return true;
        }
    }

    public final boolean pause() {
        synchronized (this.activenessMutex) {
            if (this.state == State.SHUTDOWN) {
                StringBuilder sb = new StringBuilder("Cannot pause SerialWorkDispatcher (");
                sb.append(this.name);
                sb.append("). Already shutdown.");
                throw new IllegalStateException(sb.toString());
            }
            if (this.state != State.ACTIVE) {
                String tag = getTag();
                StringBuilder sb2 = new StringBuilder("SerialWorkDispatcher (");
                sb2.append(this.name);
                sb2.append(") is not active.");
                Log.debug(CoreConstants.LOG_TAG, tag, sb2.toString(), new Object[0]);
                return false;
            }
            this.state = State.PAUSED;
            return true;
        }
    }

    public final boolean resume() {
        synchronized (this.activenessMutex) {
            if (this.state == State.SHUTDOWN) {
                StringBuilder sb = new StringBuilder("Cannot resume SerialWorkDispatcher (");
                sb.append(this.name);
                sb.append("). Already shutdown.");
                throw new IllegalStateException(sb.toString());
            }
            if (this.state == State.NOT_STARTED) {
                String tag = getTag();
                StringBuilder sb2 = new StringBuilder("SerialWorkDispatcher (");
                sb2.append(this.name);
                sb2.append(") has not started.");
                Log.debug(CoreConstants.LOG_TAG, tag, sb2.toString(), new Object[0]);
                return false;
            }
            this.state = State.ACTIVE;
            Future<?> future = this.workProcessorFuture;
            if ((future != null && !future.isDone()) || !canWork()) {
                return true;
            }
            this.workProcessorFuture = this.executorService.submit(getWorkProcessor());
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean hasWork() {
        return this.workQueue.peek() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final T removeWorkItem() {
        return this.workQueue.poll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final T peekWorkItem() {
        return this.workQueue.peek();
    }

    private final void cleanup() {
        Runnable runnable = this.finalJob;
        if (runnable == null) {
            return;
        }
        this.executorService.submit(runnable);
    }

    public final void shutdown() {
        synchronized (this.activenessMutex) {
            if (this.state == State.SHUTDOWN) {
                return;
            }
            this.state = State.SHUTDOWN;
            Future<?> future = this.workProcessorFuture;
            if (future != null) {
                future.cancel(true);
            }
            this.workProcessorFuture = null;
            this.workQueue.clear();
            Unit unit = Unit.INSTANCE;
            cleanup();
            this.executorService.shutdown();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getTag() {
        StringBuilder sb = new StringBuilder("SerialWorkDispatcher-");
        sb.append(this.name);
        return sb.toString();
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher$WorkProcessor;", "Ljava/lang/Runnable;", "<init>", "(Lcom/adobe/marketing/mobile/util/SerialWorkDispatcher;)V", "", "run", "()V"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public final class WorkProcessor implements Runnable {
        public WorkProcessor() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z;
            Object objPeekWorkItem;
            while (!Thread.interrupted() && ((SerialWorkDispatcher) SerialWorkDispatcher.this).state == State.ACTIVE && SerialWorkDispatcher.this.canWork() && SerialWorkDispatcher.this.hasWork()) {
                try {
                    objPeekWorkItem = SerialWorkDispatcher.this.peekWorkItem();
                } catch (Exception e) {
                    Thread.currentThread().interrupt();
                    String tag = SerialWorkDispatcher.this.getTag();
                    StringBuilder sb = new StringBuilder("Exception encountered while processing item. ");
                    sb.append(e);
                    Log.warning(CoreConstants.LOG_TAG, tag, sb.toString(), new Object[0]);
                }
                if (objPeekWorkItem != null) {
                    if (!((SerialWorkDispatcher) SerialWorkDispatcher.this).workHandler.doWork(objPeekWorkItem)) {
                        z = false;
                        break;
                    }
                    SerialWorkDispatcher.this.removeWorkItem();
                } else {
                    return;
                }
            }
            z = true;
            Object obj = ((SerialWorkDispatcher) SerialWorkDispatcher.this).activenessMutex;
            SerialWorkDispatcher<T> serialWorkDispatcher = SerialWorkDispatcher.this;
            synchronized (obj) {
                ((SerialWorkDispatcher) serialWorkDispatcher).workProcessorFuture = null;
                if (z && ((SerialWorkDispatcher) serialWorkDispatcher).state == State.ACTIVE && serialWorkDispatcher.hasWork()) {
                    Log.trace(CoreConstants.LOG_TAG, serialWorkDispatcher.getTag(), "Auto resuming work processor.", new Object[0]);
                    serialWorkDispatcher.resume();
                }
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void setInitialJob(Runnable initialJob) {
        Intrinsics.checkNotNullParameter(initialJob, "");
        this.initialJob = initialJob;
    }

    public final void setFinalJob(Runnable finalJob) {
        Intrinsics.checkNotNullParameter(finalJob, "");
        this.finalJob = finalJob;
    }

    public final void setExecutorService(ExecutorService executorService) {
        Intrinsics.checkNotNullParameter(executorService, "");
        this.executorService = executorService;
    }

    public final State getState() {
        return this.state;
    }
}
