package androidx.compose.ui.draw;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.node.DrawModifierNodeKt;
import androidx.compose.ui.node.LayoutModifierNodeKt;
import androidx.compose.ui.node.ModifierNodeElement;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001c\u001a\u00020\u00078\u0006¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001f\u001a\u00020\u000b8\u0006¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\u0006\n\u0004\b \u0010!R\u0011\u0010\u001d\u001a\u00020\t8\u0006¢\u0006\u0006\n\u0004\b\u001c\u0010\"R\u0011\u0010 \u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b\u001f\u0010#R\u0011\u0010&\u001a\u00020\u00058\u0006¢\u0006\u0006\n\u0004\b$\u0010%"}, d2 = {"Landroidx/compose/ui/draw/PainterElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/draw/PainterNode;", "Landroidx/compose/ui/graphics/painter/Painter;", "p0", "", "p1", "Landroidx/compose/ui/Alignment;", "p2", "Landroidx/compose/ui/layout/ContentScale;", "p3", "", "p4", "Landroidx/compose/ui/graphics/ColorFilter;", "p5", "<init>", "(Landroidx/compose/ui/graphics/painter/Painter;ZLandroidx/compose/ui/Alignment;Landroidx/compose/ui/layout/ContentScale;FLandroidx/compose/ui/graphics/ColorFilter;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Landroidx/compose/ui/Alignment;", "IsEnabledMessage", "ColorUtils", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Landroidx/compose/ui/graphics/ColorFilter;", "Landroidx/compose/ui/layout/ContentScale;", "Landroidx/compose/ui/graphics/painter/Painter;", "WakelockPlusApiCompanion", "Z", "ToggleMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class PainterElement extends ModifierNodeElement<PainterNode> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ColorFilter FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Alignment IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ContentScale ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Painter ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final boolean ToggleMessageCompanion;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ void ColorUtilsCompanion(Modifier.Node node) {
        PainterNode painterNode = (PainterNode) node;
        boolean z = painterNode.WakelockPlusApi;
        boolean z2 = this.ToggleMessageCompanion;
        boolean z3 = z != z2 || (z2 && !Size.IsEnabledMessageCompanion(painterNode.IsEnabledMessage.getFlutterError(), this.ColorUtilsCompanion.getFlutterError()));
        painterNode.IsEnabledMessage = this.ColorUtilsCompanion;
        painterNode.WakelockPlusApi = this.ToggleMessageCompanion;
        painterNode.ColorUtils = this.IsEnabledMessage;
        painterNode.IsEnabledMessageCompanion = this.ColorUtils;
        painterNode.FlutterError = this.IsEnabledMessageCompanion;
        painterNode.ColorUtilsCompanion = this.FlutterError;
        if (z3) {
            LayoutModifierNodeKt.IsEnabledMessage(painterNode);
        }
        DrawModifierNodeKt.ColorUtilsCompanion(painterNode);
    }

    public PainterElement(Painter painter, boolean z, Alignment alignment, ContentScale contentScale, float f, ColorFilter colorFilter) {
        this.ColorUtilsCompanion = painter;
        this.ToggleMessageCompanion = z;
        this.IsEnabledMessage = alignment;
        this.ColorUtils = contentScale;
        this.IsEnabledMessageCompanion = f;
        this.FlutterError = colorFilter;
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final /* synthetic */ Modifier.Node IsEnabledMessage() {
        return new PainterNode(this.ColorUtilsCompanion, this.ToggleMessageCompanion, this.IsEnabledMessage, this.ColorUtils, this.IsEnabledMessageCompanion, this.FlutterError);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PainterElement(ColorUtilsCompanion=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", ToggleMessageCompanion=");
        sb.append(this.ToggleMessageCompanion);
        sb.append(", IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(", ColorUtils=");
        sb.append(this.ColorUtils);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", FlutterError=");
        sb.append(this.FlutterError);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = this.ColorUtilsCompanion.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.ToggleMessageCompanion);
        int iHashCode2 = this.IsEnabledMessage.hashCode();
        int iHashCode3 = this.ColorUtils.hashCode();
        int iFloatToIntBits = Float.floatToIntBits(this.IsEnabledMessageCompanion);
        ColorFilter colorFilter = this.FlutterError;
        return (((((((((iHashCode * 31) + iM) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iFloatToIntBits) * 31) + (colorFilter == null ? 0 : colorFilter.hashCode());
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof PainterElement)) {
            return false;
        }
        PainterElement painterElement = (PainterElement) p0;
        return Intrinsics.areEqual(this.ColorUtilsCompanion, painterElement.ColorUtilsCompanion) && this.ToggleMessageCompanion == painterElement.ToggleMessageCompanion && Intrinsics.areEqual(this.IsEnabledMessage, painterElement.IsEnabledMessage) && Intrinsics.areEqual(this.ColorUtils, painterElement.ColorUtils) && Float.compare(this.IsEnabledMessageCompanion, painterElement.IsEnabledMessageCompanion) == 0 && Intrinsics.areEqual(this.FlutterError, painterElement.FlutterError);
    }
}
