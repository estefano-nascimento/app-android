package androidx.compose.ui.input.pointer;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.PointerInputModifierNode;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.FontScaling;
import androidx.compose.ui.unit.IntSize;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u00014B0\u0012'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0002\b\t¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\r2'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0002\b\tH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u0017J*\u0010\u0014\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001aH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u0017J\u000f\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0017R\u0019\u0010\u001f\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0014\u0010\u001eR\u0016\u0010\u000f\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\"8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\"\u0010 \u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u00030&R\u00020\u00000%8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b#\u0010'R\u0014\u0010\u0014\u001a\u00020\"8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010$R\u001c\u0010\u0019\u001a\u00020(8\u0016@\u0017X\u0097\u000e¢\u0006\f\n\u0004\b\u0019\u0010)\"\u0004\b#\u0010*R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010!R\"\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u00030&R\u00020\u00000%8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010'R7\u0010,\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0002\b\t8\u0017@WX\u0097\f¢\u0006\u0006\n\u0004\b\u001f\u0010+R\u0018\u0010\u001d\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010.R\u0017\u00100\u001a\u00020\u001a8WX\u0096\u0004ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0014\u0010/R\u0014\u00103\u001a\u0002018WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u00102\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "Landroidx/compose/ui/unit/Density;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "p0", "<init>", "(Lkotlin/jvm/functions/Function2;)V", CoreConstants.Wrapper.Type.REACT_NATIVE, "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "FlutterError", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/input/pointer/PointerEvent;", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "p1", "IsEnabledMessage", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;)V", "ToggleMessageCompanion", "()V", "Messages_gKt", "ToggleMessage", "Landroidx/compose/ui/unit/IntSize;", "p2", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "WakelockPlusApiCompanion", "J", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Landroidx/compose/ui/input/pointer/PointerEvent;", "", "ColorUtils", "()F", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine;", "Landroidx/compose/runtime/collection/MutableVector;", "", "Z", "(Z)V", "Lkotlin/jvm/functions/Function2;", "WakelockPlusApi", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/Job;", "()J", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/ui/platform/ViewConfiguration;", "()Landroidx/compose/ui/platform/ViewConfiguration;", "ArtificialStackFrames", "PointerEventHandlerCoroutine"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SuspendingPointerInputModifierNodeImpl extends Modifier.Node implements SuspendingPointerInputModifierNode, PointerInputScope, Density {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    Job WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    long IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object> WakelockPlusApi;
    private boolean ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private PointerEvent ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private PointerEvent FlutterError = SuspendingPointerInputFilterKt.ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final MutableVector<PointerEventHandlerCoroutine<?>> Messages_gKt = new MutableVector<>(new PointerEventHandlerCoroutine[16]);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final MutableVector<PointerEventHandlerCoroutine<?>> ColorUtilsCompanion = new MutableVector<>(new PointerEventHandlerCoroutine[16]);

    public SuspendingPointerInputModifierNodeImpl(Function2<? super PointerInputScope, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.WakelockPlusApi = function2;
        IntSize.Companion companion = IntSize.INSTANCE;
        this.IsEnabledMessageCompanion = IntSize.Companion.IsEnabledMessage();
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: ColorUtils */
    public final float getIsEnabledMessageCompanion() {
        return DelegatableNodeKt.IsEnabledMessage(this).WakelockPlusApi.getIsEnabledMessageCompanion();
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* JADX INFO: renamed from: ColorUtilsCompanion */
    public final float getIsEnabledMessage() {
        return DelegatableNodeKt.IsEnabledMessage(this).WakelockPlusApi.getIsEnabledMessage();
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputScope
    public final ViewConfiguration IsEnabledMessageCompanion() {
        return DelegatableNodeKt.IsEnabledMessage(this).IEngagementSignalsCallbackDefault;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void ToggleMessage() {
        Job job = this.WakelockPlusApiCompanion;
        if (job != null) {
            job.cancel((CancellationException) new PointerInputResetException());
            this.WakelockPlusApiCompanion = null;
        }
        super.ToggleMessage();
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void Messages_gKt() {
        Job job = this.WakelockPlusApiCompanion;
        if (job != null) {
            job.cancel((CancellationException) new PointerInputResetException());
            this.WakelockPlusApiCompanion = null;
        }
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void WakelockPlusApiCompanion() {
        Job job = this.WakelockPlusApiCompanion;
        if (job != null) {
            job.cancel((CancellationException) new PointerInputResetException());
            this.WakelockPlusApiCompanion = null;
        }
    }

    @Override // androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode
    public final void FlutterError() {
        Job job = this.WakelockPlusApiCompanion;
        if (job != null) {
            job.cancel((CancellationException) new PointerInputResetException());
            this.WakelockPlusApiCompanion = null;
        }
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void IsEnabledMessage(PointerEvent p0, PointerEventPass p1, long p2) {
        this.IsEnabledMessageCompanion = p2;
        if (p1 == PointerEventPass.Initial) {
            this.FlutterError = p0;
        }
        if (this.WakelockPlusApiCompanion == null) {
            this.WakelockPlusApiCompanion = BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(CoroutineDebuggingKt(), null, CoroutineStart.UNDISPATCHED, new SuspendingPointerInputModifierNodeImpl$onPointerEvent$1(this, null), 1, null);
        }
        IsEnabledMessage(p0, p1);
        List<PointerInputChange> listColorUtils = p0.ColorUtils();
        int size = listColorUtils.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                z = true;
                break;
            } else if (!PointerEventKt.IsEnabledMessage(listColorUtils.get(i))) {
                break;
            } else {
                i++;
            }
        }
        if (!(!z)) {
            p0 = null;
        }
        this.ToggleMessageCompanion = p0;
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void ToggleMessageCompanion() {
        PointerEvent pointerEvent = this.ToggleMessageCompanion;
        if (pointerEvent == null) {
            return;
        }
        int size = pointerEvent.ColorUtils().size();
        for (int i = 0; i < size; i++) {
            if (!(!r2.get(i).getToggleMessageCompanion())) {
                List<PointerInputChange> listColorUtils = pointerEvent.ColorUtils();
                ArrayList arrayList = new ArrayList(listColorUtils.size());
                int size2 = listColorUtils.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    PointerInputChange pointerInputChange = listColorUtils.get(i2);
                    ArrayList arrayList2 = arrayList;
                    arrayList2.add(new PointerInputChange(pointerInputChange.getColorUtils(), pointerInputChange.getWakelockPlusApiCompanionExternalSyntheticLambda1(), pointerInputChange.getIsEnabledMessage(), false, pointerInputChange.getToggleMessage(), pointerInputChange.getWakelockPlusApiCompanionExternalSyntheticLambda1(), pointerInputChange.getIsEnabledMessage(), pointerInputChange.getToggleMessageCompanion(), pointerInputChange.getToggleMessageCompanion(), 0, 0L, 1536, (DefaultConstructorMarker) null));
                }
                PointerEvent pointerEvent2 = new PointerEvent(arrayList);
                this.FlutterError = pointerEvent2;
                IsEnabledMessage(pointerEvent2, PointerEventPass.Initial);
                IsEnabledMessage(pointerEvent2, PointerEventPass.Main);
                IsEnabledMessage(pointerEvent2, PointerEventPass.Final);
                this.ToggleMessageCompanion = null;
                return;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\bH\u0096@¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012JG\u0010\n\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00132\u0006\u0010\u0005\u001a\u00020\u00142'\u0010\f\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015¢\u0006\u0002\b\u0017H\u0096@¢\u0006\u0004\b\n\u0010\u0018JI\u0010\u0019\u001a\u0004\u0018\u00018\u0001\"\u0004\b\u0001\u0010\u00132\u0006\u0010\u0005\u001a\u00020\u00142'\u0010\f\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015¢\u0006\u0002\b\u0017H\u0096@¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\n\u001a\u00020\u001b*\u00020\u001aH\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001b*\u00020\u001dH\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u001a*\u00020\u001dH\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u001a*\u00020\"H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\u0017\u0010\u001e\u001a\u00020\u001a*\u00020\u001bH\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010%J\u0017\u0010(\u001a\u00020'*\u00020&H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b(\u0010)J\u0017\u0010\u000e\u001a\u00020\"*\u00020\u001aH\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010$J\u0017\u0010\n\u001a\u00020\"*\u00020\u001dH\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\n\u0010!J\u0017\u0010*\u001a\u00020&*\u00020'H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b*\u0010)J\u0017\u0010+\u001a\u00020\u001d*\u00020\u001aH\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b+\u0010,J\u0017\u0010\u0019\u001a\u00020\u001d*\u00020\"H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010,R\u0016\u0010\n\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010-R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010.R\u001a\u0010+\u001a\u00020/8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0014\u0010\u000e\u001a\u00020\t8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u00104R\u0014\u0010\u0019\u001a\u00020\"8\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\n\u00105R\u0017\u00107\u001a\u00020&8WX\u0096\u0004ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b+\u00106R\u0014\u00108\u001a\u00020\"8\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b#\u00105R\u001e\u00100\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u0001098\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b+\u0010:R\u0017\u0010<\u001a\u00020;8WX\u0096\u0004ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0019\u00106R\u0014\u0010>\u001a\u00020=8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine;", CoreConstants.Wrapper.Type.REACT_NATIVE, "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;", "Landroidx/compose/ui/unit/Density;", "Lkotlin/coroutines/Continuation;", "p0", "<init>", "(Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl;Lkotlin/coroutines/Continuation;)V", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "Landroidx/compose/ui/input/pointer/PointerEvent;", "ColorUtils", "(Landroidx/compose/ui/input/pointer/PointerEventPass;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "p1", "", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;)V", "Lkotlin/Result;", "resumeWith", "(Ljava/lang/Object;)V", "T", "", "Lkotlin/Function2;", "", "Lkotlin/ExtensionFunctionType;", "(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IsEnabledMessage", "Landroidx/compose/ui/unit/Dp;", "", "(F)I", "Landroidx/compose/ui/unit/TextUnit;", "a_", "(J)I", "b_", "(J)F", "", "ColorUtilsCompanion", "(F)F", "(I)F", "Landroidx/compose/ui/geometry/Size;", "Landroidx/compose/ui/unit/DpSize;", "c_", "(J)J", "d_", "FlutterError", "(F)J", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "Lkotlin/coroutines/Continuation;", "Lkotlin/coroutines/CoroutineContext;", "WakelockPlusApiCompanion", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "()Landroidx/compose/ui/input/pointer/PointerEvent;", "()F", "()J", "ToggleMessageCompanion", "Messages_gKt", "Lkotlinx/coroutines/CancellableContinuation;", "Lkotlinx/coroutines/CancellableContinuation;", "Landroidx/compose/ui/unit/IntSize;", "WakelockPlusApi", "Landroidx/compose/ui/platform/ViewConfiguration;", "ToggleMessage", "()Landroidx/compose/ui/platform/ViewConfiguration;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    final class PointerEventHandlerCoroutine<R> implements AwaitPointerEventScope, Density, Continuation<R> {
        private final /* synthetic */ SuspendingPointerInputModifierNodeImpl ColorUtilsCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        CancellableContinuation<? super PointerEvent> WakelockPlusApiCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final Continuation<R> ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private PointerEventPass ColorUtils = PointerEventPass.Main;

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
        private final CoroutineContext FlutterError = EmptyCoroutineContext.INSTANCE;

        /* JADX WARN: Multi-variable type inference failed */
        public PointerEventHandlerCoroutine(Continuation<? super R> continuation) {
            this.ColorUtilsCompanion = continuation;
            this.ColorUtilsCompanion = SuspendingPointerInputModifierNodeImpl.this;
        }

        @Override // androidx.compose.ui.input.pointer.AwaitPointerEventScope
        public final PointerEvent IsEnabledMessageCompanion() {
            return SuspendingPointerInputModifierNodeImpl.this.FlutterError;
        }

        @Override // androidx.compose.ui.input.pointer.AwaitPointerEventScope
        public final long IsEnabledMessage() {
            return SuspendingPointerInputModifierNodeImpl.this.IsEnabledMessageCompanion;
        }

        public final void IsEnabledMessageCompanion(PointerEvent p0, PointerEventPass p1) {
            CancellableContinuation<? super PointerEvent> cancellableContinuation;
            if (p1 != this.ColorUtils || (cancellableContinuation = this.WakelockPlusApiCompanion) == null) {
                return;
            }
            this.WakelockPlusApiCompanion = null;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m1872constructorimpl(p0));
        }

        @Override // kotlin.coroutines.Continuation
        public final void resumeWith(Object p0) {
            MutableVector mutableVector = SuspendingPointerInputModifierNodeImpl.this.Messages_gKt;
            SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = SuspendingPointerInputModifierNodeImpl.this;
            synchronized (mutableVector) {
                MutableVector mutableVector2 = suspendingPointerInputModifierNodeImpl.Messages_gKt;
                int iIsEnabledMessage = mutableVector2.IsEnabledMessage(this);
                if (iIsEnabledMessage >= 0) {
                    mutableVector2.IsEnabledMessage(iIsEnabledMessage);
                }
                Unit unit = Unit.INSTANCE;
            }
            this.ColorUtilsCompanion.resumeWith(p0);
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
        @Override // androidx.compose.ui.input.pointer.AwaitPointerEventScope
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final <T> java.lang.Object IsEnabledMessage(long r5, kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.AwaitPointerEventScope, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r7, kotlin.coroutines.Continuation<? super T> r8) {
            /*
                r4 = this;
                boolean r0 = r8 instanceof androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1
                if (r0 == 0) goto L14
                r0 = r8
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1 r0 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1) r0
                int r1 = r0.IsEnabledMessageCompanion
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 & r2
                if (r1 == 0) goto L14
                int r8 = r0.IsEnabledMessageCompanion
                int r8 = r8 + r2
                r0.IsEnabledMessageCompanion = r8
                goto L19
            L14:
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1 r0 = new androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1
                r0.<init>(r4, r8)
            L19:
                java.lang.Object r8 = r0.ColorUtilsCompanion
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.IsEnabledMessageCompanion
                r3 = 1
                if (r2 == 0) goto L32
                if (r2 != r3) goto L2a
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L3e
                goto L3f
            L2a:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L32:
                kotlin.ResultKt.throwOnFailure(r8)
                r0.IsEnabledMessageCompanion = r3     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L3e
                java.lang.Object r8 = r4.ColorUtils(r5, r7, r0)     // Catch: androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException -> L3e
                if (r8 != r1) goto L3f
                return r1
            L3e:
                r8 = 0
            L3f:
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine.IsEnabledMessage(long, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
        /* JADX WARN: Type inference failed for: r11v0, types: [long] */
        /* JADX WARN: Type inference failed for: r11v1, types: [kotlinx.coroutines.Job] */
        /* JADX WARN: Type inference failed for: r11v3, types: [kotlinx.coroutines.Job] */
        /* JADX WARN: Type inference failed for: r11v7 */
        /* JADX WARN: Type inference failed for: r11v8 */
        @Override // androidx.compose.ui.input.pointer.AwaitPointerEventScope
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final <T> java.lang.Object ColorUtils(long r11, kotlin.jvm.functions.Function2<? super androidx.compose.ui.input.pointer.AwaitPointerEventScope, ? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r13, kotlin.coroutines.Continuation<? super T> r14) {
            /*
                r10 = this;
                boolean r0 = r14 instanceof androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1
                if (r0 == 0) goto L14
                r0 = r14
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1 r0 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1) r0
                int r1 = r0.IsEnabledMessage
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 & r2
                if (r1 == 0) goto L14
                int r14 = r0.IsEnabledMessage
                int r14 = r14 + r2
                r0.IsEnabledMessage = r14
                goto L19
            L14:
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1 r0 = new androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1
                r0.<init>(r10, r14)
            L19:
                java.lang.Object r14 = r0.FlutterError
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.IsEnabledMessage
                r3 = 1
                if (r2 == 0) goto L36
                if (r2 != r3) goto L2e
                java.lang.Object r11 = r0.IsEnabledMessageCompanion
                kotlinx.coroutines.Job r11 = (kotlinx.coroutines.Job) r11
                kotlin.ResultKt.throwOnFailure(r14)     // Catch: java.lang.Throwable -> L83
                goto L7b
            L2e:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L36:
                kotlin.ResultKt.throwOnFailure(r14)
                r4 = 0
                int r14 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
                if (r14 > 0) goto L59
                kotlinx.coroutines.CancellableContinuation<? super androidx.compose.ui.input.pointer.PointerEvent> r14 = r10.WakelockPlusApiCompanion
                if (r14 == 0) goto L59
                kotlin.coroutines.Continuation r14 = (kotlin.coroutines.Continuation) r14
                kotlin.Result$Companion r2 = kotlin.Result.INSTANCE
                androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException r2 = new androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException
                r2.<init>(r11)
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                java.lang.Object r2 = kotlin.ResultKt.createFailure(r2)
                java.lang.Object r2 = kotlin.Result.m1872constructorimpl(r2)
                r14.resumeWith(r2)
            L59:
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl r14 = androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.this
                kotlinx.coroutines.CoroutineScope r4 = r14.CoroutineDebuggingKt()
                r5 = 0
                r6 = 0
                androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$job$1 r14 = new androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$job$1
                r2 = 0
                r14.<init>(r11, r10, r2)
                r7 = r14
                kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
                r8 = 3
                r9 = 0
                kotlinx.coroutines.Job r11 = kotlinx.coroutines.BuildersKt.ColorUtilsCompanion$default(r4, r5, r6, r7, r8, r9)
                r0.IsEnabledMessageCompanion = r11     // Catch: java.lang.Throwable -> L83
                r0.IsEnabledMessage = r3     // Catch: java.lang.Throwable -> L83
                java.lang.Object r14 = r13.invoke(r10, r0)     // Catch: java.lang.Throwable -> L83
                if (r14 != r1) goto L7b
                return r1
            L7b:
                androidx.compose.ui.input.pointer.CancelTimeoutCancellationException r12 = androidx.compose.ui.input.pointer.CancelTimeoutCancellationException.INSTANCE
                java.util.concurrent.CancellationException r12 = (java.util.concurrent.CancellationException) r12
                r11.cancel(r12)
                return r14
            L83:
                r12 = move-exception
                androidx.compose.ui.input.pointer.CancelTimeoutCancellationException r13 = androidx.compose.ui.input.pointer.CancelTimeoutCancellationException.INSTANCE
                java.util.concurrent.CancellationException r13 = (java.util.concurrent.CancellationException) r13
                r11.cancel(r13)
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine.ColorUtils(long, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // androidx.compose.ui.input.pointer.AwaitPointerEventScope
        public final Object ColorUtils(PointerEventPass pointerEventPass, Continuation<? super PointerEvent> continuation) {
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
            cancellableContinuationImpl.WakelockPlusApi();
            this.ColorUtils = pointerEventPass;
            this.WakelockPlusApiCompanion = cancellableContinuationImpl;
            Object objToggleMessageCompanion = cancellableContinuationImpl.ToggleMessageCompanion();
            if (objToggleMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objToggleMessageCompanion;
        }

        @Override // androidx.compose.ui.input.pointer.AwaitPointerEventScope
        public final long FlutterError() {
            SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = SuspendingPointerInputModifierNodeImpl.this;
            long jIsEnabledMessageCompanion = Density.CC.IsEnabledMessageCompanion((Density) suspendingPointerInputModifierNodeImpl, DelegatableNodeKt.IsEnabledMessage(suspendingPointerInputModifierNodeImpl).IEngagementSignalsCallbackDefault.FlutterError());
            long j = suspendingPointerInputModifierNodeImpl.IsEnabledMessageCompanion;
            return SizeKt.ColorUtils(Math.max(0.0f, Size.IsEnabledMessage(jIsEnabledMessageCompanion) - IntSize.ColorUtilsCompanion(j)) / 2.0f, Math.max(0.0f, Size.FlutterError(jIsEnabledMessageCompanion) - IntSize.IsEnabledMessageCompanion(j)) / 2.0f);
        }

        @Override // androidx.compose.ui.input.pointer.AwaitPointerEventScope
        public final ViewConfiguration ToggleMessage() {
            return DelegatableNodeKt.IsEnabledMessage(SuspendingPointerInputModifierNodeImpl.this).IEngagementSignalsCallbackDefault;
        }

        @Override // androidx.compose.ui.unit.Density
        public final int a_(long j) {
            return Density.CC.FlutterError(this.ColorUtilsCompanion, j);
        }

        @Override // androidx.compose.ui.unit.Density
        public final int ColorUtils(float f) {
            return Density.CC.IsEnabledMessage(this.ColorUtilsCompanion, f);
        }

        @Override // androidx.compose.ui.unit.FontScaling
        public final float b_(long j) {
            return FontScaling.CC.IsEnabledMessageCompanion(this.ColorUtilsCompanion, j);
        }

        @Override // androidx.compose.ui.unit.Density
        public final float ColorUtilsCompanion(float f) {
            return Density.CC.ColorUtils(this.ColorUtilsCompanion, f);
        }

        @Override // androidx.compose.ui.unit.Density
        public final float a_(int i) {
            return Density.CC.IsEnabledMessageCompanion((Density) this.ColorUtilsCompanion, i);
        }

        @Override // androidx.compose.ui.unit.Density
        public final long c_(long j) {
            return Density.CC.ColorUtils((Density) this.ColorUtilsCompanion, j);
        }

        @Override // androidx.compose.ui.unit.Density
        public final float ColorUtils(long j) {
            return Density.CC.IsEnabledMessage((Density) this.ColorUtilsCompanion, j);
        }

        @Override // androidx.compose.ui.unit.Density
        public final float IsEnabledMessageCompanion(float f) {
            return Density.CC.IsEnabledMessageCompanion(this.ColorUtilsCompanion, f);
        }

        @Override // androidx.compose.ui.unit.Density
        public final long d_(long j) {
            return Density.CC.IsEnabledMessageCompanion((Density) this.ColorUtilsCompanion, j);
        }

        @Override // androidx.compose.ui.unit.FontScaling
        public final long FlutterError(float f) {
            return FontScaling.CC.ColorUtilsCompanion(this.ColorUtilsCompanion, f);
        }

        @Override // androidx.compose.ui.unit.Density
        public final long IsEnabledMessage(float f) {
            return Density.CC.ColorUtilsCompanion(this.ColorUtilsCompanion, f);
        }

        @Override // androidx.compose.ui.unit.FontScaling
        /* JADX INFO: renamed from: ColorUtilsCompanion */
        public final float getIsEnabledMessage() {
            return this.ColorUtilsCompanion.getIsEnabledMessage();
        }

        @Override // androidx.compose.ui.unit.Density
        /* JADX INFO: renamed from: ColorUtils */
        public final float getIsEnabledMessageCompanion() {
            return this.ColorUtilsCompanion.getIsEnabledMessageCompanion();
        }

        @Override // kotlin.coroutines.Continuation
        /* JADX INFO: renamed from: getContext, reason: from getter */
        public final CoroutineContext getFlutterError() {
            return this.FlutterError;
        }
    }

    private final void IsEnabledMessage(PointerEvent p0, PointerEventPass p1) {
        MutableVector<PointerEventHandlerCoroutine<?>> mutableVector;
        int i;
        synchronized (this.Messages_gKt) {
            MutableVector<PointerEventHandlerCoroutine<?>> mutableVector2 = this.ColorUtilsCompanion;
            mutableVector2.IsEnabledMessage(mutableVector2.ColorUtils, this.Messages_gKt);
        }
        try {
            int i2 = WhenMappings.$EnumSwitchMapping$0[p1.ordinal()];
            if (i2 == 1 || i2 == 2) {
                MutableVector<PointerEventHandlerCoroutine<?>> mutableVector3 = this.ColorUtilsCompanion;
                int i3 = mutableVector3.ColorUtils;
                if (i3 > 0) {
                    PointerEventHandlerCoroutine<?>[] pointerEventHandlerCoroutineArr = mutableVector3.IsEnabledMessage;
                    int i4 = 0;
                    do {
                        pointerEventHandlerCoroutineArr[i4].IsEnabledMessageCompanion(p0, p1);
                        i4++;
                    } while (i4 < i3);
                }
            } else if (i2 == 3 && (i = (mutableVector = this.ColorUtilsCompanion).ColorUtils) > 0) {
                int i5 = i - 1;
                PointerEventHandlerCoroutine<?>[] pointerEventHandlerCoroutineArr2 = mutableVector.IsEnabledMessage;
                do {
                    pointerEventHandlerCoroutineArr2[i5].IsEnabledMessageCompanion(p0, p1);
                    i5--;
                } while (i5 >= 0);
            }
        } finally {
            this.ColorUtilsCompanion.FlutterError();
        }
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputScope
    public final <R> Object FlutterError(Function2<? super AwaitPointerEventScope, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super R> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.WakelockPlusApi();
        CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        final PointerEventHandlerCoroutine<?> pointerEventHandlerCoroutine = new PointerEventHandlerCoroutine<>(cancellableContinuationImpl2);
        synchronized (this.Messages_gKt) {
            this.Messages_gKt.FlutterError(pointerEventHandlerCoroutine);
            Continuation<Unit> continuationCreateCoroutine = ContinuationKt.createCoroutine(function2, pointerEventHandlerCoroutine, pointerEventHandlerCoroutine);
            Result.Companion companion = Result.INSTANCE;
            continuationCreateCoroutine.resumeWith(Result.m1872constructorimpl(Unit.INSTANCE));
            Unit unit = Unit.INSTANCE;
        }
        cancellableContinuationImpl2.FlutterError((Function1<? super Throwable, Unit>) new Function1<Throwable, Unit>() { // from class: androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$awaitPointerEventScope$2$2
            public final void IsEnabledMessageCompanion(Throwable th) {
                SuspendingPointerInputModifierNodeImpl.PointerEventHandlerCoroutine<R> pointerEventHandlerCoroutine2 = pointerEventHandlerCoroutine;
                CancellableContinuation<? super PointerEvent> cancellableContinuation = pointerEventHandlerCoroutine2.WakelockPlusApiCompanion;
                if (cancellableContinuation != null) {
                    cancellableContinuation.IsEnabledMessageCompanion(th);
                }
                pointerEventHandlerCoroutine2.WakelockPlusApiCompanion = null;
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Throwable th) {
                IsEnabledMessageCompanion(th);
                return Unit.INSTANCE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
        Object objToggleMessageCompanion = cancellableContinuationImpl.ToggleMessageCompanion();
        if (objToggleMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objToggleMessageCompanion;
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ long IsEnabledMessage(float f) {
        return Density.CC.ColorUtilsCompanion(this, f);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public final /* synthetic */ long FlutterError(float f) {
        return FontScaling.CC.ColorUtilsCompanion(this, f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ long d_(long j) {
        return Density.CC.IsEnabledMessageCompanion((Density) this, j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ float IsEnabledMessageCompanion(float f) {
        return Density.CC.IsEnabledMessageCompanion(this, f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ float ColorUtils(long j) {
        return Density.CC.IsEnabledMessage((Density) this, j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ long c_(long j) {
        return Density.CC.ColorUtils((Density) this, j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ float a_(int i) {
        return Density.CC.IsEnabledMessageCompanion((Density) this, i);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ float ColorUtilsCompanion(float f) {
        return Density.CC.ColorUtils(this, f);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public final /* synthetic */ float b_(long j) {
        return FontScaling.CC.IsEnabledMessageCompanion(this, j);
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final /* synthetic */ boolean WakelockPlusApi() {
        return PointerInputModifierNode.CC.ColorUtils();
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputScope
    public final void ColorUtils(boolean z) {
        this.ToggleMessage = z;
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ int ColorUtils(float f) {
        return Density.CC.IsEnabledMessage(this, f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final /* synthetic */ int a_(long j) {
        return Density.CC.FlutterError(this, j);
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PointerEventPass.values().length];
            try {
                iArr[PointerEventPass.Initial.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PointerEventPass.Final.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PointerEventPass.Main.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final /* synthetic */ boolean k_() {
        return PointerInputModifierNode.CC.ColorUtilsCompanion();
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputScope
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final long getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
