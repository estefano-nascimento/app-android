package androidx.compose.ui.draw;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.ScaleFactorKt;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSizeKt;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BA\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0012H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u001a\u001a\u00020\u0019*\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0016\u0010\u001a\u001a\u00020\u0006*\u00020\u001cH\u0002ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001dJ\u0016\u0010\u001e\u001a\u00020\u0006*\u00020\u001cH\u0002ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001dJ#\u0010\u0013\u001a\u00020!*\u00020\u001f2\u0006\u0010\u0005\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020!H\u0016¢\u0006\u0004\b\u0013\u0010\"J#\u0010#\u001a\u00020!*\u00020\u001f2\u0006\u0010\u0005\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010\"J&\u0010'\u001a\u00020&*\u00020$2\u0006\u0010\u0005\u001a\u00020%2\u0006\u0010\u0007\u001a\u00020\u0012H\u0016ø\u0001\u0000¢\u0006\u0004\b'\u0010(J#\u0010\u001a\u001a\u00020!*\u00020\u001f2\u0006\u0010\u0005\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020!H\u0016¢\u0006\u0004\b\u001a\u0010\"J#\u0010\u001e\u001a\u00020!*\u00020\u001f2\u0006\u0010\u0005\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020!H\u0016¢\u0006\u0004\b\u001e\u0010\"R\u0016\u0010#\u001a\u00020\b8\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b'\u0010)R\u0016\u0010\u0013\u001a\u00020\f8\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u001a\u0010*R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u000e8\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0013\u0010+R\u0016\u0010\u001a\u001a\u00020\n8\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u001e\u0010,R\u0016\u0010'\u001a\u00020\u00048\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b#\u0010-R\u0014\u00100\u001a\u00020\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0016\u00103\u001a\u00020\u00068\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00104\u001a\u00020\u00068CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010/\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/draw/PainterNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/graphics/painter/Painter;", "p0", "", "p1", "Landroidx/compose/ui/Alignment;", "p2", "Landroidx/compose/ui/layout/ContentScale;", "p3", "", "p4", "Landroidx/compose/ui/graphics/ColorFilter;", "p5", "<init>", "(Landroidx/compose/ui/graphics/painter/Painter;ZLandroidx/compose/ui/Alignment;Landroidx/compose/ui/layout/ContentScale;FLandroidx/compose/ui/graphics/ColorFilter;)V", "Landroidx/compose/ui/unit/Constraints;", "FlutterError", "(J)J", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)V", "Landroidx/compose/ui/geometry/Size;", "(J)Z", "ColorUtilsCompanion", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Landroidx/compose/ui/layout/IntrinsicMeasurable;I)I", "ColorUtils", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessage", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/Alignment;", CoreConstants.Wrapper.Type.FLUTTER, "Landroidx/compose/ui/graphics/ColorFilter;", "Landroidx/compose/ui/layout/ContentScale;", "Landroidx/compose/ui/graphics/painter/Painter;", "h_", "()Z", "ToggleMessageCompanion", "Messages_gKt", "Z", "WakelockPlusApi", "ToggleMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class PainterNode extends Modifier.Node implements LayoutModifierNode, DrawModifierNode {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    Painter IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    ContentScale IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    ColorFilter ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    Alignment ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    float FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    boolean WakelockPlusApi;

    @Override // androidx.compose.ui.Modifier.Node
    public final boolean h_() {
        return false;
    }

    public PainterNode(Painter painter, boolean z, Alignment alignment, ContentScale contentScale, float f, ColorFilter colorFilter) {
        this.IsEnabledMessage = painter;
        this.WakelockPlusApi = z;
        this.ColorUtils = alignment;
        this.IsEnabledMessageCompanion = contentScale;
        this.FlutterError = f;
        this.ColorUtilsCompanion = colorFilter;
    }

    private final boolean IsEnabledMessageCompanion() {
        if (this.WakelockPlusApi) {
            long flutterError = this.IsEnabledMessage.getFlutterError();
            Size.Companion companion = Size.INSTANCE;
            if (flutterError != Size.Companion.IsEnabledMessage()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult IsEnabledMessage(MeasureScope measureScope, Measurable measurable, long j) {
        final Placeable placeableColorUtilsCompanion = measurable.ColorUtilsCompanion(FlutterError(j));
        return measureScope.IsEnabledMessage(placeableColorUtilsCompanion.Messages_gKt, placeableColorUtilsCompanion.IsEnabledMessage, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.ui.draw.PainterNode$measure$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                IsEnabledMessageCompanion(placementScope);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion(Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.IsEnabledMessage(placementScope, placeableColorUtilsCompanion, 0, 0);
            }

            {
                super(1);
            }
        });
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (IsEnabledMessageCompanion()) {
            long jFlutterError = FlutterError(ConstraintsKt.IsEnabledMessage(0, i, 7));
            return Math.max(Constraints.WakelockPlusApi(jFlutterError), intrinsicMeasurable.IsEnabledMessageCompanion(i));
        }
        return intrinsicMeasurable.IsEnabledMessageCompanion(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (IsEnabledMessageCompanion()) {
            long jFlutterError = FlutterError(ConstraintsKt.IsEnabledMessage(0, i, 7));
            return Math.max(Constraints.WakelockPlusApi(jFlutterError), intrinsicMeasurable.ColorUtils(i));
        }
        return intrinsicMeasurable.ColorUtils(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (IsEnabledMessageCompanion()) {
            long jFlutterError = FlutterError(ConstraintsKt.IsEnabledMessage(i, 0, 13));
            return Math.max(Constraints.ToggleMessage(jFlutterError), intrinsicMeasurable.IsEnabledMessage(i));
        }
        return intrinsicMeasurable.IsEnabledMessage(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (IsEnabledMessageCompanion()) {
            long jFlutterError = FlutterError(ConstraintsKt.IsEnabledMessage(i, 0, 13));
            return Math.max(Constraints.ToggleMessage(jFlutterError), intrinsicMeasurable.ColorUtilsCompanion(i));
        }
        return intrinsicMeasurable.ColorUtilsCompanion(i);
    }

    private final long FlutterError(long p0) {
        int iWakelockPlusApi;
        int iToggleMessage;
        float fIsEnabledMessage;
        float fFlutterError;
        boolean z = false;
        boolean z2 = Constraints.ColorUtils(p0) && Constraints.FlutterError(p0);
        if (Constraints.ToggleMessageCompanion(p0) && Constraints.IsEnabledMessage(p0)) {
            z = true;
        }
        if ((!IsEnabledMessageCompanion() && z2) || z) {
            return Constraints.IsEnabledMessageCompanion(p0, Constraints.WakelockPlusApiCompanion(p0), 0, Constraints.Messages_gKt(p0), 0, 10);
        }
        long flutterError = this.IsEnabledMessage.getFlutterError();
        if (ColorUtilsCompanion(flutterError)) {
            iWakelockPlusApi = MathKt.roundToInt(Size.IsEnabledMessage(flutterError));
        } else {
            iWakelockPlusApi = Constraints.WakelockPlusApi(p0);
        }
        if (IsEnabledMessageCompanion(flutterError)) {
            iToggleMessage = MathKt.roundToInt(Size.FlutterError(flutterError));
        } else {
            iToggleMessage = Constraints.ToggleMessage(p0);
        }
        long jColorUtils = SizeKt.ColorUtils(ConstraintsKt.ColorUtilsCompanion(p0, iWakelockPlusApi), ConstraintsKt.ColorUtils(p0, iToggleMessage));
        if (IsEnabledMessageCompanion()) {
            if (!ColorUtilsCompanion(this.IsEnabledMessage.getFlutterError())) {
                fIsEnabledMessage = Size.IsEnabledMessage(jColorUtils);
            } else {
                fIsEnabledMessage = Size.IsEnabledMessage(this.IsEnabledMessage.getFlutterError());
            }
            if (!IsEnabledMessageCompanion(this.IsEnabledMessage.getFlutterError())) {
                fFlutterError = Size.FlutterError(jColorUtils);
            } else {
                fFlutterError = Size.FlutterError(this.IsEnabledMessage.getFlutterError());
            }
            long jColorUtils2 = SizeKt.ColorUtils(fIsEnabledMessage, fFlutterError);
            if (Size.IsEnabledMessage(jColorUtils) != 0.0f && Size.FlutterError(jColorUtils) != 0.0f) {
                jColorUtils = ScaleFactorKt.IsEnabledMessageCompanion(jColorUtils2, this.IsEnabledMessageCompanion.ColorUtils(jColorUtils2, jColorUtils));
            } else {
                Size.Companion companion = Size.INSTANCE;
                jColorUtils = Size.Companion.IsEnabledMessageCompanion();
            }
        }
        return Constraints.IsEnabledMessageCompanion(p0, ConstraintsKt.ColorUtilsCompanion(p0, MathKt.roundToInt(Size.IsEnabledMessage(jColorUtils))), 0, ConstraintsKt.ColorUtils(p0, MathKt.roundToInt(Size.FlutterError(jColorUtils))), 0, 10);
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void IsEnabledMessageCompanion(ContentDrawScope contentDrawScope) {
        float fIsEnabledMessage;
        float fFlutterError;
        long jIsEnabledMessageCompanion;
        long flutterError = this.IsEnabledMessage.getFlutterError();
        if (ColorUtilsCompanion(flutterError)) {
            fIsEnabledMessage = Size.IsEnabledMessage(flutterError);
        } else {
            fIsEnabledMessage = Size.IsEnabledMessage(contentDrawScope.ToggleMessageCompanion());
        }
        if (IsEnabledMessageCompanion(flutterError)) {
            fFlutterError = Size.FlutterError(flutterError);
        } else {
            fFlutterError = Size.FlutterError(contentDrawScope.ToggleMessageCompanion());
        }
        long jColorUtils = SizeKt.ColorUtils(fIsEnabledMessage, fFlutterError);
        if (Size.IsEnabledMessage(contentDrawScope.ToggleMessageCompanion()) != 0.0f && Size.FlutterError(contentDrawScope.ToggleMessageCompanion()) != 0.0f) {
            jIsEnabledMessageCompanion = ScaleFactorKt.IsEnabledMessageCompanion(jColorUtils, this.IsEnabledMessageCompanion.ColorUtils(jColorUtils, contentDrawScope.ToggleMessageCompanion()));
        } else {
            Size.Companion companion = Size.INSTANCE;
            jIsEnabledMessageCompanion = Size.Companion.IsEnabledMessageCompanion();
        }
        long j = jIsEnabledMessageCompanion;
        long jFlutterError = this.ColorUtils.FlutterError(IntSizeKt.FlutterError(MathKt.roundToInt(Size.IsEnabledMessage(j)), MathKt.roundToInt(Size.FlutterError(j))), IntSizeKt.FlutterError(MathKt.roundToInt(Size.IsEnabledMessage(contentDrawScope.ToggleMessageCompanion())), MathKt.roundToInt(Size.FlutterError(contentDrawScope.ToggleMessageCompanion()))), contentDrawScope.ToggleMessage());
        float fColorUtilsCompanion = IntOffset.ColorUtilsCompanion(jFlutterError);
        float fToggleMessageCompanion = IntOffset.ToggleMessageCompanion(jFlutterError);
        ContentDrawScope contentDrawScope2 = contentDrawScope;
        contentDrawScope2.getFlutterError().getColorUtils().IsEnabledMessage(fColorUtilsCompanion, fToggleMessageCompanion);
        this.IsEnabledMessage.ColorUtils(contentDrawScope2, j, this.FlutterError, this.ColorUtilsCompanion);
        contentDrawScope2.getFlutterError().getColorUtils().IsEnabledMessage(-fColorUtilsCompanion, -fToggleMessageCompanion);
        contentDrawScope.FlutterError();
    }

    private static boolean ColorUtilsCompanion(long j) {
        Size.Companion companion = Size.INSTANCE;
        if (!Size.IsEnabledMessageCompanion(j, Size.Companion.IsEnabledMessage())) {
            float fIsEnabledMessage = Size.IsEnabledMessage(j);
            if (!Float.isInfinite(fIsEnabledMessage) && !Float.isNaN(fIsEnabledMessage)) {
                return true;
            }
        }
        return false;
    }

    private static boolean IsEnabledMessageCompanion(long j) {
        Size.Companion companion = Size.INSTANCE;
        if (!Size.IsEnabledMessageCompanion(j, Size.Companion.IsEnabledMessage())) {
            float fFlutterError = Size.FlutterError(j);
            if (!Float.isInfinite(fFlutterError) && !Float.isNaN(fFlutterError)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PainterModifier(painter=");
        sb.append(this.IsEnabledMessage);
        sb.append(", sizeToIntrinsics=");
        sb.append(this.WakelockPlusApi);
        sb.append(", alignment=");
        sb.append(this.ColorUtils);
        sb.append(", alpha=");
        sb.append(this.FlutterError);
        sb.append(", colorFilter=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(')');
        return sb.toString();
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final /* synthetic */ void ColorUtilsCompanion() {
        DrawModifierNode.CC.IsEnabledMessageCompanion();
    }
}
