package androidx.compose.foundation.lazy;

import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0004\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016"}, d2 = {"Landroidx/compose/foundation/lazy/ParentSizeElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/lazy/ParentSizeNode;", "", "p0", "Landroidx/compose/runtime/State;", "", "p1", "p2", "", "p3", "<init>", "(FLandroidx/compose/runtime/State;Landroidx/compose/runtime/State;Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessage", "Landroidx/compose/runtime/State;", "FlutterError", "IsEnabledMessageCompanion", "Ljava/lang/String;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ParentSizeElement extends ModifierNodeElement<ParentSizeNode> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final State<Integer> ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion */
    private final float IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final State<Integer> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String ColorUtils;

    public /* synthetic */ ParentSizeElement(float f, State state, State state2, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, (i & 2) != 0 ? null : state, (i & 4) != 0 ? null : state2, str);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* bridge */ /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        ParentSizeNode parentSizeNode = (ParentSizeNode) node;
        parentSizeNode.IsEnabledMessageCompanion = this.IsEnabledMessage;
        parentSizeNode.ColorUtils = this.ColorUtilsCompanion;
        parentSizeNode.ColorUtilsCompanion = this.FlutterError;
    }

    private ParentSizeElement(float f, State<Integer> state, State<Integer> state2, String str) {
        this.IsEnabledMessage = f;
        this.ColorUtilsCompanion = state;
        this.FlutterError = state2;
        this.ColorUtils = str;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof ParentSizeElement)) {
            return false;
        }
        ParentSizeElement parentSizeElement = (ParentSizeElement) p0;
        return this.IsEnabledMessage == parentSizeElement.IsEnabledMessage && Intrinsics.areEqual(this.ColorUtilsCompanion, parentSizeElement.ColorUtilsCompanion) && Intrinsics.areEqual(this.FlutterError, parentSizeElement.FlutterError);
    }

    public final int hashCode() {
        State<Integer> state = this.ColorUtilsCompanion;
        int iHashCode = state != null ? state.hashCode() : 0;
        State<Integer> state2 = this.FlutterError;
        return (((iHashCode * 31) + (state2 != null ? state2.hashCode() : 0)) * 31) + Float.floatToIntBits(this.IsEnabledMessage);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new ParentSizeNode(this.IsEnabledMessage, this.ColorUtilsCompanion, this.FlutterError);
    }
}
