package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÖ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u000f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016R\u0017\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/MarqueeModifierElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/MarqueeModifierNode;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/foundation/MarqueeAnimationMode;", "ColorUtilsCompanion", "I", "FlutterError", "IsEnabledMessageCompanion", "IsEnabledMessage", "ColorUtils", "Landroidx/compose/foundation/MarqueeSpacing;", "Landroidx/compose/foundation/MarqueeSpacing;", "Landroidx/compose/ui/unit/Dp;", "WakelockPlusApiCompanion", CoreConstants.Wrapper.Type.FLUTTER}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class MarqueeModifierElement extends ModifierNodeElement<MarqueeModifierNode> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MarqueeSpacing ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;
    private final int IsEnabledMessageCompanion;
    private final float WakelockPlusApiCompanion;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        MarqueeModifierNode marqueeModifierNode = (MarqueeModifierNode) node;
        int i = this.IsEnabledMessage;
        int i2 = this.FlutterError;
        int i3 = this.IsEnabledMessageCompanion;
        int i4 = this.ColorUtilsCompanion;
        MarqueeSpacing marqueeSpacing = this.ColorUtils;
        float f = this.WakelockPlusApiCompanion;
        marqueeModifierNode.FlutterError(marqueeSpacing);
        marqueeModifierNode.ColorUtils(i2);
        if (marqueeModifierNode.WakelockPlusApiCompanion == i && marqueeModifierNode.ColorUtilsCompanion == i3 && marqueeModifierNode.ToggleMessage == i4 && Dp.ColorUtils(marqueeModifierNode.WakelockPlusApiCompanionExternalSyntheticLambda1, f)) {
            return;
        }
        marqueeModifierNode.WakelockPlusApiCompanion = i;
        marqueeModifierNode.ColorUtilsCompanion = i3;
        marqueeModifierNode.ToggleMessage = i4;
        marqueeModifierNode.WakelockPlusApiCompanionExternalSyntheticLambda1 = f;
        marqueeModifierNode.ColorUtils();
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new MarqueeModifierNode(this.IsEnabledMessage, this.FlutterError, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, this.ColorUtils, this.WakelockPlusApiCompanion, null);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MarqueeModifierElement(IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(", FlutterError=");
        sb.append((Object) MarqueeAnimationMode.FlutterError(this.FlutterError));
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", ColorUtilsCompanion=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", ColorUtils=");
        sb.append(this.ColorUtils);
        sb.append(", WakelockPlusApiCompanion=");
        sb.append((Object) Dp.ColorUtilsCompanion(this.WakelockPlusApiCompanion));
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (((((((((this.IsEnabledMessage * 31) + MarqueeAnimationMode.ColorUtils(this.FlutterError)) * 31) + this.IsEnabledMessageCompanion) * 31) + this.ColorUtilsCompanion) * 31) + this.ColorUtils.hashCode()) * 31) + Dp.IsEnabledMessage(this.WakelockPlusApiCompanion);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof MarqueeModifierElement)) {
            return false;
        }
        MarqueeModifierElement marqueeModifierElement = (MarqueeModifierElement) p0;
        return this.IsEnabledMessage == marqueeModifierElement.IsEnabledMessage && MarqueeAnimationMode.ColorUtilsCompanion(this.FlutterError, marqueeModifierElement.FlutterError) && this.IsEnabledMessageCompanion == marqueeModifierElement.IsEnabledMessageCompanion && this.ColorUtilsCompanion == marqueeModifierElement.ColorUtilsCompanion && Intrinsics.areEqual(this.ColorUtils, marqueeModifierElement.ColorUtils) && Dp.ColorUtils(this.WakelockPlusApiCompanion, marqueeModifierElement.WakelockPlusApiCompanion);
    }
}
