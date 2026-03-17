package io.grpc.internal;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import io.grpc.Attributes;
import io.grpc.ClientStreamTracer;
import io.grpc.Compressor;
import io.grpc.Deadline;
import io.grpc.DecompressorRegistry;
import io.grpc.Metadata;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import io.grpc.SynchronizationContext;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.StreamListener;
import java.io.InputStream;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
abstract class RetriableStream<ReqT> implements ClientStream {
    private static final Status ColorUtilsCompanion;
    private static Random IsEnabledMessageCompanion;
    static final Metadata.Key<String> ToggleMessage = Metadata.Key.ColorUtilsCompanion("grpc-previous-rpc-attempts", Metadata.ColorUtilsCompanion);
    static final Metadata.Key<String> ToggleMessageCompanion = Metadata.Key.ColorUtilsCompanion("grpc-retry-pushback-ms", Metadata.ColorUtilsCompanion);
    private boolean ArtificialStackFrames;
    private final long ColorUtils;
    private final Executor FlutterError;
    private ClientStreamListener ICustomTabsCallback;
    private final boolean ICustomTabsCallbackDefault;
    private final long ICustomTabsCallbackStub;
    private long ICustomTabsCallbackStubProxy;

    @Nullable
    private final RetryPolicy ICustomTabsCallback_Parcel;
    private long ICustomTabsServiceDefault;
    private final ScheduledExecutorService ICustomTabsServiceStub;
    private FutureCanceller ICustomTabsServiceStubProxy;
    private Status ICustomTabsService_Parcel;
    private FutureCanceller IEngagementSignalsCallback;

    @Nullable
    private final Throttle IEngagementSignalsCallbackDefault;
    private Status IsEnabledMessage;
    private final Metadata Messages_gKt;

    @Nullable
    private final HedgingPolicy WakelockPlusApiCodec;
    private final ChannelBufferMeter WakelockPlusApiCompanion;
    final MethodDescriptor<ReqT, ?> WakelockPlusApiCompanioncodec2;
    private final Executor _CREATION = new SynchronizationContext(new Thread.UncaughtExceptionHandler() { // from class: io.grpc.internal.RetriableStream.1
        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            Status statusFlutterError = Status.FlutterError(th);
            if (!Objects.equal(statusFlutterError.ICustomTabsServiceDefault, "Uncaught exception in the SynchronizationContext. Re-thrown.")) {
                statusFlutterError = new Status(statusFlutterError.ICustomTabsCallbackStub, "Uncaught exception in the SynchronizationContext. Re-thrown.", statusFlutterError.ICustomTabsCallback);
            }
            throw new StatusRuntimeException(statusFlutterError);
        }
    });
    private final Object CoroutineDebuggingKt = new Object();
    private final InsightBuilder WakelockPlusApi = new InsightBuilder();
    volatile State WakelockPlusApiCompanionExternalSyntheticLambda1 = new State(new ArrayList(8), Collections.emptyList(), null, null, false, false, false, 0);
    private final AtomicBoolean ICustomTabsService = new AtomicBoolean();
    private final AtomicInteger _BOUNDARY = new AtomicInteger();
    private final AtomicInteger WakelockPlusApiCompanionExternalSyntheticLambda0 = new AtomicInteger();

    interface BufferEntry {
        void ColorUtilsCompanion(Substream substream);
    }

    abstract ClientStream ColorUtilsCompanion(Metadata metadata, ClientStreamTracer.Factory factory, int i, boolean z);

    @CheckReturnValue
    @Nullable
    abstract Status ToggleMessageCompanion();

    abstract void WakelockPlusApi();

    static /* synthetic */ void IsEnabledMessage(RetriableStream retriableStream, Status status, ClientStreamListener.RpcProgress rpcProgress, Metadata metadata) {
        retriableStream._CREATION.execute(new AnonymousClass4(status, rpcProgress, metadata));
    }

    static /* synthetic */ boolean IsEnabledMessage(RetriableStream retriableStream) {
        retriableStream.ArtificialStackFrames = true;
        return true;
    }

    static {
        Status status = Status.IsEnabledMessage;
        if (!Objects.equal(status.ICustomTabsServiceDefault, "Stream thrown away because RetriableStream committed")) {
            status = new Status(status.ICustomTabsCallbackStub, "Stream thrown away because RetriableStream committed", status.ICustomTabsCallback);
        }
        ColorUtilsCompanion = status;
        IsEnabledMessageCompanion = new Random();
    }

    RetriableStream(MethodDescriptor<ReqT, ?> methodDescriptor, Metadata metadata, ChannelBufferMeter channelBufferMeter, long j, long j2, Executor executor, ScheduledExecutorService scheduledExecutorService, @Nullable RetryPolicy retryPolicy, @Nullable HedgingPolicy hedgingPolicy, @Nullable Throttle throttle) {
        this.WakelockPlusApiCompanioncodec2 = methodDescriptor;
        this.WakelockPlusApiCompanion = channelBufferMeter;
        this.ICustomTabsCallbackStub = j;
        this.ColorUtils = j2;
        this.FlutterError = executor;
        this.ICustomTabsServiceStub = scheduledExecutorService;
        this.Messages_gKt = metadata;
        this.ICustomTabsCallback_Parcel = retryPolicy;
        if (retryPolicy != null) {
            this.ICustomTabsCallbackStubProxy = retryPolicy.IsEnabledMessageCompanion;
        }
        this.WakelockPlusApiCodec = hedgingPolicy;
        Preconditions.checkArgument(retryPolicy == null || hedgingPolicy == null, "Should not provide both retryPolicy and hedgingPolicy");
        this.ICustomTabsCallbackDefault = hedgingPolicy != null;
        this.IEngagementSignalsCallbackDefault = throttle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @CheckReturnValue
    @Nullable
    public Runnable ColorUtilsCompanion(final Substream substream) {
        List<BufferEntry> list;
        Collection collectionEmptyList;
        Future<?> future;
        final Future<?> future2;
        synchronized (this.CoroutineDebuggingKt) {
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.Messages_gKt != null) {
                return null;
            }
            final Collection<Substream> collection = this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage;
            State state = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            boolean z = false;
            Preconditions.checkState(state.Messages_gKt == null, "Already committed");
            List<BufferEntry> list2 = state.ColorUtils;
            if (state.IsEnabledMessage.contains(substream)) {
                list = null;
                collectionEmptyList = Collections.singleton(substream);
                z = true;
            } else {
                list = list2;
                collectionEmptyList = Collections.emptyList();
            }
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new State(list, collectionEmptyList, state.FlutterError, substream, state.ColorUtilsCompanion, z, state.WakelockPlusApiCompanion, state.IsEnabledMessageCompanion);
            this.WakelockPlusApiCompanion.IsEnabledMessageCompanion.addAndGet(-this.ICustomTabsServiceDefault);
            FutureCanceller futureCanceller = this.ICustomTabsServiceStubProxy;
            if (futureCanceller != null) {
                futureCanceller.ColorUtilsCompanion = true;
                future = futureCanceller.IsEnabledMessageCompanion;
                this.ICustomTabsServiceStubProxy = null;
            } else {
                future = null;
            }
            FutureCanceller futureCanceller2 = this.IEngagementSignalsCallback;
            if (futureCanceller2 != null) {
                futureCanceller2.ColorUtilsCompanion = true;
                Future<?> future3 = futureCanceller2.IsEnabledMessageCompanion;
                this.IEngagementSignalsCallback = null;
                future2 = future3;
            } else {
                future2 = null;
            }
            final Future<?> future4 = future;
            return new Runnable() { // from class: io.grpc.internal.RetriableStream.1CommitTask
                @Override // java.lang.Runnable
                public void run() {
                    for (Substream substream2 : collection) {
                        if (substream2 != substream) {
                            substream2.FlutterError.IsEnabledMessage(RetriableStream.ColorUtilsCompanion);
                        }
                    }
                    Future future5 = future4;
                    if (future5 != null) {
                        future5.cancel(false);
                    }
                    Future future6 = future2;
                    if (future6 != null) {
                        future6.cancel(false);
                    }
                    RetriableStream.this.WakelockPlusApi();
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public Substream FlutterError(int i, boolean z) {
        int i2;
        do {
            i2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0.get();
            if (i2 < 0) {
                return null;
            }
        } while (!this.WakelockPlusApiCompanionExternalSyntheticLambda0.compareAndSet(i2, i2 + 1));
        Substream substream = new Substream(i);
        final BufferSizeTracer bufferSizeTracer = new BufferSizeTracer(substream);
        ClientStreamTracer.Factory factory = new ClientStreamTracer.Factory() { // from class: io.grpc.internal.RetriableStream.2
            @Override // io.grpc.ClientStreamTracer.Factory
            public final ClientStreamTracer ColorUtils() {
                return bufferSizeTracer;
            }
        };
        Metadata metadata = this.Messages_gKt;
        Metadata metadata2 = new Metadata();
        metadata2.IsEnabledMessage(metadata);
        if (i > 0) {
            metadata2.FlutterError(ToggleMessage, String.valueOf(i));
        }
        substream.FlutterError = ColorUtilsCompanion(metadata2, factory, i, z);
        return substream;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0023, code lost:
    
        r8.WakelockPlusApiCompanionExternalSyntheticLambda1 = r5.ColorUtils(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x002d, code lost:
    
        if (ColorUtilsCompanion() != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0030, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0031, code lost:
    
        r1 = new io.grpc.internal.RetriableStream.AnonymousClass3(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0037, code lost:
    
        if (r1 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0039, code lost:
    
        r8._CREATION.execute(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x003f, code lost:
    
        r0 = r9.FlutterError;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0045, code lost:
    
        if (r8.WakelockPlusApiCompanionExternalSyntheticLambda1.Messages_gKt != r9) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0047, code lost:
    
        r9 = r8.IsEnabledMessage;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x004a, code lost:
    
        r9 = io.grpc.internal.RetriableStream.ColorUtilsCompanion;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x004c, code lost:
    
        r0.IsEnabledMessage(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x004f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007d, code lost:
    
        r2 = r3.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0085, code lost:
    
        if (r2.hasNext() == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0087, code lost:
    
        r4 = (io.grpc.internal.RetriableStream.BufferEntry) r2.next();
        r4.ColorUtilsCompanion(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0092, code lost:
    
        if ((r4 instanceof io.grpc.internal.RetriableStream.StartEntry) == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0094, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0095, code lost:
    
        if (r0 == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0097, code lost:
    
        r4 = r8.WakelockPlusApiCompanionExternalSyntheticLambda1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x009b, code lost:
    
        if (r4.Messages_gKt == null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x009f, code lost:
    
        if (r4.Messages_gKt != r9) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a3, code lost:
    
        if (r4.ColorUtilsCompanion == false) goto L73;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ColorUtils(io.grpc.internal.RetriableStream.Substream r9) {
        /*
            r8 = this;
            r0 = 0
            r1 = 0
            r2 = r0
            r3 = r1
        L4:
            java.lang.Object r4 = r8.CoroutineDebuggingKt
            monitor-enter(r4)
            io.grpc.internal.RetriableStream$State r5 = r8.WakelockPlusApiCompanionExternalSyntheticLambda1     // Catch: java.lang.Throwable -> La8
            if (r0 == 0) goto L1b
            io.grpc.internal.RetriableStream$Substream r6 = r5.Messages_gKt     // Catch: java.lang.Throwable -> La8
            if (r6 == 0) goto L15
            io.grpc.internal.RetriableStream$Substream r6 = r5.Messages_gKt     // Catch: java.lang.Throwable -> La8
            if (r6 == r9) goto L15
            monitor-exit(r4)
            goto L37
        L15:
            boolean r6 = r5.ColorUtilsCompanion     // Catch: java.lang.Throwable -> La8
            if (r6 == 0) goto L1b
            monitor-exit(r4)
            goto L37
        L1b:
            java.util.List<io.grpc.internal.RetriableStream$BufferEntry> r6 = r5.ColorUtils     // Catch: java.lang.Throwable -> La8
            int r6 = r6.size()     // Catch: java.lang.Throwable -> La8
            if (r2 != r6) goto L50
            io.grpc.internal.RetriableStream$State r0 = r5.ColorUtils(r9)     // Catch: java.lang.Throwable -> La8
            r8.WakelockPlusApiCompanionExternalSyntheticLambda1 = r0     // Catch: java.lang.Throwable -> La8
            boolean r0 = r8.ColorUtilsCompanion()     // Catch: java.lang.Throwable -> La8
            if (r0 != 0) goto L31
            monitor-exit(r4)
            return
        L31:
            io.grpc.internal.RetriableStream$3 r1 = new io.grpc.internal.RetriableStream$3     // Catch: java.lang.Throwable -> La8
            r1.<init>()     // Catch: java.lang.Throwable -> La8
            monitor-exit(r4)
        L37:
            if (r1 == 0) goto L3f
            java.util.concurrent.Executor r9 = r8._CREATION
            r9.execute(r1)
            return
        L3f:
            io.grpc.internal.ClientStream r0 = r9.FlutterError
            io.grpc.internal.RetriableStream$State r1 = r8.WakelockPlusApiCompanionExternalSyntheticLambda1
            io.grpc.internal.RetriableStream$Substream r1 = r1.Messages_gKt
            if (r1 != r9) goto L4a
            io.grpc.Status r9 = r8.IsEnabledMessage
            goto L4c
        L4a:
            io.grpc.Status r9 = io.grpc.internal.RetriableStream.ColorUtilsCompanion
        L4c:
            r0.IsEnabledMessage(r9)
            return
        L50:
            boolean r6 = r9.ColorUtilsCompanion     // Catch: java.lang.Throwable -> La8
            if (r6 == 0) goto L56
            monitor-exit(r4)
            return
        L56:
            int r6 = r2 + 128
            java.util.List<io.grpc.internal.RetriableStream$BufferEntry> r7 = r5.ColorUtils     // Catch: java.lang.Throwable -> La8
            int r7 = r7.size()     // Catch: java.lang.Throwable -> La8
            int r6 = java.lang.Math.min(r6, r7)     // Catch: java.lang.Throwable -> La8
            if (r3 != 0) goto L70
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> La8
            java.util.List<io.grpc.internal.RetriableStream$BufferEntry> r5 = r5.ColorUtils     // Catch: java.lang.Throwable -> La8
            java.util.List r2 = r5.subList(r2, r6)     // Catch: java.lang.Throwable -> La8
            r3.<init>(r2)     // Catch: java.lang.Throwable -> La8
            goto L7c
        L70:
            r3.clear()     // Catch: java.lang.Throwable -> La8
            java.util.List<io.grpc.internal.RetriableStream$BufferEntry> r5 = r5.ColorUtils     // Catch: java.lang.Throwable -> La8
            java.util.List r2 = r5.subList(r2, r6)     // Catch: java.lang.Throwable -> La8
            r3.addAll(r2)     // Catch: java.lang.Throwable -> La8
        L7c:
            monitor-exit(r4)
            java.util.Iterator r2 = r3.iterator()
        L81:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto La5
            java.lang.Object r4 = r2.next()
            io.grpc.internal.RetriableStream$BufferEntry r4 = (io.grpc.internal.RetriableStream.BufferEntry) r4
            r4.ColorUtilsCompanion(r9)
            boolean r4 = r4 instanceof io.grpc.internal.RetriableStream.StartEntry
            if (r4 == 0) goto L95
            r0 = 1
        L95:
            if (r0 == 0) goto L81
            io.grpc.internal.RetriableStream$State r4 = r8.WakelockPlusApiCompanionExternalSyntheticLambda1
            io.grpc.internal.RetriableStream$Substream r5 = r4.Messages_gKt
            if (r5 == 0) goto La1
            io.grpc.internal.RetriableStream$Substream r5 = r4.Messages_gKt
            if (r5 != r9) goto La5
        La1:
            boolean r4 = r4.ColorUtilsCompanion
            if (r4 == 0) goto L81
        La5:
            r2 = r6
            goto L4
        La8:
            r9 = move-exception
            monitor-exit(r4)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.RetriableStream.ColorUtils(io.grpc.internal.RetriableStream$Substream):void");
    }

    class StartEntry implements BufferEntry {
        StartEntry() {
        }

        @Override // io.grpc.internal.RetriableStream.BufferEntry
        public final void ColorUtilsCompanion(Substream substream) {
            substream.FlutterError.FlutterError(new Sublistener(substream));
        }
    }

    @Override // io.grpc.internal.ClientStream
    public final void FlutterError(ClientStreamListener clientStreamListener) {
        FutureCanceller futureCanceller;
        Throttle throttle;
        this.ICustomTabsCallback = clientStreamListener;
        Status statusToggleMessageCompanion = ToggleMessageCompanion();
        if (statusToggleMessageCompanion != null) {
            IsEnabledMessage(statusToggleMessageCompanion);
            return;
        }
        synchronized (this.CoroutineDebuggingKt) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils.add(new StartEntry());
        }
        Substream substreamFlutterError = FlutterError(0, false);
        if (substreamFlutterError == null) {
            return;
        }
        if (this.ICustomTabsCallbackDefault) {
            synchronized (this.CoroutineDebuggingKt) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = this.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError(substreamFlutterError);
                if (!ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1) || ((throttle = this.IEngagementSignalsCallbackDefault) != null && throttle.IsEnabledMessage.get() <= throttle.ColorUtils)) {
                    futureCanceller = null;
                } else {
                    futureCanceller = new FutureCanceller(this.CoroutineDebuggingKt);
                    this.IEngagementSignalsCallback = futureCanceller;
                }
            }
            if (futureCanceller != null) {
                ScheduledFuture<?> scheduledFutureSchedule = this.ICustomTabsServiceStub.schedule(new HedgingRunnable(futureCanceller), this.WakelockPlusApiCodec.ColorUtils, TimeUnit.NANOSECONDS);
                synchronized (futureCanceller.IsEnabledMessage) {
                    if (!futureCanceller.ColorUtilsCompanion) {
                        futureCanceller.IsEnabledMessageCompanion = scheduledFutureSchedule;
                    }
                }
            }
        }
        ColorUtils(substreamFlutterError);
    }

    final class HedgingRunnable implements Runnable {
        final FutureCanceller ColorUtils;

        HedgingRunnable(FutureCanceller futureCanceller) {
            this.ColorUtils = futureCanceller;
        }

        @Override // java.lang.Runnable
        public final void run() {
            RetriableStream retriableStream = RetriableStream.this;
            final Substream substreamFlutterError = retriableStream.FlutterError(retriableStream.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion, false);
            if (substreamFlutterError == null) {
                return;
            }
            RetriableStream.this.FlutterError.execute(new Runnable() { // from class: io.grpc.internal.RetriableStream.HedgingRunnable.1
                /* JADX WARN: Removed duplicated region for block: B:14:0x006c A[Catch: all -> 0x00e4, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0009, B:7:0x0014, B:9:0x003b, B:11:0x0045, B:13:0x0057, B:14:0x006c), top: B:40:0x0009 }] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void run() {
                    /*
                        Method dump skipped, instruction units count: 231
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.RetriableStream.HedgingRunnable.AnonymousClass1.run():void");
                }
            });
        }
    }

    @Override // io.grpc.internal.ClientStream
    public final void IsEnabledMessage(Status status) {
        Substream substream;
        Substream substream2 = new Substream(0);
        substream2.FlutterError = new NoopClientStream();
        Runnable runnableColorUtilsCompanion = ColorUtilsCompanion(substream2);
        if (runnableColorUtilsCompanion != null) {
            this.ICustomTabsService_Parcel = status;
            runnableColorUtilsCompanion.run();
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0.addAndGet(Integer.MIN_VALUE) == Integer.MIN_VALUE) {
                this._CREATION.execute(new AnonymousClass4(status, ClientStreamListener.RpcProgress.PROCESSED, new Metadata()));
                return;
            }
            return;
        }
        synchronized (this.CoroutineDebuggingKt) {
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage.contains(this.WakelockPlusApiCompanionExternalSyntheticLambda1.Messages_gKt)) {
                substream = this.WakelockPlusApiCompanionExternalSyntheticLambda1.Messages_gKt;
            } else {
                this.IsEnabledMessage = status;
                substream = null;
            }
            State state = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new State(state.ColorUtils, state.IsEnabledMessage, state.FlutterError, state.Messages_gKt, true, state.ToggleMessageCompanion, state.WakelockPlusApiCompanion, state.IsEnabledMessageCompanion);
        }
        if (substream != null) {
            substream.FlutterError.IsEnabledMessage(status);
        }
    }

    final void ColorUtilsCompanion(BufferEntry bufferEntry) {
        Collection<Substream> collection;
        synchronized (this.CoroutineDebuggingKt) {
            if (!this.WakelockPlusApiCompanionExternalSyntheticLambda1.ToggleMessageCompanion) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils.add(bufferEntry);
            }
            collection = this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage;
        }
        Iterator<Substream> it = collection.iterator();
        while (it.hasNext()) {
            bufferEntry.ColorUtilsCompanion(it.next());
        }
    }

    @Override // io.grpc.internal.Stream
    public final void FlutterError(InputStream inputStream) {
        throw new IllegalStateException("RetriableStream.writeMessage() should not be called directly");
    }

    @Override // io.grpc.internal.Stream
    public final void ColorUtils(final int i) {
        State state = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (state.ToggleMessageCompanion) {
            state.Messages_gKt.FlutterError.ColorUtils(i);
        } else {
            ColorUtilsCompanion(new BufferEntry() { // from class: io.grpc.internal.RetriableStream.1RequestEntry
                @Override // io.grpc.internal.RetriableStream.BufferEntry
                public final void ColorUtilsCompanion(Substream substream) {
                    substream.FlutterError.ColorUtils(i);
                }
            });
        }
    }

    @Override // io.grpc.internal.Stream
    public final void ColorUtils() {
        State state = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (state.ToggleMessageCompanion) {
            state.Messages_gKt.FlutterError.ColorUtils();
        } else {
            ColorUtilsCompanion(new BufferEntry() { // from class: io.grpc.internal.RetriableStream.1FlushEntry
                @Override // io.grpc.internal.RetriableStream.BufferEntry
                public final void ColorUtilsCompanion(Substream substream) {
                    substream.FlutterError.ColorUtils();
                }
            });
        }
    }

    @Override // io.grpc.internal.Stream
    public final boolean ColorUtilsCompanion() {
        Iterator<Substream> it = this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage.iterator();
        while (it.hasNext()) {
            if (it.next().FlutterError.ColorUtilsCompanion()) {
                return true;
            }
        }
        return false;
    }

    @Override // io.grpc.internal.Stream
    public final void IsEnabledMessage() {
        ColorUtilsCompanion(new BufferEntry() { // from class: io.grpc.internal.RetriableStream.1OptimizeDirectEntry
            @Override // io.grpc.internal.RetriableStream.BufferEntry
            public final void ColorUtilsCompanion(Substream substream) {
                substream.FlutterError.IsEnabledMessage();
            }
        });
    }

    @Override // io.grpc.internal.Stream
    public final void IsEnabledMessageCompanion(final Compressor compressor) {
        ColorUtilsCompanion(new BufferEntry() { // from class: io.grpc.internal.RetriableStream.1CompressorEntry
            @Override // io.grpc.internal.RetriableStream.BufferEntry
            public final void ColorUtilsCompanion(Substream substream) {
                substream.FlutterError.IsEnabledMessageCompanion(compressor);
            }
        });
    }

    @Override // io.grpc.internal.ClientStream
    public final void FlutterError(final boolean z) {
        ColorUtilsCompanion(new BufferEntry() { // from class: io.grpc.internal.RetriableStream.1FullStreamDecompressionEntry
            @Override // io.grpc.internal.RetriableStream.BufferEntry
            public final void ColorUtilsCompanion(Substream substream) {
                substream.FlutterError.FlutterError(z);
            }
        });
    }

    @Override // io.grpc.internal.Stream
    public final void ColorUtils(final boolean z) {
        ColorUtilsCompanion(new BufferEntry() { // from class: io.grpc.internal.RetriableStream.1MessageCompressionEntry
            @Override // io.grpc.internal.RetriableStream.BufferEntry
            public final void ColorUtilsCompanion(Substream substream) {
                substream.FlutterError.ColorUtils(z);
            }
        });
    }

    @Override // io.grpc.internal.ClientStream
    public final void IsEnabledMessageCompanion() {
        ColorUtilsCompanion(new BufferEntry() { // from class: io.grpc.internal.RetriableStream.1HalfCloseEntry
            @Override // io.grpc.internal.RetriableStream.BufferEntry
            public final void ColorUtilsCompanion(Substream substream) {
                substream.FlutterError.IsEnabledMessageCompanion();
            }
        });
    }

    @Override // io.grpc.internal.ClientStream
    public final void ColorUtilsCompanion(final String str) {
        ColorUtilsCompanion(new BufferEntry() { // from class: io.grpc.internal.RetriableStream.1AuthorityEntry
            @Override // io.grpc.internal.RetriableStream.BufferEntry
            public final void ColorUtilsCompanion(Substream substream) {
                substream.FlutterError.ColorUtilsCompanion(str);
            }
        });
    }

    @Override // io.grpc.internal.ClientStream
    public final void IsEnabledMessage(final DecompressorRegistry decompressorRegistry) {
        ColorUtilsCompanion(new BufferEntry() { // from class: io.grpc.internal.RetriableStream.1DecompressorRegistryEntry
            @Override // io.grpc.internal.RetriableStream.BufferEntry
            public final void ColorUtilsCompanion(Substream substream) {
                substream.FlutterError.IsEnabledMessage(decompressorRegistry);
            }
        });
    }

    @Override // io.grpc.internal.ClientStream
    public final void FlutterError(final int i) {
        ColorUtilsCompanion(new BufferEntry() { // from class: io.grpc.internal.RetriableStream.1MaxInboundMessageSizeEntry
            @Override // io.grpc.internal.RetriableStream.BufferEntry
            public final void ColorUtilsCompanion(Substream substream) {
                substream.FlutterError.FlutterError(i);
            }
        });
    }

    @Override // io.grpc.internal.ClientStream
    public final void ColorUtilsCompanion(final int i) {
        ColorUtilsCompanion(new BufferEntry() { // from class: io.grpc.internal.RetriableStream.1MaxOutboundMessageSizeEntry
            @Override // io.grpc.internal.RetriableStream.BufferEntry
            public final void ColorUtilsCompanion(Substream substream) {
                substream.FlutterError.ColorUtilsCompanion(i);
            }
        });
    }

    @Override // io.grpc.internal.ClientStream
    public final void IsEnabledMessage(final Deadline deadline) {
        ColorUtilsCompanion(new BufferEntry() { // from class: io.grpc.internal.RetriableStream.1DeadlineEntry
            @Override // io.grpc.internal.RetriableStream.BufferEntry
            public final void ColorUtilsCompanion(Substream substream) {
                substream.FlutterError.IsEnabledMessage(deadline);
            }
        });
    }

    @Override // io.grpc.internal.ClientStream
    public final Attributes FlutterError() {
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.Messages_gKt != null) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda1.Messages_gKt.FlutterError.FlutterError();
        }
        return Attributes.FlutterError;
    }

    @Override // io.grpc.internal.ClientStream
    public final void ColorUtils(InsightBuilder insightBuilder) {
        State state;
        synchronized (this.CoroutineDebuggingKt) {
            insightBuilder.IsEnabledMessageCompanion("closed", this.WakelockPlusApi);
            state = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }
        if (state.Messages_gKt != null) {
            InsightBuilder insightBuilder2 = new InsightBuilder();
            state.Messages_gKt.FlutterError.ColorUtils(insightBuilder2);
            insightBuilder.IsEnabledMessageCompanion("committed", insightBuilder2);
            return;
        }
        InsightBuilder insightBuilder3 = new InsightBuilder();
        for (Substream substream : state.IsEnabledMessage) {
            InsightBuilder insightBuilder4 = new InsightBuilder();
            substream.FlutterError.ColorUtils(insightBuilder4);
            insightBuilder3.FlutterError.add(String.valueOf(insightBuilder4));
        }
        insightBuilder.IsEnabledMessageCompanion(TtmlNode.TEXT_EMPHASIS_MARK_OPEN, insightBuilder3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ColorUtilsCompanion(State state) {
        return state.Messages_gKt == null && state.IsEnabledMessageCompanion < this.WakelockPlusApiCodec.IsEnabledMessage && !state.WakelockPlusApiCompanion;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ToggleMessage() {
        Future<?> future;
        synchronized (this.CoroutineDebuggingKt) {
            FutureCanceller futureCanceller = this.IEngagementSignalsCallback;
            future = null;
            if (futureCanceller != null) {
                futureCanceller.ColorUtilsCompanion = true;
                Future<?> future2 = futureCanceller.IsEnabledMessageCompanion;
                this.IEngagementSignalsCallback = null;
                future = future2;
            }
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage();
        }
        if (future != null) {
            future.cancel(false);
        }
    }

    /* JADX INFO: renamed from: io.grpc.internal.RetriableStream$4, reason: invalid class name */
    class AnonymousClass4 implements Runnable {
        final /* synthetic */ Metadata ColorUtils;
        final /* synthetic */ Status ColorUtilsCompanion;
        final /* synthetic */ ClientStreamListener.RpcProgress IsEnabledMessageCompanion;

        AnonymousClass4(Status status, ClientStreamListener.RpcProgress rpcProgress, Metadata metadata) {
            this.ColorUtilsCompanion = status;
            this.IsEnabledMessageCompanion = rpcProgress;
            this.ColorUtils = metadata;
        }

        @Override // java.lang.Runnable
        public void run() {
            RetriableStream.IsEnabledMessage(RetriableStream.this);
            RetriableStream.this.ICustomTabsCallback.ColorUtils(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.ColorUtils);
        }
    }

    final class Sublistener implements ClientStreamListener {
        final Substream ColorUtilsCompanion;

        Sublistener(Substream substream) {
            this.ColorUtilsCompanion = substream;
        }

        @Override // io.grpc.internal.ClientStreamListener
        public final void IsEnabledMessageCompanion(final Metadata metadata) {
            int i;
            int i2;
            RetriableStream.IsEnabledMessage(RetriableStream.this, this.ColorUtilsCompanion);
            if (RetriableStream.this.WakelockPlusApiCompanionExternalSyntheticLambda1.Messages_gKt == this.ColorUtilsCompanion) {
                if (RetriableStream.this.IEngagementSignalsCallbackDefault != null) {
                    Throttle throttle = RetriableStream.this.IEngagementSignalsCallbackDefault;
                    do {
                        i = throttle.IsEnabledMessage.get();
                        i2 = throttle.IsEnabledMessageCompanion;
                        if (i == i2) {
                            break;
                        }
                    } while (!throttle.IsEnabledMessage.compareAndSet(i, Math.min(throttle.FlutterError + i, i2)));
                }
                RetriableStream.this._CREATION.execute(new Runnable() { // from class: io.grpc.internal.RetriableStream.Sublistener.1
                    @Override // java.lang.Runnable
                    public void run() {
                        RetriableStream.this.ICustomTabsCallback.IsEnabledMessageCompanion(metadata);
                    }
                });
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:71:0x01dc, code lost:
        
            if (r20.ColorUtils.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError.isEmpty() == false) goto L72;
         */
        /* JADX WARN: Removed duplicated region for block: B:136:0x034d  */
        /* JADX WARN: Removed duplicated region for block: B:147:0x0367  */
        @Override // io.grpc.internal.ClientStreamListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void ColorUtils(io.grpc.Status r21, io.grpc.internal.ClientStreamListener.RpcProgress r22, io.grpc.Metadata r23) {
            /*
                Method dump skipped, instruction units count: 919
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.RetriableStream.Sublistener.ColorUtils(io.grpc.Status, io.grpc.internal.ClientStreamListener$RpcProgress, io.grpc.Metadata):void");
        }

        @Nullable
        private static Integer ColorUtilsCompanion(Metadata metadata) {
            String str = (String) metadata.IsEnabledMessage(RetriableStream.ToggleMessageCompanion);
            if (str == null) {
                return null;
            }
            try {
                return Integer.valueOf(str);
            } catch (NumberFormatException unused) {
                return -1;
            }
        }

        @Override // io.grpc.internal.StreamListener
        public final void ColorUtils(final StreamListener.MessageProducer messageProducer) {
            State state = RetriableStream.this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            Preconditions.checkState(state.Messages_gKt != null, "Headers should be received prior to messages.");
            if (state.Messages_gKt != this.ColorUtilsCompanion) {
                return;
            }
            RetriableStream.this._CREATION.execute(new Runnable() { // from class: io.grpc.internal.RetriableStream.Sublistener.3
                @Override // java.lang.Runnable
                public void run() {
                    RetriableStream.this.ICustomTabsCallback.ColorUtils(messageProducer);
                }
            });
        }

        @Override // io.grpc.internal.StreamListener
        public final void FlutterError() {
            if (RetriableStream.this.ColorUtilsCompanion()) {
                RetriableStream.this._CREATION.execute(new Runnable() { // from class: io.grpc.internal.RetriableStream.Sublistener.4
                    @Override // java.lang.Runnable
                    public void run() {
                        if (RetriableStream.this.ArtificialStackFrames) {
                            return;
                        }
                        RetriableStream.this.ICustomTabsCallback.FlutterError();
                    }
                });
            }
        }
    }

    static final class State {

        @Nullable
        final List<BufferEntry> ColorUtils;
        final boolean ColorUtilsCompanion;
        final Collection<Substream> FlutterError;
        final Collection<Substream> IsEnabledMessage;
        final int IsEnabledMessageCompanion;

        @Nullable
        final Substream Messages_gKt;
        final boolean ToggleMessageCompanion;
        final boolean WakelockPlusApiCompanion;

        State(@Nullable List<BufferEntry> list, Collection<Substream> collection, Collection<Substream> collection2, @Nullable Substream substream, boolean z, boolean z2, boolean z3, int i) {
            this.ColorUtils = list;
            this.IsEnabledMessage = (Collection) Preconditions.checkNotNull(collection, "drainedSubstreams");
            this.Messages_gKt = substream;
            this.FlutterError = collection2;
            this.ColorUtilsCompanion = z;
            this.ToggleMessageCompanion = z2;
            this.WakelockPlusApiCompanion = z3;
            this.IsEnabledMessageCompanion = i;
            Preconditions.checkState(!z2 || list == null, "passThrough should imply buffer is null");
            Preconditions.checkState((z2 && substream == null) ? false : true, "passThrough should imply winningSubstream != null");
            Preconditions.checkState(!z2 || (collection.size() == 1 && collection.contains(substream)) || (collection.size() == 0 && substream.ColorUtilsCompanion), "passThrough should imply winningSubstream is drained");
            Preconditions.checkState((z && substream == null) ? false : true, "cancelled should imply committed");
        }

        @CheckReturnValue
        final State ColorUtils(Substream substream) {
            Collection collectionUnmodifiableCollection;
            Preconditions.checkState(!this.ToggleMessageCompanion, "Already passThrough");
            if (substream.ColorUtilsCompanion) {
                collectionUnmodifiableCollection = this.IsEnabledMessage;
            } else if (this.IsEnabledMessage.isEmpty()) {
                collectionUnmodifiableCollection = Collections.singletonList(substream);
            } else {
                ArrayList arrayList = new ArrayList(this.IsEnabledMessage);
                arrayList.add(substream);
                collectionUnmodifiableCollection = Collections.unmodifiableCollection(arrayList);
            }
            Collection collection = collectionUnmodifiableCollection;
            Substream substream2 = this.Messages_gKt;
            boolean z = substream2 != null;
            List<BufferEntry> list = this.ColorUtils;
            if (z) {
                Preconditions.checkState(substream2 == substream, "Another RPC attempt has already committed");
                list = null;
            }
            return new State(list, collection, this.FlutterError, this.Messages_gKt, this.ColorUtilsCompanion, z, this.WakelockPlusApiCompanion, this.IsEnabledMessageCompanion);
        }

        @CheckReturnValue
        final State IsEnabledMessage() {
            return this.WakelockPlusApiCompanion ? this : new State(this.ColorUtils, this.IsEnabledMessage, this.FlutterError, this.Messages_gKt, this.ColorUtilsCompanion, this.ToggleMessageCompanion, true, this.IsEnabledMessageCompanion);
        }

        @CheckReturnValue
        final State FlutterError(Substream substream) {
            Collection collectionUnmodifiableCollection;
            Preconditions.checkState(!this.WakelockPlusApiCompanion, "hedging frozen");
            Preconditions.checkState(this.Messages_gKt == null, "already committed");
            if (this.FlutterError == null) {
                collectionUnmodifiableCollection = Collections.singleton(substream);
            } else {
                ArrayList arrayList = new ArrayList(this.FlutterError);
                arrayList.add(substream);
                collectionUnmodifiableCollection = Collections.unmodifiableCollection(arrayList);
            }
            return new State(this.ColorUtils, this.IsEnabledMessage, collectionUnmodifiableCollection, this.Messages_gKt, this.ColorUtilsCompanion, this.ToggleMessageCompanion, this.WakelockPlusApiCompanion, this.IsEnabledMessageCompanion + 1);
        }
    }

    static final class Substream {
        boolean ColorUtils;
        boolean ColorUtilsCompanion;
        ClientStream FlutterError;
        final int IsEnabledMessageCompanion;

        Substream(int i) {
            this.IsEnabledMessageCompanion = i;
        }
    }

    class BufferSizeTracer extends ClientStreamTracer {
        long ColorUtils;
        private final Substream IsEnabledMessage;

        BufferSizeTracer(Substream substream) {
            this.IsEnabledMessage = substream;
        }

        @Override // io.grpc.StreamTracer
        public final void ColorUtils(long j) {
            if (RetriableStream.this.WakelockPlusApiCompanionExternalSyntheticLambda1.Messages_gKt != null) {
                return;
            }
            synchronized (RetriableStream.this.CoroutineDebuggingKt) {
                if (RetriableStream.this.WakelockPlusApiCompanionExternalSyntheticLambda1.Messages_gKt == null && !this.IsEnabledMessage.ColorUtilsCompanion) {
                    long j2 = this.ColorUtils + j;
                    this.ColorUtils = j2;
                    if (j2 <= RetriableStream.this.ICustomTabsServiceDefault) {
                        return;
                    }
                    if (this.ColorUtils <= RetriableStream.this.ICustomTabsCallbackStub) {
                        long jAddAndGet = RetriableStream.this.WakelockPlusApiCompanion.IsEnabledMessageCompanion.addAndGet(this.ColorUtils - RetriableStream.this.ICustomTabsServiceDefault);
                        RetriableStream.this.ICustomTabsServiceDefault = this.ColorUtils;
                        if (jAddAndGet > RetriableStream.this.ColorUtils) {
                            this.IsEnabledMessage.ColorUtils = true;
                        }
                    } else {
                        this.IsEnabledMessage.ColorUtils = true;
                    }
                    Runnable runnableColorUtilsCompanion = this.IsEnabledMessage.ColorUtils ? RetriableStream.this.ColorUtilsCompanion(this.IsEnabledMessage) : null;
                    if (runnableColorUtilsCompanion != null) {
                        runnableColorUtilsCompanion.run();
                    }
                }
            }
        }
    }

    static final class ChannelBufferMeter {
        final AtomicLong IsEnabledMessageCompanion = new AtomicLong();

        ChannelBufferMeter() {
        }
    }

    static final class Throttle {
        final int ColorUtils;
        final int FlutterError;
        final AtomicInteger IsEnabledMessage;
        final int IsEnabledMessageCompanion;

        Throttle(float f, float f2) {
            AtomicInteger atomicInteger = new AtomicInteger();
            this.IsEnabledMessage = atomicInteger;
            this.FlutterError = (int) (f2 * 1000.0f);
            int i = (int) (f * 1000.0f);
            this.IsEnabledMessageCompanion = i;
            this.ColorUtils = i / 2;
            atomicInteger.set(i);
        }

        final boolean ColorUtils() {
            int i;
            int i2;
            do {
                i = this.IsEnabledMessage.get();
                if (i == 0) {
                    return false;
                }
                i2 = i - 1000;
            } while (!this.IsEnabledMessage.compareAndSet(i, Math.max(i2, 0)));
            return i2 > this.ColorUtils;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Throttle)) {
                return false;
            }
            Throttle throttle = (Throttle) obj;
            return this.IsEnabledMessageCompanion == throttle.IsEnabledMessageCompanion && this.FlutterError == throttle.FlutterError;
        }

        public final int hashCode() {
            return Objects.hashCode(Integer.valueOf(this.IsEnabledMessageCompanion), Integer.valueOf(this.FlutterError));
        }
    }

    static final class RetryPlan {
        final long ColorUtilsCompanion;
        final boolean IsEnabledMessageCompanion;

        RetryPlan(boolean z, long j) {
            this.IsEnabledMessageCompanion = z;
            this.ColorUtilsCompanion = j;
        }
    }

    static final class HedgingPlan {
        final boolean ColorUtilsCompanion;

        @Nullable
        final Integer FlutterError;

        public HedgingPlan(boolean z, @Nullable Integer num) {
            this.ColorUtilsCompanion = z;
            this.FlutterError = num;
        }
    }

    static final class FutureCanceller {
        boolean ColorUtilsCompanion;
        final Object IsEnabledMessage;
        Future<?> IsEnabledMessageCompanion;

        FutureCanceller(Object obj) {
            this.IsEnabledMessage = obj;
        }
    }

    static /* synthetic */ void IsEnabledMessage(RetriableStream retriableStream, Substream substream) {
        Runnable runnableColorUtilsCompanion = retriableStream.ColorUtilsCompanion(substream);
        if (runnableColorUtilsCompanion != null) {
            runnableColorUtilsCompanion.run();
        }
    }

    static /* synthetic */ void IsEnabledMessage(RetriableStream retriableStream, Integer num) {
        if (num != null) {
            if (num.intValue() < 0) {
                retriableStream.ToggleMessage();
                return;
            }
            synchronized (retriableStream.CoroutineDebuggingKt) {
                FutureCanceller futureCanceller = retriableStream.IEngagementSignalsCallback;
                if (futureCanceller == null) {
                    return;
                }
                futureCanceller.ColorUtilsCompanion = true;
                Future<?> future = futureCanceller.IsEnabledMessageCompanion;
                FutureCanceller futureCanceller2 = new FutureCanceller(retriableStream.CoroutineDebuggingKt);
                retriableStream.IEngagementSignalsCallback = futureCanceller2;
                if (future != null) {
                    future.cancel(false);
                }
                ScheduledFuture<?> scheduledFutureSchedule = retriableStream.ICustomTabsServiceStub.schedule(new HedgingRunnable(futureCanceller2), num.intValue(), TimeUnit.MILLISECONDS);
                synchronized (futureCanceller2.IsEnabledMessage) {
                    if (!futureCanceller2.ColorUtilsCompanion) {
                        futureCanceller2.IsEnabledMessageCompanion = scheduledFutureSchedule;
                    }
                }
            }
        }
    }
}
