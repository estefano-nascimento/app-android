package io.grpc.stub;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import com.google.common.util.concurrent.AbstractFuture;
import com.google.common.util.concurrent.ListenableFuture;
import io.grpc.CallOptions;
import io.grpc.Channel;
import io.grpc.ClientCall;
import io.grpc.Metadata;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.StatusException;
import io.grpc.StatusRuntimeException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ClientCalls {
    static boolean ColorUtils;
    static final CallOptions.Key<StubType> ColorUtilsCompanion;
    private static final Logger IsEnabledMessageCompanion = Logger.getLogger(ClientCalls.class.getName());

    enum StubType {
        BLOCKING,
        FUTURE,
        ASYNC
    }

    static {
        ColorUtils = !Strings.isNullOrEmpty(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE")) && Boolean.parseBoolean(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE"));
        ColorUtilsCompanion = CallOptions.Key.IsEnabledMessage("internal-stub-type");
    }

    private ClientCalls() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006e  */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static <ReqT, RespT> RespT IsEnabledMessage(io.grpc.Channel r3, io.grpc.MethodDescriptor<ReqT, RespT> r4, io.grpc.CallOptions r5, ReqT r6) throws java.lang.Throwable {
        /*
            io.grpc.stub.ClientCalls$ThreadlessExecutor r0 = new io.grpc.stub.ClientCalls$ThreadlessExecutor
            r0.<init>()
            io.grpc.CallOptions$Key<io.grpc.stub.ClientCalls$StubType> r1 = io.grpc.stub.ClientCalls.ColorUtilsCompanion
            io.grpc.stub.ClientCalls$StubType r2 = io.grpc.stub.ClientCalls.StubType.BLOCKING
            io.grpc.CallOptions r5 = r5.FlutterError(r1, r2)
            io.grpc.CallOptions$Builder r5 = io.grpc.CallOptions.ColorUtilsCompanion(r5)
            r5.ToggleMessage = r0
            io.grpc.CallOptions r5 = io.grpc.CallOptions.Builder.ColorUtilsCompanion(r5)
            io.grpc.ClientCall r3 = r3.ColorUtils(r4, r5)
            r4 = 0
            com.google.common.util.concurrent.ListenableFuture r5 = FlutterError(r3, r6)     // Catch: java.lang.Throwable -> L57 java.lang.Error -> L59 java.lang.RuntimeException -> L61
        L20:
            boolean r6 = r5.isDone()     // Catch: java.lang.Throwable -> L57 java.lang.Error -> L59 java.lang.RuntimeException -> L61
            if (r6 != 0) goto L39
            r0.ColorUtilsCompanion()     // Catch: java.lang.InterruptedException -> L2a java.lang.Throwable -> L57 java.lang.Error -> L59 java.lang.RuntimeException -> L61
            goto L20
        L2a:
            r4 = move-exception
            r6 = 1
            java.lang.String r1 = "Thread interrupted"
            r3.cancel(r1, r4)     // Catch: java.lang.Throwable -> L33 java.lang.Error -> L35 java.lang.RuntimeException -> L37
            r4 = r6
            goto L20
        L33:
            r3 = move-exception
            goto L6c
        L35:
            r4 = move-exception
            goto L5c
        L37:
            r4 = move-exception
            goto L64
        L39:
            java.lang.Object r6 = io.grpc.stub.ClientCalls.ThreadlessExecutor.FlutterError     // Catch: java.lang.Throwable -> L57 java.lang.Error -> L59 java.lang.RuntimeException -> L61
            r0.ColorUtils = r6     // Catch: java.lang.Throwable -> L57 java.lang.Error -> L59 java.lang.RuntimeException -> L61
        L3d:
            java.lang.Object r6 = r0.poll()     // Catch: java.lang.Throwable -> L57 java.lang.Error -> L59 java.lang.RuntimeException -> L61
            java.lang.Runnable r6 = (java.lang.Runnable) r6     // Catch: java.lang.Throwable -> L57 java.lang.Error -> L59 java.lang.RuntimeException -> L61
            if (r6 == 0) goto L49
            io.grpc.stub.ClientCalls.ThreadlessExecutor.ColorUtilsCompanion(r6)     // Catch: java.lang.Throwable -> L57 java.lang.Error -> L59 java.lang.RuntimeException -> L61
            goto L3d
        L49:
            java.lang.Object r3 = IsEnabledMessage(r5)     // Catch: java.lang.Throwable -> L57 java.lang.Error -> L59 java.lang.RuntimeException -> L61
            if (r4 == 0) goto L56
            java.lang.Thread r4 = java.lang.Thread.currentThread()
            r4.interrupt()
        L56:
            return r3
        L57:
            r3 = move-exception
            goto L6b
        L59:
            r5 = move-exception
            r6 = r4
            r4 = r5
        L5c:
            java.lang.RuntimeException r3 = IsEnabledMessageCompanion(r3, r4)     // Catch: java.lang.Throwable -> L69
            throw r3     // Catch: java.lang.Throwable -> L69
        L61:
            r5 = move-exception
            r6 = r4
            r4 = r5
        L64:
            java.lang.RuntimeException r3 = IsEnabledMessageCompanion(r3, r4)     // Catch: java.lang.Throwable -> L69
            throw r3     // Catch: java.lang.Throwable -> L69
        L69:
            r3 = move-exception
            r4 = r6
        L6b:
            r6 = r4
        L6c:
            if (r6 == 0) goto L75
            java.lang.Thread r4 = java.lang.Thread.currentThread()
            r4.interrupt()
        L75:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.stub.ClientCalls.IsEnabledMessage(io.grpc.Channel, io.grpc.MethodDescriptor, io.grpc.CallOptions, java.lang.Object):java.lang.Object");
    }

    public static <ReqT, RespT> Iterator<RespT> IsEnabledMessageCompanion(Channel channel, MethodDescriptor<ReqT, RespT> methodDescriptor, CallOptions callOptions, ReqT reqt) {
        ThreadlessExecutor threadlessExecutor = new ThreadlessExecutor();
        CallOptions.Builder builderColorUtilsCompanion = CallOptions.ColorUtilsCompanion(callOptions.FlutterError(ColorUtilsCompanion, StubType.BLOCKING));
        builderColorUtilsCompanion.ToggleMessage = threadlessExecutor;
        ClientCall clientCallColorUtils = channel.ColorUtils(methodDescriptor, CallOptions.Builder.ColorUtilsCompanion(builderColorUtilsCompanion));
        BlockingResponseStream blockingResponseStream = new BlockingResponseStream(clientCallColorUtils, threadlessExecutor);
        ColorUtils(clientCallColorUtils, reqt, blockingResponseStream.ColorUtils);
        return blockingResponseStream;
    }

    public static <ReqT, RespT> ListenableFuture<RespT> FlutterError(ClientCall<ReqT, RespT> clientCall, ReqT reqt) {
        GrpcFuture grpcFuture = new GrpcFuture(clientCall);
        ColorUtils(clientCall, reqt, new UnaryStreamToFuture(grpcFuture));
        return grpcFuture;
    }

    private static <V> V IsEnabledMessage(Future<V> future) {
        try {
            return future.get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            Status status = Status.IsEnabledMessage;
            if (!Objects.equal(status.ICustomTabsServiceDefault, "Thread interrupted")) {
                status = new Status(status.ICustomTabsCallbackStub, "Thread interrupted", status.ICustomTabsCallback);
            }
            if (!Objects.equal(status.ICustomTabsCallback, e)) {
                status = new Status(status.ICustomTabsCallbackStub, status.ICustomTabsServiceDefault, e);
            }
            throw new StatusRuntimeException(status);
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            for (Throwable cause2 = (Throwable) Preconditions.checkNotNull(cause, "t"); cause2 != null; cause2 = cause2.getCause()) {
                if (cause2 instanceof StatusException) {
                    StatusException statusException = (StatusException) cause2;
                    throw new StatusRuntimeException(statusException.ColorUtils, statusException.FlutterError);
                }
                if (cause2 instanceof StatusRuntimeException) {
                    StatusRuntimeException statusRuntimeException = (StatusRuntimeException) cause2;
                    throw new StatusRuntimeException(statusRuntimeException.ColorUtilsCompanion, statusRuntimeException.ColorUtils);
                }
            }
            Status status2 = Status.ICustomTabsCallbackDefault;
            if (!Objects.equal(status2.ICustomTabsServiceDefault, "unexpected exception")) {
                status2 = new Status(status2.ICustomTabsCallbackStub, "unexpected exception", status2.ICustomTabsCallback);
            }
            if (!Objects.equal(status2.ICustomTabsCallback, cause)) {
                status2 = new Status(status2.ICustomTabsCallbackStub, status2.ICustomTabsServiceDefault, cause);
            }
            throw new StatusRuntimeException(status2);
        }
    }

    private static RuntimeException IsEnabledMessageCompanion(ClientCall<?, ?> clientCall, Throwable th) {
        try {
            clientCall.cancel(null, th);
        } catch (Throwable th2) {
            IsEnabledMessageCompanion.log(Level.SEVERE, "RuntimeException encountered while closing call", th2);
        }
        if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        }
        if (th instanceof Error) {
            throw ((Error) th);
        }
        throw new AssertionError(th);
    }

    /* JADX INFO: loaded from: classes10.dex */
    static abstract class StartableListener<T> extends ClientCall.Listener<T> {
        abstract void ColorUtilsCompanion();

        private StartableListener() {
        }

        /* synthetic */ StartableListener(byte b) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class CallToStreamObserverAdapter<ReqT> extends ClientCallStreamObserver<ReqT> {
        final ClientCall<ReqT, ?> ColorUtils;
        final boolean ColorUtilsCompanion;
        private Runnable Messages_gKt;
        private boolean WakelockPlusApiCompanion;
        private int WakelockPlusApi = 1;
        private boolean IsEnabledMessage = true;
        private boolean IsEnabledMessageCompanion = false;
        private boolean FlutterError = false;

        CallToStreamObserverAdapter(ClientCall<ReqT, ?> clientCall, boolean z) {
            this.ColorUtils = clientCall;
            this.ColorUtilsCompanion = z;
        }

        @Override // io.grpc.stub.StreamObserver
        public final void IsEnabledMessageCompanion(ReqT reqt) {
            Preconditions.checkState(!this.IsEnabledMessageCompanion, "Stream was terminated by error, no further calls are allowed");
            Preconditions.checkState(!this.FlutterError, "Stream is already completed, no further calls are allowed");
            this.ColorUtils.sendMessage(reqt);
        }

        @Override // io.grpc.stub.StreamObserver
        public final void IsEnabledMessage(Throwable th) {
            this.ColorUtils.cancel("Cancelled by client with StreamObserver.onError()", th);
            this.IsEnabledMessageCompanion = true;
        }

        @Override // io.grpc.stub.StreamObserver
        public final void ColorUtils() {
            this.ColorUtils.halfClose();
            this.FlutterError = true;
        }

        @Override // io.grpc.stub.CallStreamObserver
        public final boolean FlutterError() {
            return this.ColorUtils.isReady();
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class StreamObserverToCallListenerAdapter<ReqT, RespT> extends StartableListener<RespT> {
        private boolean ColorUtils;
        private final StreamObserver<RespT> FlutterError;
        private final CallToStreamObserverAdapter<ReqT> IsEnabledMessageCompanion;

        @Override // io.grpc.ClientCall.Listener
        public final void onHeaders(Metadata metadata) {
        }

        StreamObserverToCallListenerAdapter(StreamObserver<RespT> streamObserver, CallToStreamObserverAdapter<ReqT> callToStreamObserverAdapter) {
            super((byte) 0);
            this.FlutterError = streamObserver;
            this.IsEnabledMessageCompanion = callToStreamObserverAdapter;
            if (streamObserver instanceof ClientResponseObserver) {
            }
            ((CallToStreamObserverAdapter) callToStreamObserverAdapter).WakelockPlusApiCompanion = true;
        }

        @Override // io.grpc.ClientCall.Listener
        public final void onMessage(RespT respt) {
            if (this.ColorUtils && !this.IsEnabledMessageCompanion.ColorUtilsCompanion) {
                Status status = Status.WakelockPlusApi;
                if (!Objects.equal(status.ICustomTabsServiceDefault, "More than one responses received for unary or client-streaming call")) {
                    status = new Status(status.ICustomTabsCallbackStub, "More than one responses received for unary or client-streaming call", status.ICustomTabsCallback);
                }
                throw new StatusRuntimeException(status);
            }
            this.ColorUtils = true;
            this.FlutterError.IsEnabledMessageCompanion(respt);
            if (this.IsEnabledMessageCompanion.ColorUtilsCompanion && ((CallToStreamObserverAdapter) this.IsEnabledMessageCompanion).IsEnabledMessage) {
                CallToStreamObserverAdapter<ReqT> callToStreamObserverAdapter = this.IsEnabledMessageCompanion;
                if (!callToStreamObserverAdapter.ColorUtilsCompanion) {
                    callToStreamObserverAdapter.ColorUtils.request(2);
                } else {
                    callToStreamObserverAdapter.ColorUtils.request(1);
                }
            }
        }

        @Override // io.grpc.ClientCall.Listener
        public final void onReady() {
            if (((CallToStreamObserverAdapter) this.IsEnabledMessageCompanion).Messages_gKt != null) {
                ((CallToStreamObserverAdapter) this.IsEnabledMessageCompanion).Messages_gKt.run();
            }
        }

        @Override // io.grpc.stub.ClientCalls.StartableListener
        final void ColorUtilsCompanion() {
            if (((CallToStreamObserverAdapter) this.IsEnabledMessageCompanion).WakelockPlusApi > 0) {
                CallToStreamObserverAdapter<ReqT> callToStreamObserverAdapter = this.IsEnabledMessageCompanion;
                int i = ((CallToStreamObserverAdapter) callToStreamObserverAdapter).WakelockPlusApi;
                if (!callToStreamObserverAdapter.ColorUtilsCompanion && i == 1) {
                    callToStreamObserverAdapter.ColorUtils.request(2);
                } else {
                    callToStreamObserverAdapter.ColorUtils.request(i);
                }
            }
        }

        @Override // io.grpc.ClientCall.Listener
        public final void onClose(Status status, Metadata metadata) {
            if (Status.Code.OK == status.ICustomTabsCallbackStub) {
                this.FlutterError.ColorUtils();
            } else {
                this.FlutterError.IsEnabledMessage(new StatusRuntimeException(status, metadata));
            }
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class UnaryStreamToFuture<RespT> extends StartableListener<RespT> {
        private RespT ColorUtils;
        private final GrpcFuture<RespT> IsEnabledMessage;
        private boolean IsEnabledMessageCompanion;

        @Override // io.grpc.ClientCall.Listener
        public final void onHeaders(Metadata metadata) {
        }

        UnaryStreamToFuture(GrpcFuture<RespT> grpcFuture) {
            super((byte) 0);
            this.IsEnabledMessageCompanion = false;
            this.IsEnabledMessage = grpcFuture;
        }

        @Override // io.grpc.ClientCall.Listener
        public final void onMessage(RespT respt) {
            if (!this.IsEnabledMessageCompanion) {
                this.ColorUtils = respt;
                this.IsEnabledMessageCompanion = true;
            } else {
                Status status = Status.WakelockPlusApi;
                if (!Objects.equal(status.ICustomTabsServiceDefault, "More than one value received for unary call")) {
                    status = new Status(status.ICustomTabsCallbackStub, "More than one value received for unary call", status.ICustomTabsCallback);
                }
                throw new StatusRuntimeException(status);
            }
        }

        @Override // io.grpc.stub.ClientCalls.StartableListener
        final void ColorUtilsCompanion() {
            ((GrpcFuture) this.IsEnabledMessage).ColorUtilsCompanion.request(2);
        }

        @Override // io.grpc.ClientCall.Listener
        public final void onClose(Status status, Metadata metadata) {
            if (Status.Code.OK == status.ICustomTabsCallbackStub) {
                if (!this.IsEnabledMessageCompanion) {
                    GrpcFuture<RespT> grpcFuture = this.IsEnabledMessage;
                    Status status2 = Status.WakelockPlusApi;
                    if (!Objects.equal(status2.ICustomTabsServiceDefault, "No value received for unary call")) {
                        status2 = new Status(status2.ICustomTabsCallbackStub, "No value received for unary call", status2.ICustomTabsCallback);
                    }
                    grpcFuture.setException(new StatusRuntimeException(status2, metadata));
                }
                this.IsEnabledMessage.set(this.ColorUtils);
                return;
            }
            this.IsEnabledMessage.setException(new StatusRuntimeException(status, metadata));
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class GrpcFuture<RespT> extends AbstractFuture<RespT> {
        private final ClientCall<?, RespT> ColorUtilsCompanion;

        GrpcFuture(ClientCall<?, RespT> clientCall) {
            this.ColorUtilsCompanion = clientCall;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture
        public final void interruptTask() {
            this.ColorUtilsCompanion.cancel("GrpcFuture was cancelled", null);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture
        public final boolean set(@Nullable RespT respt) {
            return super.set(respt);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture
        public final boolean setException(Throwable th) {
            return super.setException(th);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture
        public final String pendingToString() {
            return MoreObjects.toStringHelper(this).add("clientCall", this.ColorUtilsCompanion).toString();
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class BlockingResponseStream<T> implements Iterator<T> {
        private final ClientCall<?, T> ColorUtilsCompanion;
        private final ThreadlessExecutor IsEnabledMessage;
        private Object IsEnabledMessageCompanion;
        private final BlockingQueue<Object> FlutterError = new ArrayBlockingQueue(3);
        final StartableListener<T> ColorUtils = new QueuingListener();

        BlockingResponseStream(ClientCall<?, T> clientCall, ThreadlessExecutor threadlessExecutor) {
            this.ColorUtilsCompanion = clientCall;
            this.IsEnabledMessage = threadlessExecutor;
        }

        private Object IsEnabledMessage() throws Throwable {
            boolean z;
            Throwable th;
            Object objTake;
            Object objPoll;
            boolean z2 = false;
            try {
                z = true;
                try {
                    if (this.IsEnabledMessage == null) {
                        while (true) {
                            try {
                                objTake = this.FlutterError.take();
                                break;
                            } catch (InterruptedException e) {
                                this.ColorUtilsCompanion.cancel("Thread interrupted", e);
                                z2 = true;
                            }
                        }
                        if (z2) {
                            Thread.currentThread().interrupt();
                        }
                        return objTake;
                    }
                    while (true) {
                        objPoll = this.FlutterError.poll();
                        if (objPoll != null) {
                            break;
                        }
                        try {
                            this.IsEnabledMessage.ColorUtilsCompanion();
                        } catch (InterruptedException e2) {
                            this.ColorUtilsCompanion.cancel("Thread interrupted", e2);
                            z2 = true;
                        }
                    }
                    if (objPoll == this || (objPoll instanceof StatusRuntimeException)) {
                        ThreadlessExecutor threadlessExecutor = this.IsEnabledMessage;
                        threadlessExecutor.ColorUtils = ThreadlessExecutor.FlutterError;
                        while (true) {
                            Runnable runnablePoll = threadlessExecutor.poll();
                            if (runnablePoll == null) {
                                break;
                            }
                            ThreadlessExecutor.ColorUtilsCompanion(runnablePoll);
                        }
                    }
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    return objPoll;
                } catch (Throwable th2) {
                    th = th2;
                }
                th = th2;
            } catch (Throwable th3) {
                z = false;
                th = th3;
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
            throw th;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            Object obj;
            while (true) {
                obj = this.IsEnabledMessageCompanion;
                if (obj != null) {
                    break;
                }
                this.IsEnabledMessageCompanion = IsEnabledMessage();
            }
            if (!(obj instanceof StatusRuntimeException)) {
                return obj != this;
            }
            StatusRuntimeException statusRuntimeException = (StatusRuntimeException) obj;
            throw new StatusRuntimeException(statusRuntimeException.ColorUtilsCompanion, statusRuntimeException.ColorUtils);
        }

        @Override // java.util.Iterator
        public final T next() {
            Object obj = this.IsEnabledMessageCompanion;
            if (!(obj instanceof StatusRuntimeException) && obj != this) {
                this.ColorUtilsCompanion.request(1);
            }
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T t = (T) this.IsEnabledMessageCompanion;
            this.IsEnabledMessageCompanion = null;
            return t;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }

        final class QueuingListener extends StartableListener<T> {
            private boolean IsEnabledMessageCompanion;

            @Override // io.grpc.ClientCall.Listener
            public final void onHeaders(Metadata metadata) {
            }

            QueuingListener() {
                super((byte) 0);
                this.IsEnabledMessageCompanion = false;
            }

            @Override // io.grpc.ClientCall.Listener
            public final void onMessage(T t) {
                Preconditions.checkState(!this.IsEnabledMessageCompanion, "ClientCall already closed");
                BlockingResponseStream.this.FlutterError.add(t);
            }

            @Override // io.grpc.ClientCall.Listener
            public final void onClose(Status status, Metadata metadata) {
                Preconditions.checkState(!this.IsEnabledMessageCompanion, "ClientCall already closed");
                if (Status.Code.OK == status.ICustomTabsCallbackStub) {
                    BlockingResponseStream.this.FlutterError.add(BlockingResponseStream.this);
                } else {
                    BlockingResponseStream.this.FlutterError.add(new StatusRuntimeException(status, metadata));
                }
                this.IsEnabledMessageCompanion = true;
            }

            @Override // io.grpc.stub.ClientCalls.StartableListener
            final void ColorUtilsCompanion() {
                BlockingResponseStream.this.ColorUtilsCompanion.request(1);
            }
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class ThreadlessExecutor extends ConcurrentLinkedQueue<Runnable> implements Executor {
        volatile Object ColorUtils;
        private static final Logger IsEnabledMessage = Logger.getLogger(ThreadlessExecutor.class.getName());
        static final Object FlutterError = new Object();

        ThreadlessExecutor() {
        }

        static void ColorUtilsCompanion(Runnable runnable) {
            try {
                runnable.run();
            } catch (Throwable th) {
                IsEnabledMessage.log(Level.WARNING, "Runnable threw exception", th);
            }
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            add(runnable);
            Object obj = this.ColorUtils;
            if (obj != FlutterError) {
                LockSupport.unpark((Thread) obj);
            } else if (remove(runnable) && ClientCalls.ColorUtils) {
                throw new RejectedExecutionException();
            }
        }

        public final void ColorUtilsCompanion() throws InterruptedException {
            if (!Thread.interrupted()) {
                Runnable runnablePoll = poll();
                if (runnablePoll == null) {
                    this.ColorUtils = Thread.currentThread();
                    do {
                        try {
                            Runnable runnablePoll2 = poll();
                            if (runnablePoll2 == null) {
                                LockSupport.park(this);
                            } else {
                                this.ColorUtils = null;
                                runnablePoll = runnablePoll2;
                            }
                        } catch (Throwable th) {
                            this.ColorUtils = null;
                            throw th;
                        }
                    } while (!Thread.interrupted());
                    throw new InterruptedException();
                }
                do {
                    try {
                        runnablePoll.run();
                    } catch (Throwable th2) {
                        IsEnabledMessage.log(Level.WARNING, "Runnable threw exception", th2);
                    }
                    runnablePoll = poll();
                } while (runnablePoll != null);
                return;
            }
            throw new InterruptedException();
        }
    }

    public static <ReqT, RespT> StreamObserver<ReqT> FlutterError(ClientCall<ReqT, RespT> clientCall, StreamObserver<RespT> streamObserver) {
        CallToStreamObserverAdapter callToStreamObserverAdapter = new CallToStreamObserverAdapter(clientCall, true);
        StreamObserverToCallListenerAdapter streamObserverToCallListenerAdapter = new StreamObserverToCallListenerAdapter(streamObserver, callToStreamObserverAdapter);
        clientCall.start(streamObserverToCallListenerAdapter, new Metadata());
        streamObserverToCallListenerAdapter.ColorUtilsCompanion();
        return callToStreamObserverAdapter;
    }

    public static <ReqT, RespT> void IsEnabledMessage(ClientCall<ReqT, RespT> clientCall, ReqT reqt, StreamObserver<RespT> streamObserver) {
        ColorUtils(clientCall, reqt, new StreamObserverToCallListenerAdapter(streamObserver, new CallToStreamObserverAdapter(clientCall, true)));
    }

    public static <ReqT, RespT> void IsEnabledMessageCompanion(ClientCall<ReqT, RespT> clientCall, ReqT reqt, StreamObserver<RespT> streamObserver) {
        ColorUtils(clientCall, reqt, new StreamObserverToCallListenerAdapter(streamObserver, new CallToStreamObserverAdapter(clientCall, false)));
    }

    private static <ReqT, RespT> void ColorUtils(ClientCall<ReqT, RespT> clientCall, ReqT reqt, StartableListener<RespT> startableListener) {
        clientCall.start(startableListener, new Metadata());
        startableListener.ColorUtilsCompanion();
        try {
            clientCall.sendMessage(reqt);
            clientCall.halfClose();
        } catch (Error e) {
            throw IsEnabledMessageCompanion(clientCall, e);
        } catch (RuntimeException e2) {
            throw IsEnabledMessageCompanion(clientCall, e2);
        }
    }
}
