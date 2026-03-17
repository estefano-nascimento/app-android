package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0017\u001a\u00020\u00058\u0006¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0015\u001a\u00020\u00078\u0006¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00038\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/BorderModifierNodeElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/BorderModifierNode;", "Landroidx/compose/ui/unit/Dp;", "p0", "Landroidx/compose/ui/graphics/Brush;", "p1", "Landroidx/compose/ui/graphics/Shape;", "p2", "<init>", "(FLandroidx/compose/ui/graphics/Brush;Landroidx/compose/ui/graphics/Shape;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/graphics/Brush;", "FlutterError", "Landroidx/compose/ui/graphics/Shape;", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class BorderModifierNodeElement extends ModifierNodeElement<BorderModifierNode> {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Shape IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final float ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Brush FlutterError;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        BorderModifierNode borderModifierNode = (BorderModifierNode) node;
        float f = this.ColorUtilsCompanion;
        if (!Dp.ColorUtils(borderModifierNode.FlutterError, f)) {
            borderModifierNode.FlutterError = f;
            borderModifierNode.IsEnabledMessageCompanion.FlutterError();
        }
        Brush brush = this.FlutterError;
        if (!Intrinsics.areEqual(borderModifierNode.IsEnabledMessage, brush)) {
            borderModifierNode.IsEnabledMessage = brush;
            borderModifierNode.IsEnabledMessageCompanion.FlutterError();
        }
        Shape shape = this.IsEnabledMessageCompanion;
        if (Intrinsics.areEqual(borderModifierNode.ColorUtilsCompanion, shape)) {
            return;
        }
        borderModifierNode.ColorUtilsCompanion = shape;
        borderModifierNode.IsEnabledMessageCompanion.FlutterError();
    }

    private BorderModifierNodeElement(float f, Brush brush, Shape shape) {
        this.ColorUtilsCompanion = f;
        this.FlutterError = brush;
        this.IsEnabledMessageCompanion = shape;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new BorderModifierNode(this.ColorUtilsCompanion, this.FlutterError, this.IsEnabledMessageCompanion, null);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BorderModifierNodeElement(ColorUtilsCompanion=");
        sb.append((Object) Dp.ColorUtilsCompanion(this.ColorUtilsCompanion));
        sb.append(", FlutterError=");
        sb.append(this.FlutterError);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (((Dp.IsEnabledMessage(this.ColorUtilsCompanion) * 31) + this.FlutterError.hashCode()) * 31) + this.IsEnabledMessageCompanion.hashCode();
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof BorderModifierNodeElement)) {
            return false;
        }
        BorderModifierNodeElement borderModifierNodeElement = (BorderModifierNodeElement) p0;
        return Dp.ColorUtils(this.ColorUtilsCompanion, borderModifierNodeElement.ColorUtilsCompanion) && Intrinsics.areEqual(this.FlutterError, borderModifierNodeElement.FlutterError) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, borderModifierNodeElement.IsEnabledMessageCompanion);
    }

    public /* synthetic */ BorderModifierNodeElement(float f, Brush brush, Shape shape, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, brush, shape);
    }
}
