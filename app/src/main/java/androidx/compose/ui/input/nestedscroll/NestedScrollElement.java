package androidx.compose.ui.input.nestedscroll;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0004\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Landroidx/compose/ui/input/nestedscroll/NestedScrollElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollNode;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "p0", "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "p1", "<init>", "(Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "IsEnabledMessageCompanion", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "ColorUtilsCompanion", "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class NestedScrollElement extends ModifierNodeElement<NestedScrollNode> {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final NestedScrollDispatcher ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final NestedScrollConnection ColorUtilsCompanion;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        NestedScrollNode nestedScrollNode = (NestedScrollNode) node;
        NestedScrollConnection nestedScrollConnection = this.ColorUtilsCompanion;
        NestedScrollDispatcher nestedScrollDispatcher = this.ColorUtils;
        nestedScrollNode.ColorUtilsCompanion = nestedScrollConnection;
        if (nestedScrollNode.FlutterError.FlutterError == nestedScrollNode) {
            nestedScrollNode.FlutterError.FlutterError = null;
        }
        if (nestedScrollDispatcher == null) {
            nestedScrollNode.FlutterError = new NestedScrollDispatcher();
        } else if (!Intrinsics.areEqual(nestedScrollDispatcher, nestedScrollNode.FlutterError)) {
            nestedScrollNode.FlutterError = nestedScrollDispatcher;
        }
        if (nestedScrollNode.getToggleMessage()) {
            nestedScrollNode.IsEnabledMessageCompanion();
        }
    }

    public NestedScrollElement(NestedScrollConnection nestedScrollConnection, NestedScrollDispatcher nestedScrollDispatcher) {
        this.ColorUtilsCompanion = nestedScrollConnection;
        this.ColorUtils = nestedScrollDispatcher;
    }

    public final int hashCode() {
        int iHashCode = this.ColorUtilsCompanion.hashCode();
        NestedScrollDispatcher nestedScrollDispatcher = this.ColorUtils;
        return (iHashCode * 31) + (nestedScrollDispatcher != null ? nestedScrollDispatcher.hashCode() : 0);
    }

    public final boolean equals(Object p0) {
        if (!(p0 instanceof NestedScrollElement)) {
            return false;
        }
        NestedScrollElement nestedScrollElement = (NestedScrollElement) p0;
        return Intrinsics.areEqual(nestedScrollElement.ColorUtilsCompanion, this.ColorUtilsCompanion) && Intrinsics.areEqual(nestedScrollElement.ColorUtils, this.ColorUtils);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new NestedScrollNode(this.ColorUtilsCompanion, this.ColorUtils);
    }
}
