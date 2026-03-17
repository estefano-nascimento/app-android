package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.OutlineKt;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.unit.LayoutDirection;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0011\u001a\u00020\u00078\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0013\u001a\u00020\u00038\u0006@\u0007X\u0086\fø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001b\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001b\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000eø\u0001\u0000¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\u001d\u001a\u00020\t8\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u000f\u0010\u001e\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/BackgroundNode;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/graphics/Color;", "p0", "Landroidx/compose/ui/graphics/Brush;", "p1", "", "p2", "Landroidx/compose/ui/graphics/Shape;", "p3", "<init>", "(JLandroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/Shape;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)V", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessage", "Landroidx/compose/ui/graphics/Brush;", "FlutterError", "ColorUtils", "J", "Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/graphics/Outline;", "ToggleMessageCompanion", "Landroidx/compose/ui/graphics/Outline;", "Messages_gKt", "Landroidx/compose/ui/graphics/Shape;", "Landroidx/compose/ui/geometry/Size;", "ToggleMessage", "Landroidx/compose/ui/geometry/Size;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class BackgroundNode extends Modifier.Node implements DrawModifierNode {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    long IsEnabledMessage;
    float ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private LayoutDirection IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    Brush FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    Shape Messages_gKt;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private Shape ToggleMessageCompanion;
    private Size ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private Outline ColorUtils;

    private BackgroundNode(long j, Brush brush, float f, Shape shape) {
        this.IsEnabledMessage = j;
        this.FlutterError = brush;
        this.ColorUtilsCompanion = f;
        this.Messages_gKt = shape;
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void IsEnabledMessageCompanion(ContentDrawScope contentDrawScope) {
        Outline outlineIsEnabledMessageCompanion;
        if (this.Messages_gKt == RectangleShapeKt.ColorUtilsCompanion()) {
            long j = this.IsEnabledMessage;
            Color.Companion companion = Color.INSTANCE;
            if (!Color.ColorUtils(j, Color.Companion.FlutterError())) {
                DrawScope.CC.FlutterError(contentDrawScope, this.IsEnabledMessage, 0L, 0L, 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 126);
            }
            Brush brush = this.FlutterError;
            if (brush != null) {
                DrawScope.CC.IsEnabledMessageCompanion(contentDrawScope, brush, 0L, 0L, this.ColorUtilsCompanion, (DrawStyle) null, (ColorFilter) null, 0, 118);
            }
        } else {
            if (Size.FlutterError(contentDrawScope.ToggleMessageCompanion(), this.ToggleMessage) && contentDrawScope.ToggleMessage() == this.IsEnabledMessageCompanion && Intrinsics.areEqual(this.ToggleMessageCompanion, this.Messages_gKt)) {
                outlineIsEnabledMessageCompanion = this.ColorUtils;
                Intrinsics.checkNotNull(outlineIsEnabledMessageCompanion);
            } else {
                outlineIsEnabledMessageCompanion = this.Messages_gKt.IsEnabledMessageCompanion(contentDrawScope.ToggleMessageCompanion(), contentDrawScope.ToggleMessage(), contentDrawScope);
            }
            long j2 = this.IsEnabledMessage;
            Color.Companion companion2 = Color.INSTANCE;
            if (!Color.ColorUtils(j2, Color.Companion.FlutterError())) {
                OutlineKt.IsEnabledMessage(contentDrawScope, outlineIsEnabledMessageCompanion, this.IsEnabledMessage);
            }
            Brush brush2 = this.FlutterError;
            if (brush2 != null) {
                OutlineKt.IsEnabledMessageCompanion(contentDrawScope, outlineIsEnabledMessageCompanion, brush2, this.ColorUtilsCompanion);
            }
            this.ColorUtils = outlineIsEnabledMessageCompanion;
            this.ToggleMessage = Size.ColorUtils(contentDrawScope.ToggleMessageCompanion());
            this.IsEnabledMessageCompanion = contentDrawScope.ToggleMessage();
            this.ToggleMessageCompanion = this.Messages_gKt;
        }
        contentDrawScope.FlutterError();
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final /* synthetic */ void ColorUtilsCompanion() {
        DrawModifierNode.CC.IsEnabledMessageCompanion();
    }

    public /* synthetic */ BackgroundNode(long j, Brush brush, float f, Shape shape, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, brush, f, shape);
    }
}
