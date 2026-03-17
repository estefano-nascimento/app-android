package kotlinx.coroutines.rx2;

import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.Volatile;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.rx2.DispatcherScheduler;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000b\u001a\u00020\fH\u0016J$\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0010j\u0002`\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\t\u0010\t\u001a\u00020\nX\u0082\u0004¨\u0006\u001b"}, d2 = {"Lkotlinx/coroutines/rx2/DispatcherScheduler;", "Lio/reactivex/Scheduler;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "(Lkotlinx/coroutines/CoroutineDispatcher;)V", "schedulerJob", "Lkotlinx/coroutines/CompletableJob;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "workerCounter", "Lkotlinx/atomicfu/AtomicLong;", "createWorker", "Lio/reactivex/Scheduler$Worker;", "scheduleDirect", "Lio/reactivex/disposables/Disposable;", "block", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "delay", "", "unit", "Ljava/util/concurrent/TimeUnit;", "shutdown", "", "toString", "", "DispatcherWorker", "kotlinx-coroutines-rx2"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class DispatcherScheduler extends Scheduler {
    private static final AtomicLongFieldUpdater IsEnabledMessage = AtomicLongFieldUpdater.newUpdater(DispatcherScheduler.class, "workerCounter");
    private final CoroutineScope ColorUtils;
    public final CoroutineDispatcher ColorUtilsCompanion;
    private final CompletableJob IsEnabledMessageCompanion;

    @Volatile
    private volatile long workerCounter;

    @Override // io.reactivex.Scheduler
    public final Disposable scheduleDirect(Runnable block, long delay, TimeUnit unit) {
        return RxSchedulerKt.IsEnabledMessage(this.ColorUtils, block, unit.toMillis(delay), new Function1<Function1<? super Continuation<? super Unit>, ? extends Object>, Runnable>() { // from class: kotlinx.coroutines.rx2.DispatcherScheduler.scheduleDirect.1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public final Runnable invoke(final Function1<? super Continuation<? super Unit>, ? extends Object> function1) {
                final DispatcherScheduler dispatcherScheduler = DispatcherScheduler.this;
                return new Runnable() { // from class: kotlinx.coroutines.rx2.DispatcherScheduler$scheduleDirect$1$invoke$$inlined$Runnable$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(dispatcherScheduler.ColorUtils, null, null, new DispatcherScheduler$scheduleDirect$1$1$1(function1, null), 3, null);
                    }
                };
            }

            {
                super(1);
            }
        });
    }

    @Override // io.reactivex.Scheduler
    public final Scheduler.Worker createWorker() {
        return new DispatcherWorker(IsEnabledMessage.getAndIncrement(this), this.ColorUtilsCompanion, this.IsEnabledMessageCompanion);
    }

    @Override // io.reactivex.Scheduler
    public final void shutdown() {
        this.IsEnabledMessageCompanion.cancel((CancellationException) null);
    }

    @Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0014\u001a\u00020\u00132\n\u0010\u0003\u001a\u00060\u0010j\u0002`\u00112\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R3\u0010\u001f\u001a\u001e\u0012\u001a\u0012\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001a0\u00198\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\"\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010&R\u0014\u0010\u001d\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010(\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lkotlinx/coroutines/rx2/DispatcherScheduler$DispatcherWorker;", "Lio/reactivex/Scheduler$Worker;", "", "p0", "Lkotlinx/coroutines/CoroutineDispatcher;", "p1", "Lkotlinx/coroutines/Job;", "p2", "<init>", "(JLkotlinx/coroutines/CoroutineDispatcher;Lkotlinx/coroutines/Job;)V", "", "dispose", "()V", "", "isDisposed", "()Z", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/ColorUtils;", "Ljava/util/concurrent/TimeUnit;", "Lio/reactivex/disposables/Disposable;", "schedule", "(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lio/reactivex/disposables/Disposable;", "", "toString", "()Ljava/lang/String;", "Lkotlinx/coroutines/channels/Channel;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "IsEnabledMessageCompanion", "Lkotlinx/coroutines/channels/Channel;", "ColorUtils", "J", "IsEnabledMessage", "ColorUtilsCompanion", "Lkotlinx/coroutines/CoroutineDispatcher;", "FlutterError", "Lkotlinx/coroutines/CompletableJob;", "Lkotlinx/coroutines/CompletableJob;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class DispatcherWorker extends Scheduler.Worker {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final long IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final CoroutineDispatcher FlutterError;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final CompletableJob ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final CoroutineScope IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final Channel<Function1<Continuation<? super Unit>, Object>> ColorUtils;

        public DispatcherWorker(long j, CoroutineDispatcher coroutineDispatcher, Job job) {
            this.IsEnabledMessage = j;
            this.FlutterError = coroutineDispatcher;
            CompletableJob completableJobIsEnabledMessageCompanion = SupervisorKt.IsEnabledMessageCompanion(job);
            this.ColorUtilsCompanion = completableJobIsEnabledMessageCompanion;
            CoroutineScope coroutineScopeIsEnabledMessage = CoroutineScopeKt.IsEnabledMessage(completableJobIsEnabledMessageCompanion.plus(coroutineDispatcher));
            this.IsEnabledMessageCompanion = coroutineScopeIsEnabledMessage;
            this.ColorUtils = ChannelKt.ColorUtilsCompanion(Integer.MAX_VALUE, null, 6);
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScopeIsEnabledMessage, null, null, new AnonymousClass1(null), 3, null);
        }

        /* JADX INFO: renamed from: kotlinx.coroutines.rx2.DispatcherScheduler$DispatcherWorker$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "RxScheduler.kt", FlutterError = "kotlinx.coroutines.rx2.DispatcherScheduler$DispatcherWorker$1", IsEnabledMessage = {0, 1}, IsEnabledMessageCompanion = {PsExtractor.PRIVATE_STREAM_1, 82}, ToggleMessage = {"L$0", "L$0"}, ToggleMessageCompanion = {"$this$consume$iv$iv", "$this$consume$iv$iv"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int ColorUtilsCompanion;
            Object IsEnabledMessage;
            Object IsEnabledMessageCompanion;

            /* JADX WARN: Removed duplicated region for block: B:21:0x0053 A[Catch: all -> 0x006f, TryCatch #1 {all -> 0x006f, blocks: (B:7:0x0016, B:16:0x003e, B:19:0x004b, B:21:0x0053, B:24:0x0066, B:12:0x002a, B:15:0x003a), top: B:34:0x0008 }] */
            /* JADX WARN: Removed duplicated region for block: B:24:0x0066 A[Catch: all -> 0x006f, TRY_LEAVE, TryCatch #1 {all -> 0x006f, blocks: (B:7:0x0016, B:16:0x003e, B:19:0x004b, B:21:0x0053, B:24:0x0066, B:12:0x002a, B:15:0x003a), top: B:34:0x0008 }] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0063 -> B:16:0x003e). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                /*
                    r5 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r5.ColorUtilsCompanion
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L2e
                    if (r1 == r3) goto L22
                    if (r1 != r2) goto L1a
                    java.lang.Object r1 = r5.IsEnabledMessageCompanion
                    kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
                    java.lang.Object r4 = r5.IsEnabledMessage
                    kotlinx.coroutines.channels.ReceiveChannel r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4
                    kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L6f
                    goto L3e
                L1a:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r0)
                    throw r6
                L22:
                    java.lang.Object r1 = r5.IsEnabledMessageCompanion
                    kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
                    java.lang.Object r4 = r5.IsEnabledMessage
                    kotlinx.coroutines.channels.ReceiveChannel r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4
                    kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L6f
                    goto L4b
                L2e:
                    kotlin.ResultKt.throwOnFailure(r6)
                    kotlinx.coroutines.rx2.DispatcherScheduler$DispatcherWorker r6 = kotlinx.coroutines.rx2.DispatcherScheduler.DispatcherWorker.this
                    kotlinx.coroutines.channels.Channel r6 = kotlinx.coroutines.rx2.DispatcherScheduler.DispatcherWorker.FlutterError(r6)
                    r4 = r6
                    kotlinx.coroutines.channels.ReceiveChannel r4 = (kotlinx.coroutines.channels.ReceiveChannel) r4
                    kotlinx.coroutines.channels.ChannelIterator r1 = r4.WakelockPlusApiCompanionExternalSyntheticLambda1()     // Catch: java.lang.Throwable -> L6f
                L3e:
                    r5.IsEnabledMessage = r4     // Catch: java.lang.Throwable -> L6f
                    r5.IsEnabledMessageCompanion = r1     // Catch: java.lang.Throwable -> L6f
                    r5.ColorUtilsCompanion = r3     // Catch: java.lang.Throwable -> L6f
                    java.lang.Object r6 = r1.ColorUtils(r5)     // Catch: java.lang.Throwable -> L6f
                    if (r6 != r0) goto L4b
                    return r0
                L4b:
                    java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch: java.lang.Throwable -> L6f
                    boolean r6 = r6.booleanValue()     // Catch: java.lang.Throwable -> L6f
                    if (r6 == 0) goto L66
                    java.lang.Object r6 = r1.IsEnabledMessage()     // Catch: java.lang.Throwable -> L6f
                    kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6     // Catch: java.lang.Throwable -> L6f
                    r5.IsEnabledMessage = r4     // Catch: java.lang.Throwable -> L6f
                    r5.IsEnabledMessageCompanion = r1     // Catch: java.lang.Throwable -> L6f
                    r5.ColorUtilsCompanion = r2     // Catch: java.lang.Throwable -> L6f
                    java.lang.Object r6 = r6.invoke(r5)     // Catch: java.lang.Throwable -> L6f
                    if (r6 != r0) goto L3e
                    return r0
                L66:
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L6f
                    r6 = 0
                    kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r4, r6)
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                    return r6
                L6f:
                    r6 = move-exception
                    throw r6     // Catch: java.lang.Throwable -> L71
                L71:
                    r0 = move-exception
                    kotlinx.coroutines.channels.ChannelsKt.ColorUtils(r4, r6)
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.rx2.DispatcherScheduler.DispatcherWorker.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return DispatcherWorker.this.new AnonymousClass1(continuation);
            }

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }
        }

        @Override // io.reactivex.Scheduler.Worker
        public final Disposable schedule(Runnable p0, long p1, TimeUnit p2) {
            return RxSchedulerKt.IsEnabledMessage(this.IsEnabledMessageCompanion, p0, p2.toMillis(p1), new Function1<Function1<? super Continuation<? super Unit>, ? extends Object>, Runnable>() { // from class: kotlinx.coroutines.rx2.DispatcherScheduler$DispatcherWorker$schedule$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
                public final Runnable invoke(final Function1<? super Continuation<? super Unit>, ? extends Object> function1) {
                    final DispatcherScheduler.DispatcherWorker dispatcherWorker = this.IsEnabledMessage;
                    return new Runnable() { // from class: kotlinx.coroutines.rx2.DispatcherScheduler$DispatcherWorker$schedule$1$invoke$$inlined$Runnable$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            dispatcherWorker.ColorUtils.ColorUtilsCompanion(function1);
                        }
                    };
                }

                {
                    super(1);
                }
            });
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return !CoroutineScopeKt.FlutterError(this.IsEnabledMessageCompanion);
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtils.ColorUtilsCompanion((Throwable) null);
            this.ColorUtilsCompanion.cancel((CancellationException) null);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.FlutterError);
            sb.append(" (worker ");
            sb.append(this.IsEnabledMessage);
            sb.append(", ");
            sb.append(isDisposed() ? "disposed" : AppMeasurementSdk.ConditionalUserProperty.ACTIVE);
            sb.append(')');
            return sb.toString();
        }
    }

    public final String toString() {
        return this.ColorUtilsCompanion.toString();
    }
}
