package androidx.compose.ui.input.key;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÖ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rR\u001f\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000e8\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000e8\u0006¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011"}, d2 = {"Landroidx/compose/ui/input/key/SoftKeyboardInterceptionElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/input/key/InterceptedKeyInputNode;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lkotlin/Function1;", "Landroidx/compose/ui/input/key/KeyEvent;", "FlutterError", "Lkotlin/jvm/functions/Function1;", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class SoftKeyboardInterceptionElement extends ModifierNodeElement<InterceptedKeyInputNode> {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function1<KeyEvent, Boolean> IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function1<KeyEvent, Boolean> IsEnabledMessageCompanion;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* bridge */ /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        InterceptedKeyInputNode interceptedKeyInputNode = (InterceptedKeyInputNode) node;
        interceptedKeyInputNode.ColorUtils = this.IsEnabledMessageCompanion;
        interceptedKeyInputNode.ColorUtilsCompanion = this.IsEnabledMessage;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new InterceptedKeyInputNode(this.IsEnabledMessageCompanion, this.IsEnabledMessage);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SoftKeyboardInterceptionElement(IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        Function1<KeyEvent, Boolean> function1 = this.IsEnabledMessageCompanion;
        int iHashCode = function1 == null ? 0 : function1.hashCode();
        Function1<KeyEvent, Boolean> function12 = this.IsEnabledMessage;
        return (iHashCode * 31) + (function12 != null ? function12.hashCode() : 0);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof SoftKeyboardInterceptionElement)) {
            return false;
        }
        SoftKeyboardInterceptionElement softKeyboardInterceptionElement = (SoftKeyboardInterceptionElement) p0;
        return Intrinsics.areEqual(this.IsEnabledMessageCompanion, softKeyboardInterceptionElement.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.IsEnabledMessage, softKeyboardInterceptionElement.IsEnabledMessage);
    }
}
