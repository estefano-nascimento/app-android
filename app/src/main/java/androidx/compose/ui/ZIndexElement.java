package androidx.compose.ui;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Landroidx/compose/ui/ZIndexElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/ZIndexNode;", "", "p0", "<init>", "(F)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ZIndexElement extends ModifierNodeElement<ZIndexNode> {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final float ColorUtilsCompanion;

    public ZIndexElement(float f) {
        this.ColorUtilsCompanion = f;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* bridge */ /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        ((ZIndexNode) node).IsEnabledMessageCompanion = this.ColorUtilsCompanion;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new ZIndexNode(this.ColorUtilsCompanion);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ZIndexElement(ColorUtilsCompanion=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.ColorUtilsCompanion);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        return (p0 instanceof ZIndexElement) && Float.compare(this.ColorUtilsCompanion, ((ZIndexElement) p0).ColorUtilsCompanion) == 0;
    }
}
