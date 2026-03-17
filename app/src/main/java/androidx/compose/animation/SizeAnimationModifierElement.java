package androidx.compose.animation;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.unit.IntSize;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÖ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R/\u0010\u0018\u001a \u0012\t\u0012\u00070\u000f¢\u0006\u0002\b\u0014\u0012\t\u0012\u00070\u000f¢\u0006\u0002\b\u0014\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00138\u0006¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Landroidx/compose/animation/SizeAnimationModifierElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/animation/SizeAnimationModifierNode;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "Landroidx/compose/ui/unit/IntSize;", "ColorUtils", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "ColorUtilsCompanion", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "", "FlutterError", "Lkotlin/jvm/functions/Function2;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class SizeAnimationModifierElement extends ModifierNodeElement<SizeAnimationModifierNode> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FiniteAnimationSpec<IntSize> ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function2<IntSize, IntSize, Unit> IsEnabledMessage;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* bridge */ /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        SizeAnimationModifierNode sizeAnimationModifierNode = (SizeAnimationModifierNode) node;
        sizeAnimationModifierNode.ColorUtils = this.ColorUtilsCompanion;
        sizeAnimationModifierNode.FlutterError = this.IsEnabledMessage;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new SizeAnimationModifierNode(this.ColorUtilsCompanion, this.IsEnabledMessage);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SizeAnimationModifierElement(ColorUtilsCompanion=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = this.ColorUtilsCompanion.hashCode();
        Function2<IntSize, IntSize, Unit> function2 = this.IsEnabledMessage;
        return (iHashCode * 31) + (function2 == null ? 0 : function2.hashCode());
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof SizeAnimationModifierElement)) {
            return false;
        }
        SizeAnimationModifierElement sizeAnimationModifierElement = (SizeAnimationModifierElement) p0;
        return Intrinsics.areEqual(this.ColorUtilsCompanion, sizeAnimationModifierElement.ColorUtilsCompanion) && Intrinsics.areEqual(this.IsEnabledMessage, sizeAnimationModifierElement.IsEnabledMessage);
    }
}
