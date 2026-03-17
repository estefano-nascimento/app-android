package androidx.compose.material3;

import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutAwareModifierNode;
import androidx.compose.ui.node.PointerInputModifierNode;
import androidx.compose.ui.unit.IntSizeKt;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ*\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0010H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R\u0016\u0010\u0012\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0014\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001dR\u0014\u0010\u0019\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0016\u0010 \u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/material3/ClockDialNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/PointerInputModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/node/LayoutAwareModifierNode;", "Landroidx/compose/material3/TimePickerState;", "p0", "", "p1", "<init>", "(Landroidx/compose/material3/TimePickerState;Z)V", "", "ToggleMessageCompanion", "()V", "Landroidx/compose/ui/input/pointer/PointerEvent;", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "Landroidx/compose/ui/unit/IntSize;", "p2", "IsEnabledMessage", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "ColorUtilsCompanion", "(J)V", "Z", "ColorUtils", "", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "FlutterError", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "Messages_gKt", "Landroidx/compose/material3/TimePickerState;", "ToggleMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ClockDialNode extends DelegatingNode implements PointerInputModifierNode, CompositionLocalConsumerModifierNode, LayoutAwareModifierNode {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    TimePickerState ToggleMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    boolean ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private float ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private float IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final SuspendingPointerInputModifierNode IsEnabledMessageCompanion = (SuspendingPointerInputModifierNode) ColorUtils(SuspendingPointerInputFilterKt.IsEnabledMessage(new ClockDialNode$pointerInputTapNode$1(this, null)));

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SuspendingPointerInputModifierNode FlutterError = (SuspendingPointerInputModifierNode) ColorUtils(SuspendingPointerInputFilterKt.IsEnabledMessage(new ClockDialNode$pointerInputDragNode$1(this, null)));

    public ClockDialNode(TimePickerState timePickerState, boolean z) {
        this.ToggleMessage = timePickerState;
        this.ColorUtils = z;
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    public final void ColorUtilsCompanion(long p0) {
        this.ToggleMessage.ColorUtilsCompanion(IntSizeKt.IsEnabledMessage(p0));
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void IsEnabledMessage(PointerEvent p0, PointerEventPass p1, long p2) {
        this.IsEnabledMessageCompanion.IsEnabledMessage(p0, p1, p2);
        this.FlutterError.IsEnabledMessage(p0, p1, p2);
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void ToggleMessageCompanion() {
        this.IsEnabledMessageCompanion.ToggleMessageCompanion();
        this.FlutterError.ToggleMessageCompanion();
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final /* synthetic */ boolean WakelockPlusApi() {
        return PointerInputModifierNode.CC.ColorUtils();
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final /* synthetic */ void WakelockPlusApiCompanion() {
        PointerInputModifierNode.CC.ColorUtilsCompanion(this);
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    public final /* synthetic */ void ColorUtilsCompanion(LayoutCoordinates layoutCoordinates) {
        LayoutAwareModifierNode.CC.ColorUtilsCompanion();
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final /* synthetic */ void Messages_gKt() {
        PointerInputModifierNode.CC.IsEnabledMessageCompanion(this);
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final /* synthetic */ boolean k_() {
        return PointerInputModifierNode.CC.ColorUtilsCompanion();
    }
}
