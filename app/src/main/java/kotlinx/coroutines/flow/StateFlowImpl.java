package kotlinx.coroutines.flow;

import androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0;
import io.ktor.http.ContentDisposition;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.AbstractSharedFlow;
import kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot;
import kotlinx.coroutines.flow.internal.FusibleFlow;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;
import kotlinx.coroutines.internal.Symbol;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00042\b\u0012\u0004\u0012\u0002H\u00010\u00052\b\u0012\u0004\u0012\u0002H\u00010\u0006B\r\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u001f\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u001cJ\u001d\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00028\u00002\u0006\u0010 \u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010!J\b\u0010\"\u001a\u00020\u0003H\u0014J\u001d\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030$2\u0006\u0010%\u001a\u00020\u0011H\u0014¢\u0006\u0002\u0010&J\u0019\u0010'\u001a\u00020(2\u0006\u0010\u0012\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010)J&\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00112\u0006\u0010/\u001a\u000200H\u0016J\b\u00101\u001a\u00020(H\u0016J\u0015\u00102\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00028\u0000H\u0016¢\u0006\u0002\u00103J\u001a\u00104\u001a\u00020\u001e2\b\u00105\u001a\u0004\u0018\u00010\b2\u0006\u00106\u001a\u00020\bH\u0002R\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u000bX\u0082\u0004R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u00008V@VX\u0096\u000e¢\u0006\u0012\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u00067"}, d2 = {"Lkotlinx/coroutines/flow/StateFlowImpl;", "T", "Lkotlinx/coroutines/flow/internal/AbstractSharedFlow;", "Lkotlinx/coroutines/flow/StateFlowSlot;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/CancellableFlow;", "Lkotlinx/coroutines/flow/internal/FusibleFlow;", "initialState", "", "(Ljava/lang/Object;)V", "_state", "Lkotlinx/atomicfu/AtomicRef;", "replayCache", "", "getReplayCache", "()Ljava/util/List;", "sequence", "", "value", "getValue$annotations", "()V", "getValue", "()Ljava/lang/Object;", "setValue", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "compareAndSet", "", "expect", "update", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "createSlot", "createSlotArray", "", ContentDisposition.Parameters.Size, "(I)[Lkotlinx/coroutines/flow/StateFlowSlot;", "emit", "", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fuse", "Lkotlinx/coroutines/flow/Flow;", "context", "Lkotlin/coroutines/CoroutineContext;", "capacity", "onBufferOverflow", "Lkotlinx/coroutines/channels/BufferOverflow;", "resetReplayCache", "tryEmit", "(Ljava/lang/Object;)Z", "updateState", "expectedState", "newState", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class StateFlowImpl<T> extends AbstractSharedFlow<StateFlowSlot> implements MutableStateFlow<T>, CancellableFlow<T>, FusibleFlow<T> {
    private static final AtomicReferenceFieldUpdater ColorUtilsCompanion = AtomicReferenceFieldUpdater.newUpdater(StateFlowImpl.class, Object.class, "_state");
    private int FlutterError;

    @Volatile
    private volatile Object _state;

    public StateFlowImpl(Object obj) {
        this._state = obj;
    }

    @Override // kotlinx.coroutines.flow.MutableStateFlow, kotlinx.coroutines.flow.StateFlow
    public final T ColorUtilsCompanion() {
        Symbol symbol = NullSurrogateKt.IsEnabledMessage;
        T t = (T) ColorUtilsCompanion.get(this);
        if (t == symbol) {
            return null;
        }
        return t;
    }

    @Override // kotlinx.coroutines.flow.MutableStateFlow
    public final void ColorUtilsCompanion(T t) {
        if (t == null) {
            t = (T) NullSurrogateKt.IsEnabledMessage;
        }
        IsEnabledMessageCompanion(null, t);
    }

    @Override // kotlinx.coroutines.flow.MutableStateFlow
    public final boolean FlutterError(T t, T t2) {
        if (t == null) {
            t = (T) NullSurrogateKt.IsEnabledMessage;
        }
        if (t2 == null) {
            t2 = (T) NullSurrogateKt.IsEnabledMessage;
        }
        return IsEnabledMessageCompanion(t, t2);
    }

    @Override // kotlinx.coroutines.flow.MutableSharedFlow
    public final void FlutterError() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    /* JADX WARN: Code restructure failed: missing block: B:91:0x00a9, code lost:
    
        if (kotlin.Unit.INSTANCE == r1) goto L82;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0180: MOVE (r15 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]), block:B:83:0x0180 */
    /* JADX WARN: Path cross not found for [B:38:0x00b6, B:40:0x00bc], limit reached: 88 */
    /* JADX WARN: Path cross not found for [B:40:0x00bc, B:38:0x00b6], limit reached: 88 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b1 A[Catch: all -> 0x0074, TryCatch #1 {all -> 0x0074, blocks: (B:14:0x003f, B:34:0x00a9, B:36:0x00b1, B:38:0x00b6, B:48:0x00d7, B:50:0x00ea, B:53:0x00f0, B:54:0x00f5, B:55:0x00f6, B:57:0x00fc, B:59:0x011d, B:62:0x012b, B:63:0x0130, B:64:0x0131, B:66:0x013f, B:68:0x0145, B:71:0x0154, B:72:0x0159, B:73:0x015a, B:74:0x0167, B:76:0x0171, B:77:0x0174, B:80:0x017b, B:40:0x00bc, B:44:0x00c3, B:19:0x005d, B:22:0x0070, B:33:0x0098), top: B:90:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b6 A[Catch: all -> 0x0074, TryCatch #1 {all -> 0x0074, blocks: (B:14:0x003f, B:34:0x00a9, B:36:0x00b1, B:38:0x00b6, B:48:0x00d7, B:50:0x00ea, B:53:0x00f0, B:54:0x00f5, B:55:0x00f6, B:57:0x00fc, B:59:0x011d, B:62:0x012b, B:63:0x0130, B:64:0x0131, B:66:0x013f, B:68:0x0145, B:71:0x0154, B:72:0x0159, B:73:0x015a, B:74:0x0167, B:76:0x0171, B:77:0x0174, B:80:0x017b, B:40:0x00bc, B:44:0x00c3, B:19:0x005d, B:22:0x0070, B:33:0x0098), top: B:90:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ea A[Catch: all -> 0x0074, TryCatch #1 {all -> 0x0074, blocks: (B:14:0x003f, B:34:0x00a9, B:36:0x00b1, B:38:0x00b6, B:48:0x00d7, B:50:0x00ea, B:53:0x00f0, B:54:0x00f5, B:55:0x00f6, B:57:0x00fc, B:59:0x011d, B:62:0x012b, B:63:0x0130, B:64:0x0131, B:66:0x013f, B:68:0x0145, B:71:0x0154, B:72:0x0159, B:73:0x015a, B:74:0x0167, B:76:0x0171, B:77:0x0174, B:80:0x017b, B:40:0x00bc, B:44:0x00c3, B:19:0x005d, B:22:0x0070, B:33:0x0098), top: B:90:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fc A[Catch: all -> 0x0074, TryCatch #1 {all -> 0x0074, blocks: (B:14:0x003f, B:34:0x00a9, B:36:0x00b1, B:38:0x00b6, B:48:0x00d7, B:50:0x00ea, B:53:0x00f0, B:54:0x00f5, B:55:0x00f6, B:57:0x00fc, B:59:0x011d, B:62:0x012b, B:63:0x0130, B:64:0x0131, B:66:0x013f, B:68:0x0145, B:71:0x0154, B:72:0x0159, B:73:0x015a, B:74:0x0167, B:76:0x0171, B:77:0x0174, B:80:0x017b, B:40:0x00bc, B:44:0x00c3, B:19:0x005d, B:22:0x0070, B:33:0x0098), top: B:90:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x00fa -> B:34:0x00a9). Please report as a decompilation issue!!! */
    @Override // kotlinx.coroutines.flow.SharedFlow, kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object collect(kotlinx.coroutines.flow.FlowCollector<? super T> r14, kotlin.coroutines.Continuation<?> r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 394
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.StateFlowImpl.collect(kotlinx.coroutines.flow.FlowCollector, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlinx.coroutines.flow.internal.FusibleFlow
    public final Flow<T> ColorUtilsCompanion(CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        return StateFlowKt.IsEnabledMessage(this, coroutineContext, i, bufferOverflow);
    }

    private final boolean IsEnabledMessageCompanion(Object obj, Object obj2) {
        int i;
        StateFlowSlot[] stateFlowSlotArrWakelockPlusApi;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ColorUtilsCompanion;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !Intrinsics.areEqual(obj3, obj)) {
                return false;
            }
            if (Intrinsics.areEqual(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i2 = this.FlutterError;
            if ((i2 & 1) != 0) {
                this.FlutterError = i2 + 2;
                return true;
            }
            int i3 = i2 + 1;
            this.FlutterError = i3;
            StateFlowSlot[] stateFlowSlotArrWakelockPlusApi2 = WakelockPlusApi();
            Unit unit = Unit.INSTANCE;
            while (true) {
                StateFlowSlot[] stateFlowSlotArr = stateFlowSlotArrWakelockPlusApi2;
                if (stateFlowSlotArr != null) {
                    for (StateFlowSlot stateFlowSlot : stateFlowSlotArr) {
                        if (stateFlowSlot != null) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = StateFlowSlot.ColorUtilsCompanion;
                            while (true) {
                                Object obj4 = atomicReferenceFieldUpdater2.get(stateFlowSlot);
                                if (obj4 == null || obj4 == StateFlowKt.IsEnabledMessageCompanion) {
                                    break;
                                }
                                if (obj4 == StateFlowKt.FlutterError) {
                                    if (AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(StateFlowSlot.ColorUtilsCompanion, stateFlowSlot, obj4, StateFlowKt.IsEnabledMessageCompanion)) {
                                        break;
                                    }
                                } else if (AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(StateFlowSlot.ColorUtilsCompanion, stateFlowSlot, obj4, StateFlowKt.FlutterError)) {
                                    Result.Companion companion = Result.INSTANCE;
                                    ((CancellableContinuationImpl) obj4).resumeWith(Result.m1872constructorimpl(Unit.INSTANCE));
                                    break;
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i = this.FlutterError;
                    if (i == i3) {
                        this.FlutterError = i3 + 1;
                        return true;
                    }
                    stateFlowSlotArrWakelockPlusApi = WakelockPlusApi();
                    Unit unit2 = Unit.INSTANCE;
                }
                stateFlowSlotArrWakelockPlusApi2 = stateFlowSlotArrWakelockPlusApi;
                i3 = i;
            }
        }
    }

    @Override // kotlinx.coroutines.flow.internal.AbstractSharedFlow
    public final /* synthetic */ AbstractSharedFlowSlot ColorUtils() {
        return new StateFlowSlot();
    }

    @Override // kotlinx.coroutines.flow.internal.AbstractSharedFlow
    public final /* bridge */ /* synthetic */ AbstractSharedFlowSlot[] IsEnabledMessageCompanion() {
        return new StateFlowSlot[2];
    }

    @Override // kotlinx.coroutines.flow.MutableSharedFlow, kotlinx.coroutines.flow.FlowCollector
    public final Object emit(T t, Continuation<? super Unit> continuation) {
        if (t == null) {
            t = (T) NullSurrogateKt.IsEnabledMessage;
        }
        IsEnabledMessageCompanion(null, t);
        return Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.flow.MutableSharedFlow
    public final boolean FlutterError(T t) {
        if (t == null) {
            t = (T) NullSurrogateKt.IsEnabledMessage;
        }
        IsEnabledMessageCompanion(null, t);
        return true;
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.StateFlowImpl$collect$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(ColorUtils = "collect", ColorUtilsCompanion = "StateFlow.kt", FlutterError = "kotlinx.coroutines.flow.StateFlowImpl", IsEnabledMessage = {0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, IsEnabledMessageCompanion = {384, 396, 401}, ToggleMessage = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4"}, ToggleMessageCompanion = {"this", "collector", "slot", "this", "collector", "slot", "collectorJob", "newState", "this", "collector", "slot", "collectorJob", "oldState"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object ColorUtils;
        Object ColorUtilsCompanion;
        Object FlutterError;
        Object IsEnabledMessage;
        Object IsEnabledMessageCompanion;
        int Messages_gKt;
        final /* synthetic */ StateFlowImpl<T> WakelockPlusApi;
        /* synthetic */ Object WakelockPlusApiCompanion;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.WakelockPlusApiCompanion = obj;
            this.Messages_gKt |= Integer.MIN_VALUE;
            return this.WakelockPlusApi.collect(null, this);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(StateFlowImpl<T> stateFlowImpl, Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
            this.WakelockPlusApi = stateFlowImpl;
        }
    }
}
