package androidx.compose.ui.node;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u00018\u0007¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017"}, d2 = {"Landroidx/compose/ui/node/ForceUpdateElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/Modifier$Node;", "p0", "<init>", "(Landroidx/compose/ui/node/ModifierNodeElement;)V", "IsEnabledMessage", "()Landroidx/compose/ui/Modifier$Node;", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "", "ColorUtilsCompanion", "(Landroidx/compose/ui/Modifier$Node;)V", "Landroidx/compose/ui/node/ModifierNodeElement;", "IsEnabledMessageCompanion", "()Landroidx/compose/ui/node/ModifierNodeElement;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class ForceUpdateElement extends ModifierNodeElement<Modifier.Node> {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ModifierNodeElement<?> IsEnabledMessageCompanion;

    public ForceUpdateElement(ModifierNodeElement<?> modifierNodeElement) {
        this.IsEnabledMessageCompanion = modifierNodeElement;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node IsEnabledMessage() {
        throw new IllegalStateException("Shouldn't be called");
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void ColorUtilsCompanion(Modifier.Node p0) {
        throw new IllegalStateException("Shouldn't be called");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ForceUpdateElement(IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return this.IsEnabledMessageCompanion.hashCode();
    }

    public final ModifierNodeElement<?> IsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        return (p0 instanceof ForceUpdateElement) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((ForceUpdateElement) p0).IsEnabledMessageCompanion);
    }
}
