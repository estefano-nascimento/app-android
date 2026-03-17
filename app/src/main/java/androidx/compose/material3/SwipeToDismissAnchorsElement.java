package androidx.compose.material3;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0010\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Landroidx/compose/material3/SwipeToDismissAnchorsElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/material3/SwipeToDismissAnchorsNode;", "Landroidx/compose/material3/SwipeToDismissBoxState;", "p0", "", "p1", "p2", "<init>", "(Landroidx/compose/material3/SwipeToDismissBoxState;ZZ)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "ColorUtils", "Z", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "FlutterError", "Landroidx/compose/material3/SwipeToDismissBoxState;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class SwipeToDismissAnchorsElement extends ModifierNodeElement<SwipeToDismissAnchorsNode> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final boolean ColorUtils;
    private final SwipeToDismissBoxState FlutterError;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* bridge */ /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        SwipeToDismissAnchorsNode swipeToDismissAnchorsNode = (SwipeToDismissAnchorsNode) node;
        swipeToDismissAnchorsNode.ColorUtils = this.FlutterError;
        swipeToDismissAnchorsNode.ColorUtilsCompanion = this.ColorUtils;
        swipeToDismissAnchorsNode.IsEnabledMessage = this.IsEnabledMessageCompanion;
    }

    public SwipeToDismissAnchorsElement(SwipeToDismissBoxState swipeToDismissBoxState, boolean z, boolean z2) {
        this.FlutterError = swipeToDismissBoxState;
        this.ColorUtils = z;
        this.IsEnabledMessageCompanion = z2;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        Intrinsics.checkNotNull(p0, "");
        SwipeToDismissAnchorsElement swipeToDismissAnchorsElement = (SwipeToDismissAnchorsElement) p0;
        return Intrinsics.areEqual(this.FlutterError, swipeToDismissAnchorsElement.FlutterError) && this.ColorUtils == swipeToDismissAnchorsElement.ColorUtils && this.IsEnabledMessageCompanion == swipeToDismissAnchorsElement.IsEnabledMessageCompanion;
    }

    public final int hashCode() {
        int iHashCode = this.FlutterError.hashCode();
        return (((iHashCode * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtils)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessageCompanion);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new SwipeToDismissAnchorsNode(this.FlutterError, this.ColorUtils, this.IsEnabledMessageCompanion);
    }
}
