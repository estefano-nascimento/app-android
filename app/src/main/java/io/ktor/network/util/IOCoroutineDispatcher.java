package io.ktor.network.util;

import androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0;
import io.ktor.network.util.IOCoroutineDispatcher;
import io.ktor.util.internal.LockFreeLinkedListHead;
import io.ktor.util.internal.LockFreeLinkedListNode;
import java.io.Closeable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineName;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(level = DeprecationLevel.HIDDEN, message = "This is going to be deprecated. Use kotlinx.coroutines dispatchers")
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003:\u0003#$%B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\nJ\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u0012\u0004\b\u001a\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\""}, d2 = {"Lio/ktor/network/util/IOCoroutineDispatcher;", "Lkotlinx/coroutines/CoroutineDispatcher;", "Ljava/io/Closeable;", "Lio/ktor/utils/io/core/FlutterError;", "", "nThreads", "<init>", "(I)V", "", "close", "()V", "Lkotlin/coroutines/CoroutineContext;", "context", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/ColorUtils;", "block", "dispatch", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "resumeAllThreads", "Lio/ktor/util/internal/LockFreeLinkedListNode;", "node", "resumeAnyThread", "(Lio/ktor/util/internal/LockFreeLinkedListNode;)V", "Ljava/lang/ThreadGroup;", "dispatcherThreadGroup", "Ljava/lang/ThreadGroup;", "getDispatcherThreadGroup$annotations", "I", "Lio/ktor/util/internal/LockFreeLinkedListHead;", "tasks", "Lio/ktor/util/internal/LockFreeLinkedListHead;", "", "Lio/ktor/network/util/IOCoroutineDispatcher$IOThread;", "threads", "[Lio/ktor/network/util/IOCoroutineDispatcher$IOThread;", "IODispatchedTask", "IOThread", "Poison"}, k = 1, mv = {1, 4, 1})
public final class IOCoroutineDispatcher extends CoroutineDispatcher implements Closeable {
    private final int nThreads;
    private final IOThread[] threads;
    private final ThreadGroup dispatcherThreadGroup = new ThreadGroup("io-pool-group-sub");
    private final LockFreeLinkedListHead tasks = new LockFreeLinkedListHead();

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lio/ktor/network/util/IOCoroutineDispatcher$Poison;", "Lio/ktor/util/internal/LockFreeLinkedListNode;", "<init>", "()V"}, k = 1, mv = {1, 4, 1})
    static final class Poison extends LockFreeLinkedListNode {
    }

    private static /* synthetic */ void getDispatcherThreadGroup$annotations() {
    }

    public IOCoroutineDispatcher(int i) {
        this.nThreads = i;
        if (i <= 0) {
            StringBuilder sb = new StringBuilder("nThreads should be positive but ");
            sb.append(i);
            sb.append(" specified");
            throw new IllegalArgumentException(sb.toString().toString());
        }
        IOThread[] iOThreadArr = new IOThread[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = i2 + 1;
            iOThreadArr[i2] = new IOThread(i3, this.tasks, this.dispatcherThreadGroup);
            i2 = i3;
        }
        this.threads = iOThreadArr;
        for (int i4 = 0; i4 < i; i4++) {
            iOThreadArr[i4].start();
        }
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final void dispatch(CoroutineContext context, Runnable block) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(block, "");
        IODispatchedTask iODispatchedTask = new IODispatchedTask(block);
        this.tasks.addLast(iODispatchedTask);
        resumeAnyThread(iODispatchedTask);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        LockFreeLinkedListNode lockFreeLinkedListNode;
        if (this.tasks.getPrev() instanceof Poison) {
            return;
        }
        LockFreeLinkedListHead lockFreeLinkedListHead = this.tasks;
        Poison poison = new Poison();
        do {
            Object prev = lockFreeLinkedListHead.getPrev();
            if (prev != null) {
                lockFreeLinkedListNode = (LockFreeLinkedListNode) prev;
                if (!(!(lockFreeLinkedListNode instanceof Poison))) {
                    break;
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type io.ktor.util.internal.Node /* = io.ktor.util.internal.LockFreeLinkedListNode */");
            }
        } while (!lockFreeLinkedListNode.addNext(poison, lockFreeLinkedListHead));
        resumeAllThreads();
    }

    private final void resumeAnyThread(LockFreeLinkedListNode node) {
        IOThread[] iOThreadArr = this.threads;
        int i = this.nThreads;
        for (int i2 = 0; i2 < i && !iOThreadArr[i2].tryResume() && !node.isRemoved(); i2++) {
        }
    }

    private final void resumeAllThreads() {
        IOThread[] iOThreadArr = this.threads;
        int i = this.nThreads;
        for (int i2 = 0; i2 < i; i2++) {
            iOThreadArr[i2].tryResume();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0002\u0018\u0000 #2\u00020\u0001:\u0001#B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\n\u0018\u00010\u000fj\u0004\u0018\u0001`\u0010H\u0082Hø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0013\u001a\n\u0018\u00010\u000fj\u0004\u0018\u0001`\u0010H\u0082Hø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0012R(\u0010\u001d\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u001c0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/network/util/IOCoroutineDispatcher$IOThread;", "Ljava/lang/Thread;", "", "number", "Lio/ktor/util/internal/LockFreeLinkedListHead;", "tasks", "Ljava/lang/ThreadGroup;", "dispatcherThreadGroup", "<init>", "(ILio/ktor/util/internal/LockFreeLinkedListHead;Ljava/lang/ThreadGroup;)V", "", "t", "", "onException", "(Ljava/lang/Throwable;)V", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/ColorUtils;", "receiveOrNull", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receiveOrNullSuspend", "run", "()V", "", "tryResume", "()Z", "waitForTasks", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "awaitSuspendBlock", "Lkotlin/jvm/functions/Function1;", "cont", "Lkotlin/coroutines/Continuation;", "I", "Lio/ktor/util/internal/LockFreeLinkedListHead;", "Companion"}, k = 1, mv = {1, 4, 1})
    static final class IOThread extends Thread {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final AtomicReferenceFieldUpdater<IOThread, Continuation<Unit>> ThreadCont;
        private final Function1<Continuation<? super Unit>, Object> awaitSuspendBlock;
        private volatile Continuation<? super Unit> cont;
        private final int number;
        private final LockFreeLinkedListHead tasks;

        public IOThread(int i, LockFreeLinkedListHead lockFreeLinkedListHead, ThreadGroup threadGroup) {
            Intrinsics.checkNotNullParameter(lockFreeLinkedListHead, "");
            Intrinsics.checkNotNullParameter(threadGroup, "");
            StringBuilder sb = new StringBuilder("io-thread-");
            sb.append(i);
            super(threadGroup, sb.toString());
            this.number = i;
            this.tasks = lockFreeLinkedListHead;
            setDaemon(true);
            this.awaitSuspendBlock = new Function1<Continuation<? super Unit>, Object>() { // from class: io.ktor.network.util.IOCoroutineDispatcher$IOThread$awaitSuspendBlock$1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Continuation<? super Unit> continuation) {
                    Continuation continuationIntercepted = continuation != null ? IntrinsicsKt.intercepted(continuation) : null;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = IOCoroutineDispatcher.IOThread.ThreadCont;
                    if (AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(atomicReferenceFieldUpdater, this.this$0, null, continuationIntercepted)) {
                        return (this.this$0.tasks.getNext() == this.this$0.tasks || !AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(atomicReferenceFieldUpdater, this.this$0, continuationIntercepted, null)) ? IntrinsicsKt.getCOROUTINE_SUSPENDED() : Unit.INSTANCE;
                    }
                    throw new IllegalStateException("Failed to set continuation");
                }

                {
                    super(1);
                }
            };
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() throws InterruptedException {
            StringBuilder sb = new StringBuilder("io-dispatcher-executor-");
            sb.append(this.number);
            BuildersKt.ColorUtils(new CoroutineName(sb.toString()), new IOCoroutineDispatcher$IOThread$run$1(this, null));
        }

        public final boolean tryResume() {
            Continuation<Unit> andSet = ThreadCont.getAndSet(this, null);
            if (andSet == null) {
                return false;
            }
            Unit unit = Unit.INSTANCE;
            Result.Companion companion = Result.INSTANCE;
            andSet.resumeWith(Result.m1872constructorimpl(unit));
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void onException(Throwable t) {
            Thread threadCurrentThread = Thread.currentThread();
            Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "");
            threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(this, t);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0023, code lost:
        
            r1 = 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0049, code lost:
        
            r1 = 0;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [io.ktor.util.internal.LockFreeLinkedListNode] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v6, types: [io.ktor.util.internal.LockFreeLinkedListNode] */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r1v8 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private final /* synthetic */ java.lang.Object receiveOrNull(kotlin.coroutines.Continuation<? super java.lang.Runnable> r6) {
            /*
                r5 = this;
                io.ktor.util.internal.LockFreeLinkedListHead r0 = access$getTasks$p(r5)
                io.ktor.util.internal.LockFreeLinkedListNode r0 = (io.ktor.util.internal.LockFreeLinkedListNode) r0
            L6:
                java.lang.Object r1 = r0.getNext()
            */
            //  java.lang.String r2 = "null cannot be cast to non-null type io.ktor.util.internal.Node /* = io.ktor.util.internal.LockFreeLinkedListNode */"
            /*
                if (r1 == 0) goto L73
                io.ktor.util.internal.LockFreeLinkedListNode r1 = (io.ktor.util.internal.LockFreeLinkedListNode) r1
                r3 = 0
                if (r1 != r0) goto L14
                goto L23
            L14:
                boolean r4 = r1 instanceof java.lang.Runnable
                if (r4 == 0) goto L23
                boolean r4 = r1.remove()
                if (r4 == 0) goto L1f
                goto L24
            L1f:
                r1.helpDelete()
                goto L6
            L23:
                r1 = r3
            L24:
                java.lang.Runnable r1 = (java.lang.Runnable) r1
                if (r1 == 0) goto L29
                return r1
            L29:
                io.ktor.util.internal.LockFreeLinkedListHead r0 = access$getTasks$p(r5)
                io.ktor.util.internal.LockFreeLinkedListNode r0 = (io.ktor.util.internal.LockFreeLinkedListNode) r0
            L2f:
                java.lang.Object r1 = r0.getNext()
                if (r1 == 0) goto L6d
                io.ktor.util.internal.LockFreeLinkedListNode r1 = (io.ktor.util.internal.LockFreeLinkedListNode) r1
                if (r1 != r0) goto L3a
                goto L49
            L3a:
                boolean r4 = r1 instanceof java.lang.Runnable
                if (r4 == 0) goto L49
                boolean r4 = r1.remove()
                if (r4 == 0) goto L45
                goto L4a
            L45:
                r1.helpDelete()
                goto L2f
            L49:
                r1 = r3
            L4a:
                java.lang.Runnable r1 = (java.lang.Runnable) r1
                if (r1 == 0) goto L50
                r3 = r1
                goto L5c
            L50:
                io.ktor.util.internal.LockFreeLinkedListHead r0 = access$getTasks$p(r5)
                java.lang.Object r0 = r0.getNext()
                boolean r0 = r0 instanceof io.ktor.network.util.IOCoroutineDispatcher.Poison
                if (r0 == 0) goto L5d
            L5c:
                return r3
            L5d:
                r0 = 0
                kotlin.jvm.internal.InlineMarker.mark(r0)
                r5.waitForTasks(r6)
                r0 = 2
                kotlin.jvm.internal.InlineMarker.mark(r0)
                r0 = 1
                kotlin.jvm.internal.InlineMarker.mark(r0)
                goto L29
            L6d:
                java.lang.NullPointerException r6 = new java.lang.NullPointerException
                r6.<init>(r2)
                throw r6
            L73:
                java.lang.NullPointerException r6 = new java.lang.NullPointerException
                r6.<init>(r2)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.util.IOCoroutineDispatcher.IOThread.receiveOrNull(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0021, code lost:
        
            r1 = 0;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [io.ktor.util.internal.LockFreeLinkedListNode] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v3 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private final /* synthetic */ java.lang.Object receiveOrNullSuspend(kotlin.coroutines.Continuation<? super java.lang.Runnable> r5) {
            /*
                r4 = this;
            L0:
                io.ktor.util.internal.LockFreeLinkedListHead r0 = access$getTasks$p(r4)
                io.ktor.util.internal.LockFreeLinkedListNode r0 = (io.ktor.util.internal.LockFreeLinkedListNode) r0
            L6:
                java.lang.Object r1 = r0.getNext()
                if (r1 == 0) goto L44
                io.ktor.util.internal.LockFreeLinkedListNode r1 = (io.ktor.util.internal.LockFreeLinkedListNode) r1
                r2 = 0
                if (r1 != r0) goto L12
                goto L21
            L12:
                boolean r3 = r1 instanceof java.lang.Runnable
                if (r3 == 0) goto L21
                boolean r3 = r1.remove()
                if (r3 == 0) goto L1d
                goto L22
            L1d:
                r1.helpDelete()
                goto L6
            L21:
                r1 = r2
            L22:
                java.lang.Runnable r1 = (java.lang.Runnable) r1
                if (r1 == 0) goto L27
                return r1
            L27:
                io.ktor.util.internal.LockFreeLinkedListHead r0 = access$getTasks$p(r4)
                java.lang.Object r0 = r0.getNext()
                boolean r0 = r0 instanceof io.ktor.network.util.IOCoroutineDispatcher.Poison
                if (r0 == 0) goto L34
                return r2
            L34:
                r0 = 0
                kotlin.jvm.internal.InlineMarker.mark(r0)
                r4.waitForTasks(r5)
                r0 = 2
                kotlin.jvm.internal.InlineMarker.mark(r0)
                r0 = 1
                kotlin.jvm.internal.InlineMarker.mark(r0)
                goto L0
            L44:
                java.lang.NullPointerException r5 = new java.lang.NullPointerException
            */
            //  java.lang.String r0 = "null cannot be cast to non-null type io.ktor.util.internal.Node /* = io.ktor.util.internal.LockFreeLinkedListNode */"
            /*
                r5.<init>(r0)
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.util.IOCoroutineDispatcher.IOThread.receiveOrNullSuspend(kotlin.coroutines.Continuation):java.lang.Object");
        }

        final /* synthetic */ Object waitForTasks(Continuation<? super Unit> continuation) {
            Object objInvoke = this.awaitSuspendBlock.invoke(continuation);
            if (objInvoke == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objInvoke == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
        }

        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R.\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00060\u00048\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u0012\u0004\b\n\u0010\u0003"}, d2 = {"Lio/ktor/network/util/IOCoroutineDispatcher$IOThread$Companion;", "", "<init>", "()V", "Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;", "Lio/ktor/network/util/IOCoroutineDispatcher$IOThread;", "Lkotlin/coroutines/Continuation;", "", "ThreadCont", "Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;", "getThreadCont$annotations"}, k = 1, mv = {1, 4, 1})
        public static final class Companion {
            @JvmStatic
            private static /* synthetic */ void getThreadCont$annotations() {
            }

            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        static {
            AtomicReferenceFieldUpdater<IOThread, Continuation<Unit>> atomicReferenceFieldUpdaterNewUpdater = AtomicReferenceFieldUpdater.newUpdater(IOThread.class, Continuation.class, "cont");
            if (atomicReferenceFieldUpdaterNewUpdater == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.util.concurrent.atomic.AtomicReferenceFieldUpdater<io.ktor.network.util.IOCoroutineDispatcher.IOThread, kotlin.coroutines.Continuation<kotlin.Unit>?>");
            }
            ThreadCont = atomicReferenceFieldUpdaterNewUpdater;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0096\u0001¢\u0006\u0004\b\b\u0010\tR\u001e\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\f"}, d2 = {"Lio/ktor/network/util/IOCoroutineDispatcher$IODispatchedTask;", "Lio/ktor/util/internal/LockFreeLinkedListNode;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/ColorUtils;", "r", "<init>", "(Ljava/lang/Runnable;)V", "", "run", "()V", "Ljava/lang/Runnable;", "getR", "()Ljava/lang/Runnable;"}, k = 1, mv = {1, 4, 1})
    static final class IODispatchedTask extends LockFreeLinkedListNode implements Runnable {
        private final Runnable r;

        public IODispatchedTask(Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "");
            this.r = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.r.run();
        }

        public final Runnable getR() {
            return this.r;
        }
    }
}
