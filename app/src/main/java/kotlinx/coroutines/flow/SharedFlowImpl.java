package kotlinx.coroutines.flow;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.AbstractSharedFlow;
import kotlinx.coroutines.flow.internal.AbstractSharedFlowKt;
import kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot;
import kotlinx.coroutines.flow.internal.FusibleFlow;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000f\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00000\u00042\b\u0012\u0004\u0012\u00028\u00000\u00052\b\u0012\u0004\u0012\u00028\u00000\u0006:\u00016B\u001f\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0011J!\u0010\u0014\u001a\u00020\u00132\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0011J\u001b\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00028\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ3\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001e0\u001d2\u0014\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001e0\u001dH\u0002¢\u0006\u0004\b\u000f\u0010\u001fJ-\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000!2\u0006\u0010\b\u001a\u00020 2\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\"J9\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u001d2\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u001d2\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010#J\u000f\u0010$\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010\u0011J\u0017\u0010$\u001a\u00020%2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b$\u0010&J\u0017\u0010\u000f\u001a\u00020%2\u0006\u0010\b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000f\u0010&J\u0017\u0010\u0019\u001a\u00020%2\u0006\u0010\b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0019\u0010&J\u0017\u0010\u0019\u001a\u00020'2\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0019\u0010(J\u0019\u0010)\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b)\u0010*J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020'2\u0006\u0010\t\u001a\u00020'2\u0006\u0010\u000b\u001a\u00020'2\u0006\u0010+\u001a\u00020'H\u0002¢\u0006\u0004\b\u000f\u0010,J%\u0010\u0019\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001e0\u001d2\u0006\u0010\b\u001a\u00020'H\u0000¢\u0006\u0004\b\u0019\u0010-R \u0010\u001b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010.R\u0014\u0010)\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010/R\u0016\u0010\u000f\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010/R\u0014\u0010\u0019\u001a\u00028\u00008EX\u0084\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0016\u0010$\u001a\u00020'8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b$\u00102R\u0014\u0010\u0016\u001a\u00020\n8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b0\u00103R\u0016\u00105\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b4\u0010/R\u0014\u00100\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b5\u0010/R\u0016\u00104\u001a\u00020'8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000f\u00102\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lkotlinx/coroutines/flow/SharedFlowImpl;", "T", "Lkotlinx/coroutines/flow/internal/AbstractSharedFlow;", "Lkotlinx/coroutines/flow/SharedFlowSlot;", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlinx/coroutines/flow/CancellableFlow;", "Lkotlinx/coroutines/flow/internal/FusibleFlow;", "", "p0", "p1", "Lkotlinx/coroutines/channels/BufferOverflow;", "p2", "<init>", "(IILkotlinx/coroutines/channels/BufferOverflow;)V", "", "ColorUtilsCompanion", "(Lkotlinx/coroutines/flow/SharedFlowSlot;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "()V", "Lkotlinx/coroutines/flow/FlowCollector;", "", "collect", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "WakelockPlusApiCompanion", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IsEnabledMessageCompanion", "", "ColorUtils", "(Ljava/lang/Object;)V", "", "Lkotlin/coroutines/Continuation;", "([Lkotlin/coroutines/Continuation;)[Lkotlin/coroutines/Continuation;", "Lkotlin/coroutines/CoroutineContext;", "Lkotlinx/coroutines/flow/Flow;", "(Lkotlin/coroutines/CoroutineContext;ILkotlinx/coroutines/channels/BufferOverflow;)Lkotlinx/coroutines/flow/Flow;", "([Ljava/lang/Object;II)[Ljava/lang/Object;", "FlutterError", "", "(Ljava/lang/Object;)Z", "", "(Lkotlinx/coroutines/flow/SharedFlowSlot;)J", "IsEnabledMessage", "(Lkotlinx/coroutines/flow/SharedFlowSlot;)Ljava/lang/Object;", "p3", "(JJJJ)V", "(J)[Lkotlin/coroutines/Continuation;", "[Ljava/lang/Object;", "I", "Messages_gKt", "()Ljava/lang/Object;", "J", "Lkotlinx/coroutines/channels/BufferOverflow;", "ToggleMessage", "ToggleMessageCompanion", "Emitter"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class SharedFlowImpl<T> extends AbstractSharedFlow<SharedFlowSlot> implements MutableSharedFlow<T>, CancellableFlow<T>, FusibleFlow<T> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private int ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    long ToggleMessage;
    long FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private Object[] ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final BufferOverflow WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final int Messages_gKt;

    public SharedFlowImpl(int i, int i2, BufferOverflow bufferOverflow) {
        this.Messages_gKt = i;
        this.IsEnabledMessage = i2;
        this.WakelockPlusApiCompanion = bufferOverflow;
    }

    protected final T Messages_gKt() {
        Object[] objArr = this.ColorUtils;
        Intrinsics.checkNotNull(objArr);
        long j = this.ToggleMessage;
        return (T) SharedFlowKt.ColorUtilsCompanion(objArr, (j + ((long) ((int) ((Math.min(this.FlutterError, j) + ((long) this.ColorUtilsCompanion)) - this.ToggleMessage)))) - 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static /* synthetic */ <T> java.lang.Object ColorUtilsCompanion(kotlinx.coroutines.flow.SharedFlowImpl<T> r8, kotlinx.coroutines.flow.FlowCollector<? super T> r9, kotlin.coroutines.Continuation<?> r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.SharedFlowImpl.ColorUtilsCompanion(kotlinx.coroutines.flow.SharedFlowImpl, kotlinx.coroutines.flow.FlowCollector, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlinx.coroutines.flow.MutableSharedFlow
    public final boolean FlutterError(T p0) {
        int i;
        boolean z;
        Continuation<Unit>[] continuationArrColorUtilsCompanion = AbstractSharedFlowKt.ColorUtilsCompanion;
        synchronized (this) {
            if (ColorUtilsCompanion(p0)) {
                continuationArrColorUtilsCompanion = ColorUtilsCompanion(continuationArrColorUtilsCompanion);
                z = true;
            } else {
                z = false;
            }
        }
        for (Continuation<Unit> continuation : continuationArrColorUtilsCompanion) {
            if (continuation != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m1872constructorimpl(Unit.INSTANCE));
            }
        }
        return z;
    }

    private final boolean ColorUtilsCompanion(T p0) {
        if (getIsEnabledMessage() == 0) {
            return IsEnabledMessageCompanion(p0);
        }
        if (this.ColorUtilsCompanion >= this.IsEnabledMessage && this.FlutterError <= this.ToggleMessage) {
            int i = WhenMappings.$EnumSwitchMapping$0[this.WakelockPlusApiCompanion.ordinal()];
            if (i == 1) {
                return false;
            }
            if (i == 2) {
                return true;
            }
        }
        ColorUtils(p0);
        int i2 = this.ColorUtilsCompanion + 1;
        this.ColorUtilsCompanion = i2;
        if (i2 > this.IsEnabledMessage) {
            WakelockPlusApiCompanion();
        }
        long jMin = Math.min(this.FlutterError, this.ToggleMessage) + ((long) this.ColorUtilsCompanion);
        long j = this.ToggleMessage;
        if (((int) (jMin - j)) > this.Messages_gKt) {
            long j2 = this.FlutterError;
            ColorUtilsCompanion(j + 1, j2, Math.min(j2, j) + ((long) this.ColorUtilsCompanion), Math.min(this.FlutterError, this.ToggleMessage) + ((long) this.ColorUtilsCompanion) + ((long) this.ToggleMessageCompanion));
        }
        return true;
    }

    private final boolean IsEnabledMessageCompanion(T p0) {
        if (DebugKt.IsEnabledMessage() && getIsEnabledMessage() != 0) {
            throw new AssertionError();
        }
        if (this.Messages_gKt == 0) {
            return true;
        }
        ColorUtils(p0);
        int i = this.ColorUtilsCompanion + 1;
        this.ColorUtilsCompanion = i;
        if (i > this.Messages_gKt) {
            WakelockPlusApiCompanion();
        }
        this.FlutterError = Math.min(this.FlutterError, this.ToggleMessage) + ((long) this.ColorUtilsCompanion);
        return true;
    }

    private final void WakelockPlusApiCompanion() {
        AbstractSharedFlowSlot[] abstractSharedFlowSlotArr;
        Object[] objArr = this.ColorUtils;
        Intrinsics.checkNotNull(objArr);
        SharedFlowKt.ColorUtilsCompanion(objArr, Math.min(this.FlutterError, this.ToggleMessage), null);
        this.ColorUtilsCompanion--;
        long jMin = Math.min(this.FlutterError, this.ToggleMessage) + 1;
        if (this.ToggleMessage < jMin) {
            this.ToggleMessage = jMin;
        }
        if (this.FlutterError < jMin) {
            SharedFlowImpl<T> sharedFlowImpl = this;
            if (((AbstractSharedFlow) sharedFlowImpl).IsEnabledMessage != 0 && (abstractSharedFlowSlotArr = ((AbstractSharedFlow) sharedFlowImpl).ColorUtils) != null) {
                for (AbstractSharedFlowSlot abstractSharedFlowSlot : abstractSharedFlowSlotArr) {
                    if (abstractSharedFlowSlot != null) {
                        SharedFlowSlot sharedFlowSlot = (SharedFlowSlot) abstractSharedFlowSlot;
                        if (sharedFlowSlot.IsEnabledMessageCompanion >= 0 && sharedFlowSlot.IsEnabledMessageCompanion < jMin) {
                            sharedFlowSlot.IsEnabledMessageCompanion = jMin;
                        }
                    }
                }
            }
            this.FlutterError = jMin;
        }
        if (DebugKt.IsEnabledMessage() && Math.min(this.FlutterError, this.ToggleMessage) != jMin) {
            throw new AssertionError();
        }
    }

    private final Object[] ColorUtils(Object[] p0, int p1, int p2) {
        if (p2 <= 0) {
            throw new IllegalStateException("Buffer size overflow".toString());
        }
        Object[] objArr = new Object[p2];
        this.ColorUtils = objArr;
        if (p0 == null) {
            return objArr;
        }
        long jMin = Math.min(this.FlutterError, this.ToggleMessage);
        for (int i = 0; i < p1; i++) {
            long j = ((long) i) + jMin;
            SharedFlowKt.ColorUtilsCompanion(objArr, j, SharedFlowKt.ColorUtilsCompanion(p0, j));
        }
        return objArr;
    }

    public final Continuation<Unit>[] IsEnabledMessageCompanion(long p0) {
        long j;
        long j2;
        AbstractSharedFlowSlot[] abstractSharedFlowSlotArr;
        if (DebugKt.IsEnabledMessage() && p0 < this.FlutterError) {
            throw new AssertionError();
        }
        long j3 = this.FlutterError;
        if (p0 > j3) {
            return AbstractSharedFlowKt.ColorUtilsCompanion;
        }
        long jMin = Math.min(j3, this.ToggleMessage);
        long j4 = ((long) this.ColorUtilsCompanion) + jMin;
        if (this.IsEnabledMessage == 0 && this.ToggleMessageCompanion > 0) {
            j4++;
        }
        SharedFlowImpl<T> sharedFlowImpl = this;
        if (((AbstractSharedFlow) sharedFlowImpl).IsEnabledMessage != 0 && (abstractSharedFlowSlotArr = ((AbstractSharedFlow) sharedFlowImpl).ColorUtils) != null) {
            for (AbstractSharedFlowSlot abstractSharedFlowSlot : abstractSharedFlowSlotArr) {
                if (abstractSharedFlowSlot != null) {
                    SharedFlowSlot sharedFlowSlot = (SharedFlowSlot) abstractSharedFlowSlot;
                    if (sharedFlowSlot.IsEnabledMessageCompanion >= 0 && sharedFlowSlot.IsEnabledMessageCompanion < j4) {
                        j4 = sharedFlowSlot.IsEnabledMessageCompanion;
                    }
                }
            }
        }
        if (DebugKt.IsEnabledMessage() && j4 < this.FlutterError) {
            throw new AssertionError();
        }
        long j5 = this.FlutterError;
        if (j4 <= j5) {
            return AbstractSharedFlowKt.ColorUtilsCompanion;
        }
        long jMin2 = Math.min(j5, this.ToggleMessage) + ((long) this.ColorUtilsCompanion);
        int iMin = getIsEnabledMessage() > 0 ? Math.min(this.ToggleMessageCompanion, this.IsEnabledMessage - ((int) (jMin2 - j4))) : this.ToggleMessageCompanion;
        Continuation<Unit>[] continuationArr = AbstractSharedFlowKt.ColorUtilsCompanion;
        long j6 = ((long) this.ToggleMessageCompanion) + jMin2;
        if (iMin > 0) {
            continuationArr = new Continuation[iMin];
            Object[] objArr = this.ColorUtils;
            Intrinsics.checkNotNull(objArr);
            long j7 = jMin2;
            int i = 0;
            while (true) {
                if (jMin2 >= j6) {
                    j = j4;
                    break;
                }
                Object objColorUtilsCompanion = SharedFlowKt.ColorUtilsCompanion(objArr, jMin2);
                j = j4;
                if (objColorUtilsCompanion != SharedFlowKt.ColorUtilsCompanion) {
                    Intrinsics.checkNotNull(objColorUtilsCompanion, "");
                    Emitter emitter = (Emitter) objColorUtilsCompanion;
                    int i2 = i + 1;
                    continuationArr[i] = emitter.ColorUtilsCompanion;
                    SharedFlowKt.ColorUtilsCompanion(objArr, jMin2, SharedFlowKt.ColorUtilsCompanion);
                    SharedFlowKt.ColorUtilsCompanion(objArr, j7, emitter.FlutterError);
                    j2 = 1;
                    j7++;
                    if (i2 >= iMin) {
                        break;
                    }
                    i = i2;
                } else {
                    j2 = 1;
                }
                jMin2 += j2;
                j4 = j;
            }
            jMin2 = j7;
        } else {
            j = j4;
        }
        int i3 = (int) (jMin2 - jMin);
        long j8 = getIsEnabledMessage() == 0 ? jMin2 : j;
        long jMax = Math.max(this.ToggleMessage, jMin2 - ((long) Math.min(this.Messages_gKt, i3)));
        if (this.IsEnabledMessage == 0 && jMax < j6) {
            Object[] objArr2 = this.ColorUtils;
            Intrinsics.checkNotNull(objArr2);
            if (Intrinsics.areEqual(SharedFlowKt.ColorUtilsCompanion(objArr2, jMax), SharedFlowKt.ColorUtilsCompanion)) {
                jMin2++;
                jMax++;
            }
        }
        ColorUtilsCompanion(jMax, j8, jMin2, j6);
        ColorUtilsCompanion();
        return (continuationArr.length == 0) ^ true ? ColorUtilsCompanion(continuationArr) : continuationArr;
    }

    private final void ColorUtilsCompanion(long p0, long p1, long p2, long p3) {
        long jMin = Math.min(p1, p0);
        if (DebugKt.IsEnabledMessage() && jMin < Math.min(this.FlutterError, this.ToggleMessage)) {
            throw new AssertionError();
        }
        for (long jMin2 = Math.min(this.FlutterError, this.ToggleMessage); jMin2 < jMin; jMin2++) {
            Object[] objArr = this.ColorUtils;
            Intrinsics.checkNotNull(objArr);
            SharedFlowKt.ColorUtilsCompanion(objArr, jMin2, null);
        }
        this.ToggleMessage = p0;
        this.FlutterError = p1;
        this.ColorUtilsCompanion = (int) (p2 - jMin);
        this.ToggleMessageCompanion = (int) (p3 - p2);
        if (DebugKt.IsEnabledMessage() && this.ColorUtilsCompanion < 0) {
            throw new AssertionError();
        }
        if (DebugKt.IsEnabledMessage() && this.ToggleMessageCompanion < 0) {
            throw new AssertionError();
        }
        if (DebugKt.IsEnabledMessage()) {
            long j = this.ToggleMessage;
            if (j > Math.min(this.FlutterError, j) + ((long) this.ColorUtilsCompanion)) {
                throw new AssertionError();
            }
        }
    }

    private final void ColorUtilsCompanion() {
        if (this.IsEnabledMessage != 0 || this.ToggleMessageCompanion > 1) {
            Object[] objArr = this.ColorUtils;
            Intrinsics.checkNotNull(objArr);
            while (this.ToggleMessageCompanion > 0 && SharedFlowKt.ColorUtilsCompanion(objArr, (Math.min(this.FlutterError, this.ToggleMessage) + ((long) (this.ColorUtilsCompanion + this.ToggleMessageCompanion))) - 1) == SharedFlowKt.ColorUtilsCompanion) {
                this.ToggleMessageCompanion--;
                SharedFlowKt.ColorUtilsCompanion(objArr, Math.min(this.FlutterError, this.ToggleMessage) + ((long) (this.ColorUtilsCompanion + this.ToggleMessageCompanion)), null);
            }
        }
    }

    private final Object IsEnabledMessage(SharedFlowSlot p0) {
        Object obj;
        Continuation<Unit>[] continuationArrIsEnabledMessageCompanion = AbstractSharedFlowKt.ColorUtilsCompanion;
        synchronized (this) {
            long jIsEnabledMessageCompanion = IsEnabledMessageCompanion(p0);
            if (jIsEnabledMessageCompanion < 0) {
                obj = SharedFlowKt.ColorUtilsCompanion;
            } else {
                long j = p0.IsEnabledMessageCompanion;
                Object[] objArr = this.ColorUtils;
                Intrinsics.checkNotNull(objArr);
                Object objColorUtilsCompanion = SharedFlowKt.ColorUtilsCompanion(objArr, jIsEnabledMessageCompanion);
                if (objColorUtilsCompanion instanceof Emitter) {
                    objColorUtilsCompanion = ((Emitter) objColorUtilsCompanion).FlutterError;
                }
                p0.IsEnabledMessageCompanion = jIsEnabledMessageCompanion + 1;
                Object obj2 = objColorUtilsCompanion;
                continuationArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(j);
                obj = obj2;
            }
        }
        for (Continuation<Unit> continuation : continuationArrIsEnabledMessageCompanion) {
            if (continuation != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m1872constructorimpl(Unit.INSTANCE));
            }
        }
        return obj;
    }

    private final long IsEnabledMessageCompanion(SharedFlowSlot p0) {
        long j = p0.IsEnabledMessageCompanion;
        if (j < Math.min(this.FlutterError, this.ToggleMessage) + ((long) this.ColorUtilsCompanion)) {
            return j;
        }
        if (this.IsEnabledMessage <= 0 && j <= Math.min(this.FlutterError, this.ToggleMessage) && this.ToggleMessageCompanion != 0) {
            return j;
        }
        return -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [kotlin.coroutines.Continuation<kotlin.Unit>[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    private final Continuation<Unit>[] ColorUtilsCompanion(Continuation<Unit>[] p0) {
        AbstractSharedFlowSlot[] abstractSharedFlowSlotArr;
        SharedFlowSlot sharedFlowSlot;
        Continuation<? super Unit> continuation;
        int length = p0.length;
        SharedFlowImpl<T> sharedFlowImpl = this;
        if (((AbstractSharedFlow) sharedFlowImpl).IsEnabledMessage != 0 && (abstractSharedFlowSlotArr = ((AbstractSharedFlow) sharedFlowImpl).ColorUtils) != null) {
            int length2 = abstractSharedFlowSlotArr.length;
            int i = 0;
            p0 = p0;
            while (i < length2) {
                AbstractSharedFlowSlot abstractSharedFlowSlot = abstractSharedFlowSlotArr[i];
                if (abstractSharedFlowSlot != null && (continuation = (sharedFlowSlot = (SharedFlowSlot) abstractSharedFlowSlot).ColorUtils) != null && IsEnabledMessageCompanion(sharedFlowSlot) >= 0) {
                    int length3 = p0.length;
                    p0 = p0;
                    if (length >= length3) {
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) p0, Math.max(2, p0.length * 2));
                        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
                        p0 = objArrCopyOf;
                    }
                    ((Continuation[]) p0)[length] = continuation;
                    sharedFlowSlot.ColorUtils = null;
                    length++;
                }
                i++;
                p0 = p0;
            }
        }
        return (Continuation[]) p0;
    }

    @Override // kotlinx.coroutines.flow.internal.FusibleFlow
    public final Flow<T> ColorUtilsCompanion(CoroutineContext p0, int p1, BufferOverflow p2) {
        return SharedFlowKt.ColorUtils(this, p0, p1, p2);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B3\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Lkotlinx/coroutines/flow/SharedFlowImpl$Emitter;", "Lkotlinx/coroutines/DisposableHandle;", "Lkotlinx/coroutines/flow/SharedFlowImpl;", "p0", "", "p1", "", "p2", "Lkotlin/coroutines/Continuation;", "", "p3", "<init>", "(Lkotlinx/coroutines/flow/SharedFlowImpl;JLjava/lang/Object;Lkotlin/coroutines/Continuation;)V", "dispose", "()V", "IsEnabledMessageCompanion", "Lkotlin/coroutines/Continuation;", "ColorUtilsCompanion", "IsEnabledMessage", "Lkotlinx/coroutines/flow/SharedFlowImpl;", "J", "ColorUtils", "FlutterError", "Ljava/lang/Object;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class Emitter implements DisposableHandle {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        public long ColorUtils;
        public final Object FlutterError;
        public final SharedFlowImpl<?> IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        public final Continuation<Unit> ColorUtilsCompanion;

        /* JADX WARN: Multi-variable type inference failed */
        public Emitter(SharedFlowImpl<?> sharedFlowImpl, long j, Object obj, Continuation<? super Unit> continuation) {
            this.IsEnabledMessage = sharedFlowImpl;
            this.ColorUtils = j;
            this.FlutterError = obj;
            this.ColorUtilsCompanion = continuation;
        }

        @Override // kotlinx.coroutines.DisposableHandle
        public final void dispose() {
            SharedFlowImpl.IsEnabledMessageCompanion(this.IsEnabledMessage, this);
        }
    }

    private final Object IsEnabledMessageCompanion(T t, Continuation<? super Unit> continuation) {
        Continuation<Unit>[] continuationArrColorUtilsCompanion;
        Emitter emitter;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.WakelockPlusApi();
        CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        Continuation<Unit>[] continuationArrColorUtilsCompanion2 = AbstractSharedFlowKt.ColorUtilsCompanion;
        synchronized (this) {
            if (ColorUtilsCompanion(t)) {
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuationImpl2.resumeWith(Result.m1872constructorimpl(Unit.INSTANCE));
                continuationArrColorUtilsCompanion = ColorUtilsCompanion(continuationArrColorUtilsCompanion2);
                emitter = null;
            } else {
                Emitter emitter2 = new Emitter(this, ((long) (this.ColorUtilsCompanion + this.ToggleMessageCompanion)) + Math.min(this.FlutterError, this.ToggleMessage), t, cancellableContinuationImpl2);
                ColorUtils(emitter2);
                this.ToggleMessageCompanion++;
                if (this.IsEnabledMessage == 0) {
                    continuationArrColorUtilsCompanion2 = ColorUtilsCompanion(continuationArrColorUtilsCompanion2);
                }
                continuationArrColorUtilsCompanion = continuationArrColorUtilsCompanion2;
                emitter = emitter2;
            }
        }
        if (emitter != null) {
            CancellableContinuationKt.FlutterError(cancellableContinuationImpl2, emitter);
        }
        for (Continuation<Unit> continuation2 : continuationArrColorUtilsCompanion) {
            if (continuation2 != null) {
                Result.Companion companion2 = Result.INSTANCE;
                continuation2.resumeWith(Result.m1872constructorimpl(Unit.INSTANCE));
            }
        }
        Object objToggleMessageCompanion = cancellableContinuationImpl.ToggleMessageCompanion();
        if (objToggleMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objToggleMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objToggleMessageCompanion : Unit.INSTANCE;
    }

    private final Object ColorUtilsCompanion(SharedFlowSlot sharedFlowSlot, Continuation<? super Unit> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.WakelockPlusApi();
        CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        synchronized (this) {
            if (IsEnabledMessageCompanion(sharedFlowSlot) < 0) {
                sharedFlowSlot.ColorUtils = cancellableContinuationImpl2;
                sharedFlowSlot.ColorUtils = cancellableContinuationImpl2;
            } else {
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuationImpl2.resumeWith(Result.m1872constructorimpl(Unit.INSTANCE));
            }
            Unit unit = Unit.INSTANCE;
        }
        Object objToggleMessageCompanion = cancellableContinuationImpl.ToggleMessageCompanion();
        if (objToggleMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objToggleMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objToggleMessageCompanion : Unit.INSTANCE;
    }

    @Override // kotlinx.coroutines.flow.MutableSharedFlow
    public final void FlutterError() {
        synchronized (this) {
            long jMin = Math.min(this.FlutterError, this.ToggleMessage) + ((long) this.ColorUtilsCompanion);
            long j = this.FlutterError;
            ColorUtilsCompanion(jMin, j, Math.min(j, this.ToggleMessage) + ((long) this.ColorUtilsCompanion), Math.min(this.FlutterError, this.ToggleMessage) + ((long) this.ColorUtilsCompanion) + ((long) this.ToggleMessageCompanion));
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(SharedFlowImpl sharedFlowImpl, Emitter emitter) {
        synchronized (sharedFlowImpl) {
            if (emitter.ColorUtils < Math.min(sharedFlowImpl.FlutterError, sharedFlowImpl.ToggleMessage)) {
                return;
            }
            Object[] objArr = sharedFlowImpl.ColorUtils;
            Intrinsics.checkNotNull(objArr);
            if (SharedFlowKt.ColorUtilsCompanion(objArr, emitter.ColorUtils) != emitter) {
                return;
            }
            SharedFlowKt.ColorUtilsCompanion(objArr, emitter.ColorUtils, SharedFlowKt.ColorUtilsCompanion);
            sharedFlowImpl.ColorUtilsCompanion();
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void ColorUtils(Object p0) {
        int i = this.ColorUtilsCompanion + this.ToggleMessageCompanion;
        Object[] objArrColorUtils = this.ColorUtils;
        if (objArrColorUtils == null) {
            objArrColorUtils = ColorUtils(null, 0, 2);
        } else if (i >= objArrColorUtils.length) {
            objArrColorUtils = ColorUtils(objArrColorUtils, i, objArrColorUtils.length * 2);
        }
        SharedFlowKt.ColorUtilsCompanion(objArrColorUtils, Math.min(this.FlutterError, this.ToggleMessage) + ((long) i), p0);
    }

    @Override // kotlinx.coroutines.flow.internal.AbstractSharedFlow
    public final /* synthetic */ AbstractSharedFlowSlot ColorUtils() {
        return new SharedFlowSlot();
    }

    @Override // kotlinx.coroutines.flow.internal.AbstractSharedFlow
    public final /* bridge */ /* synthetic */ AbstractSharedFlowSlot[] IsEnabledMessageCompanion() {
        return new SharedFlowSlot[2];
    }

    @Override // kotlinx.coroutines.flow.MutableSharedFlow, kotlinx.coroutines.flow.FlowCollector
    public Object emit(T t, Continuation<? super Unit> continuation) {
        Object objIsEnabledMessageCompanion;
        return (FlutterError(t) || (objIsEnabledMessageCompanion = IsEnabledMessageCompanion(t, continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objIsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.SharedFlowImpl$collect$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(ColorUtils = "collect$suspendImpl", ColorUtilsCompanion = "SharedFlow.kt", FlutterError = "kotlinx.coroutines.flow.SharedFlowImpl", IsEnabledMessage = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2}, IsEnabledMessageCompanion = {372, 379, 382}, ToggleMessage = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"}, ToggleMessageCompanion = {"$this", "collector", "slot", "$this", "collector", "slot", "collectorJob", "$this", "collector", "slot", "collectorJob"})
    static final class AnonymousClass1<T> extends ContinuationImpl {
        Object ColorUtils;
        Object ColorUtilsCompanion;
        int FlutterError;
        Object IsEnabledMessage;
        Object IsEnabledMessageCompanion;
        /* synthetic */ Object ToggleMessageCompanion;
        final /* synthetic */ SharedFlowImpl<T> WakelockPlusApi;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.ToggleMessageCompanion = obj;
            this.FlutterError |= Integer.MIN_VALUE;
            return SharedFlowImpl.ColorUtilsCompanion(this.WakelockPlusApi, (FlowCollector) null, this);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(SharedFlowImpl<T> sharedFlowImpl, Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
            this.WakelockPlusApi = sharedFlowImpl;
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BufferOverflow.values().length];
            try {
                iArr[BufferOverflow.SUSPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BufferOverflow.DROP_LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BufferOverflow.DROP_OLDEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // kotlinx.coroutines.flow.SharedFlow, kotlinx.coroutines.flow.Flow
    public Object collect(FlowCollector<? super T> flowCollector, Continuation<?> continuation) {
        return ColorUtilsCompanion(this, flowCollector, continuation);
    }
}
