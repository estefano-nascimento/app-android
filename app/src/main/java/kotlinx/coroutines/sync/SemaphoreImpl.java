package kotlinx.coroutines.sync;

import androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.common.util.concurrent.Striped$SmallLazyStriped$$ExternalSyntheticBackportWithForwarding0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.Volatile;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.internal.ConcurrentLinkedListKt;
import kotlinx.coroutines.internal.ConcurrentLinkedListNode;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.SegmentOrClosed;
import kotlinx.coroutines.selects.SelectInstance;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0010\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\u0016\u001a\u00020\u0014H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0017Jb\u0010\u0016\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u00182\u0006\u0010\u0019\u001a\u0002H\u00182!\u0010\u001a\u001a\u001d\u0012\u0013\u0012\u0011H\u0018¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001d0\u00122!\u0010\u001e\u001a\u001d\u0012\u0013\u0012\u0011H\u0018¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00140\u0012H\u0083\b¢\u0006\u0002\u0010\u001fJ\u0016\u0010\u0016\u001a\u00020\u00142\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140 H\u0005J\u0011\u0010!\u001a\u00020\u0014H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0017J\u0010\u0010\"\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020#H\u0002J\b\u0010$\u001a\u00020\u0014H\u0002J\b\u0010%\u001a\u00020\u0003H\u0002J\u001e\u0010&\u001a\u00020\u00142\n\u0010'\u001a\u0006\u0012\u0002\b\u00030(2\b\u0010)\u001a\u0004\u0018\u00010*H\u0004J\b\u0010+\u001a\u00020\u0014H\u0016J\b\u0010,\u001a\u00020\u001dH\u0016J\b\u0010-\u001a\u00020\u001dH\u0002J\f\u0010.\u001a\u00020\u001d*\u00020*H\u0002R\t\u0010\u0006\u001a\u00020\u0007X\u0082\u0004R\u0014\u0010\b\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\t\u0010\u000b\u001a\u00020\fX\u0082\u0004R\t\u0010\r\u001a\u00020\fX\u0082\u0004R\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006/"}, d2 = {"Lkotlinx/coroutines/sync/SemaphoreImpl;", "Lkotlinx/coroutines/sync/Semaphore;", "permits", "", "acquiredPermits", "(II)V", "_availablePermits", "Lkotlinx/atomicfu/AtomicInt;", "availablePermits", "getAvailablePermits", "()I", "deqIdx", "Lkotlinx/atomicfu/AtomicLong;", "enqIdx", TtmlNode.TAG_HEAD, "Lkotlinx/atomicfu/AtomicRef;", "Lkotlinx/coroutines/sync/SemaphoreSegment;", "onCancellationRelease", "Lkotlin/Function1;", "", "", "tail", "acquire", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "W", "waiter", "suspend", "Lkotlin/ParameterName;", "name", "", "onAcquired", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lkotlinx/coroutines/CancellableContinuation;", "acquireSlowPath", "addAcquireToQueue", "Lkotlinx/coroutines/Waiter;", "coerceAvailablePermitsAtMaximum", "decPermits", "onAcquireRegFunction", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "ignoredParam", "", "release", "tryAcquire", "tryResumeNextFromQueue", "tryResumeAcquire", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class SemaphoreImpl implements Semaphore {
    private final int WakelockPlusApi;
    private final Function1<Throwable, Unit> WakelockPlusApiCompanion;

    @Volatile
    private volatile int _availablePermits;

    @Volatile
    private volatile long deqIdx;

    @Volatile
    private volatile long enqIdx;

    @Volatile
    private volatile Object head;

    @Volatile
    private volatile Object tail;
    private static final AtomicReferenceFieldUpdater ColorUtilsCompanion = AtomicReferenceFieldUpdater.newUpdater(SemaphoreImpl.class, Object.class, TtmlNode.TAG_HEAD);
    private static final AtomicLongFieldUpdater IsEnabledMessage = AtomicLongFieldUpdater.newUpdater(SemaphoreImpl.class, "deqIdx");
    private static final AtomicReferenceFieldUpdater ColorUtils = AtomicReferenceFieldUpdater.newUpdater(SemaphoreImpl.class, Object.class, "tail");
    private static final AtomicLongFieldUpdater IsEnabledMessageCompanion = AtomicLongFieldUpdater.newUpdater(SemaphoreImpl.class, "enqIdx");
    private static final AtomicIntegerFieldUpdater FlutterError = AtomicIntegerFieldUpdater.newUpdater(SemaphoreImpl.class, "_availablePermits");

    public SemaphoreImpl(int i, int i2) {
        this.WakelockPlusApi = i;
        if (i <= 0) {
            StringBuilder sb = new StringBuilder("Semaphore should have at least 1 permit, but had ");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (i2 < 0 || i2 > i) {
            StringBuilder sb2 = new StringBuilder("The number of acquired permits should be in 0..");
            sb2.append(i);
            throw new IllegalArgumentException(sb2.toString().toString());
        }
        SemaphoreSegment semaphoreSegment = new SemaphoreSegment(0L, null, 2);
        this.head = semaphoreSegment;
        this.tail = semaphoreSegment;
        this._availablePermits = i - i2;
        this.WakelockPlusApiCompanion = new Function1<Throwable, Unit>() { // from class: kotlinx.coroutines.sync.SemaphoreImpl$onCancellationRelease$1
            public final void ColorUtilsCompanion(Throwable th) {
                this.ColorUtils.ColorUtils();
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Throwable th) {
                ColorUtilsCompanion(th);
                return Unit.INSTANCE;
            }

            {
                super(1);
            }
        };
    }

    public final int IsEnabledMessage() {
        return Math.max(FlutterError.get(this), 0);
    }

    public final boolean IsEnabledMessageCompanion() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        int i2;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = FlutterError;
            int i3 = atomicIntegerFieldUpdater2.get(this);
            if (i3 > this.WakelockPlusApi) {
                do {
                    atomicIntegerFieldUpdater = FlutterError;
                    i = atomicIntegerFieldUpdater.get(this);
                    i2 = this.WakelockPlusApi;
                    if (i > i2) {
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i2));
            } else {
                if (i3 <= 0) {
                    return false;
                }
                if (atomicIntegerFieldUpdater2.compareAndSet(this, i3, i3 - 1)) {
                    return true;
                }
            }
        }
    }

    @Override // kotlinx.coroutines.sync.Semaphore
    public final void ColorUtils() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        int i2;
        Object objColorUtils;
        boolean zColorUtilsCompanion;
        while (true) {
            int andIncrement = FlutterError.getAndIncrement(this);
            if (andIncrement >= this.WakelockPlusApi) {
                do {
                    atomicIntegerFieldUpdater = FlutterError;
                    i = atomicIntegerFieldUpdater.get(this);
                    i2 = this.WakelockPlusApi;
                    if (i <= i2) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i2));
                StringBuilder sb = new StringBuilder("The number of released permits cannot be greater than ");
                sb.append(this.WakelockPlusApi);
                throw new IllegalStateException(sb.toString().toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ColorUtilsCompanion;
            SemaphoreSegment semaphoreSegment = (SemaphoreSegment) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = IsEnabledMessage.getAndIncrement(this);
            long j = andIncrement2 / ((long) SemaphoreKt.IsEnabledMessage);
            SemaphoreImpl$tryResumeNextFromQueue$createNewSegment$1 semaphoreImpl$tryResumeNextFromQueue$createNewSegment$1 = SemaphoreImpl$tryResumeNextFromQueue$createNewSegment$1.FlutterError;
            while (true) {
                objColorUtils = ConcurrentLinkedListKt.ColorUtils(semaphoreSegment, j, semaphoreImpl$tryResumeNextFromQueue$createNewSegment$1);
                if (SegmentOrClosed.ColorUtilsCompanion(objColorUtils)) {
                    break;
                }
                Segment segmentIsEnabledMessageCompanion = SegmentOrClosed.IsEnabledMessageCompanion(objColorUtils);
                while (true) {
                    Segment segment = (Segment) atomicReferenceFieldUpdater.get(this);
                    if (segment.Messages_gKt >= segmentIsEnabledMessageCompanion.Messages_gKt) {
                        break;
                    }
                    if (segmentIsEnabledMessageCompanion.ColorUtilsCompanion()) {
                        if (AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(atomicReferenceFieldUpdater, this, segment, segmentIsEnabledMessageCompanion)) {
                            if (Segment.ColorUtils.addAndGet(segment, -65536) == segment.IsEnabledMessage() && !segment.IsEnabledMessageCompanion()) {
                                segment.FlutterError();
                            }
                        } else if (Segment.ColorUtils.addAndGet(segmentIsEnabledMessageCompanion, -65536) == segmentIsEnabledMessageCompanion.IsEnabledMessage() && !segmentIsEnabledMessageCompanion.IsEnabledMessageCompanion()) {
                            segmentIsEnabledMessageCompanion.FlutterError();
                        }
                    }
                }
            }
            SemaphoreSegment semaphoreSegment2 = (SemaphoreSegment) SegmentOrClosed.IsEnabledMessageCompanion(objColorUtils);
            ConcurrentLinkedListNode.IsEnabledMessage.lazySet(semaphoreSegment2, null);
            if (semaphoreSegment2.Messages_gKt <= j) {
                int i3 = (int) (andIncrement2 % ((long) SemaphoreKt.IsEnabledMessage));
                Object andSet = semaphoreSegment2.IsEnabledMessageCompanion.getAndSet(i3, SemaphoreKt.ColorUtilsCompanion);
                if (andSet == null) {
                    int i4 = SemaphoreKt.IsEnabledMessageCompanion;
                    for (int i5 = 0; i5 < i4; i5++) {
                        if (semaphoreSegment2.IsEnabledMessageCompanion.get(i3) == SemaphoreKt.WakelockPlusApiCompanion) {
                            return;
                        }
                    }
                    zColorUtilsCompanion = !Striped$SmallLazyStriped$$ExternalSyntheticBackportWithForwarding0.m(semaphoreSegment2.IsEnabledMessageCompanion, i3, SemaphoreKt.ColorUtilsCompanion, SemaphoreKt.FlutterError);
                } else if (andSet == SemaphoreKt.ColorUtils) {
                    continue;
                } else if (andSet instanceof CancellableContinuation) {
                    Intrinsics.checkNotNull(andSet, "");
                    CancellableContinuation cancellableContinuation = (CancellableContinuation) andSet;
                    Object objIsEnabledMessageCompanion = cancellableContinuation.IsEnabledMessageCompanion(Unit.INSTANCE, null, this.WakelockPlusApiCompanion);
                    if (objIsEnabledMessageCompanion != null) {
                        cancellableContinuation.IsEnabledMessage(objIsEnabledMessageCompanion);
                        return;
                    }
                } else if (andSet instanceof SelectInstance) {
                    zColorUtilsCompanion = ((SelectInstance) andSet).ColorUtilsCompanion(this, Unit.INSTANCE);
                } else {
                    StringBuilder sb2 = new StringBuilder("unexpected: ");
                    sb2.append(andSet);
                    throw new IllegalStateException(sb2.toString().toString());
                }
                if (zColorUtilsCompanion) {
                    return;
                }
            }
        }
    }

    private final boolean IsEnabledMessage(Waiter waiter) {
        Object objColorUtils;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ColorUtils;
        SemaphoreSegment semaphoreSegment = (SemaphoreSegment) atomicReferenceFieldUpdater.get(this);
        long andIncrement = IsEnabledMessageCompanion.getAndIncrement(this);
        SemaphoreImpl$addAcquireToQueue$createNewSegment$1 semaphoreImpl$addAcquireToQueue$createNewSegment$1 = SemaphoreImpl$addAcquireToQueue$createNewSegment$1.IsEnabledMessage;
        long j = andIncrement / ((long) SemaphoreKt.IsEnabledMessage);
        loop0: while (true) {
            objColorUtils = ConcurrentLinkedListKt.ColorUtils(semaphoreSegment, j, semaphoreImpl$addAcquireToQueue$createNewSegment$1);
            if (SegmentOrClosed.ColorUtilsCompanion(objColorUtils)) {
                break;
            }
            Segment segmentIsEnabledMessageCompanion = SegmentOrClosed.IsEnabledMessageCompanion(objColorUtils);
            while (true) {
                Segment segment = (Segment) atomicReferenceFieldUpdater.get(this);
                if (segment.Messages_gKt >= segmentIsEnabledMessageCompanion.Messages_gKt) {
                    break loop0;
                }
                if (segmentIsEnabledMessageCompanion.ColorUtilsCompanion()) {
                    if (AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(atomicReferenceFieldUpdater, this, segment, segmentIsEnabledMessageCompanion)) {
                        if (Segment.ColorUtils.addAndGet(segment, -65536) == segment.IsEnabledMessage() && !segment.IsEnabledMessageCompanion()) {
                            segment.FlutterError();
                        }
                    } else if (Segment.ColorUtils.addAndGet(segmentIsEnabledMessageCompanion, -65536) == segmentIsEnabledMessageCompanion.IsEnabledMessage() && !segmentIsEnabledMessageCompanion.IsEnabledMessageCompanion()) {
                        segmentIsEnabledMessageCompanion.FlutterError();
                    }
                }
            }
        }
        SemaphoreSegment semaphoreSegment2 = (SemaphoreSegment) SegmentOrClosed.IsEnabledMessageCompanion(objColorUtils);
        int i = (int) (andIncrement % ((long) SemaphoreKt.IsEnabledMessage));
        if (Striped$SmallLazyStriped$$ExternalSyntheticBackportWithForwarding0.m(semaphoreSegment2.IsEnabledMessageCompanion, i, null, waiter)) {
            waiter.IsEnabledMessageCompanion(semaphoreSegment2, i);
            return true;
        }
        if (Striped$SmallLazyStriped$$ExternalSyntheticBackportWithForwarding0.m(semaphoreSegment2.IsEnabledMessageCompanion, i, SemaphoreKt.ColorUtilsCompanion, SemaphoreKt.WakelockPlusApiCompanion)) {
            if (waiter instanceof CancellableContinuation) {
                Intrinsics.checkNotNull(waiter, "");
                ((CancellableContinuation) waiter).FlutterError(Unit.INSTANCE, this.WakelockPlusApiCompanion);
            } else if (waiter instanceof SelectInstance) {
                ((SelectInstance) waiter).IsEnabledMessage(Unit.INSTANCE);
            } else {
                StringBuilder sb = new StringBuilder("unexpected: ");
                sb.append(waiter);
                throw new IllegalStateException(sb.toString().toString());
            }
            return true;
        }
        if (!DebugKt.IsEnabledMessage() || semaphoreSegment2.IsEnabledMessageCompanion.get(i) == SemaphoreKt.FlutterError) {
            return false;
        }
        throw new AssertionError();
    }

    private final Object ColorUtils(Continuation<? super Unit> continuation) {
        CancellableContinuationImpl cancellableContinuationImplColorUtils = CancellableContinuationKt.ColorUtils(IntrinsicsKt.intercepted(continuation));
        try {
            if (!IsEnabledMessage(cancellableContinuationImplColorUtils)) {
                FlutterError((CancellableContinuation<? super Unit>) cancellableContinuationImplColorUtils);
            }
            Object objToggleMessageCompanion = cancellableContinuationImplColorUtils.ToggleMessageCompanion();
            if (objToggleMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objToggleMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objToggleMessageCompanion : Unit.INSTANCE;
        } catch (Throwable th) {
            cancellableContinuationImplColorUtils.ToggleMessage();
            throw th;
        }
    }

    protected final void FlutterError(CancellableContinuation<? super Unit> cancellableContinuation) {
        while (true) {
            int andDecrement = FlutterError.getAndDecrement(this);
            if (andDecrement <= this.WakelockPlusApi) {
                if (andDecrement <= 0) {
                    Intrinsics.checkNotNull(cancellableContinuation, "");
                    if (IsEnabledMessage((Waiter) cancellableContinuation)) {
                        return;
                    }
                } else {
                    cancellableContinuation.FlutterError(Unit.INSTANCE, this.WakelockPlusApiCompanion);
                    return;
                }
            }
        }
    }

    protected final void ColorUtilsCompanion(SelectInstance<?> selectInstance) {
        while (true) {
            int andDecrement = FlutterError.getAndDecrement(this);
            if (andDecrement <= this.WakelockPlusApi) {
                if (andDecrement <= 0) {
                    Intrinsics.checkNotNull(selectInstance, "");
                    if (IsEnabledMessage((Waiter) selectInstance)) {
                        return;
                    }
                } else {
                    selectInstance.IsEnabledMessage(Unit.INSTANCE);
                    return;
                }
            }
        }
    }

    @Override // kotlinx.coroutines.sync.Semaphore
    public final Object FlutterError(Continuation<? super Unit> continuation) {
        int andDecrement;
        Object objColorUtils;
        do {
            andDecrement = FlutterError.getAndDecrement(this);
        } while (andDecrement > this.WakelockPlusApi);
        return (andDecrement > 0 || (objColorUtils = ColorUtils(continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objColorUtils;
    }
}
