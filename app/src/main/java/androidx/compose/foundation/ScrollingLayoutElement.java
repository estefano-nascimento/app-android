package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\u00058\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0013\u001a\u00020\u00058\u0006¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0010\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Landroidx/compose/foundation/ScrollingLayoutElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/ScrollingLayoutNode;", "Landroidx/compose/foundation/ScrollState;", "p0", "", "p1", "p2", "<init>", "(Landroidx/compose/foundation/ScrollState;ZZ)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "IsEnabledMessageCompanion", "Z", "ColorUtils", "IsEnabledMessage", "FlutterError", "Landroidx/compose/foundation/ScrollState;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ScrollingLayoutElement extends ModifierNodeElement<ScrollingLayoutNode> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final boolean IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ScrollState IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final boolean ColorUtils;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* bridge */ /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        ScrollingLayoutNode scrollingLayoutNode = (ScrollingLayoutNode) node;
        scrollingLayoutNode.ColorUtils = this.IsEnabledMessageCompanion;
        scrollingLayoutNode.IsEnabledMessageCompanion = this.ColorUtils;
        scrollingLayoutNode.IsEnabledMessage = this.IsEnabledMessage;
    }

    public ScrollingLayoutElement(ScrollState scrollState, boolean z, boolean z2) {
        this.IsEnabledMessageCompanion = scrollState;
        this.ColorUtils = z;
        this.IsEnabledMessage = z2;
    }

    public final int hashCode() {
        int iHashCode = this.IsEnabledMessageCompanion.hashCode();
        return (((iHashCode * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtils)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
    }

    public final boolean equals(Object p0) {
        if (!(p0 instanceof ScrollingLayoutElement)) {
            return false;
        }
        ScrollingLayoutElement scrollingLayoutElement = (ScrollingLayoutElement) p0;
        return Intrinsics.areEqual(this.IsEnabledMessageCompanion, scrollingLayoutElement.IsEnabledMessageCompanion) && this.ColorUtils == scrollingLayoutElement.ColorUtils && this.IsEnabledMessage == scrollingLayoutElement.IsEnabledMessage;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new ScrollingLayoutNode(this.IsEnabledMessageCompanion, this.ColorUtils, this.IsEnabledMessage);
    }
}
