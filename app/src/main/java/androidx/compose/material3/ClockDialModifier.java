package androidx.compose.material3;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Landroidx/compose/material3/ClockDialModifier;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/material3/ClockDialNode;", "Landroidx/compose/material3/TimePickerState;", "p0", "", "p1", "<init>", "(Landroidx/compose/material3/TimePickerState;Z)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Z", "ColorUtilsCompanion", "Landroidx/compose/material3/TimePickerState;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ClockDialModifier extends ModifierNodeElement<ClockDialNode> {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final TimePickerState IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final boolean ColorUtilsCompanion;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* bridge */ /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        ClockDialNode clockDialNode = (ClockDialNode) node;
        TimePickerState timePickerState = this.IsEnabledMessage;
        boolean z = this.ColorUtilsCompanion;
        clockDialNode.ToggleMessage = timePickerState;
        clockDialNode.ColorUtils = z;
    }

    public ClockDialModifier(TimePickerState timePickerState, boolean z) {
        this.IsEnabledMessage = timePickerState;
        this.ColorUtilsCompanion = z;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new ClockDialNode(this.IsEnabledMessage, this.ColorUtilsCompanion);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ClockDialModifier(IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(", ColorUtilsCompanion=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (this.IsEnabledMessage.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof ClockDialModifier)) {
            return false;
        }
        ClockDialModifier clockDialModifier = (ClockDialModifier) p0;
        return Intrinsics.areEqual(this.IsEnabledMessage, clockDialModifier.IsEnabledMessage) && this.ColorUtilsCompanion == clockDialModifier.ColorUtilsCompanion;
    }
}
