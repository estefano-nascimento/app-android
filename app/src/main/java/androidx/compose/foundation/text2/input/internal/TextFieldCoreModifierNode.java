package androidx.compose.foundation.text2.input.internal;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.foundation.text2.input.TextFieldCharSequence;
import androidx.compose.foundation.text2.input.internal.selection.AndroidTextFieldMagnifier_androidKt;
import androidx.compose.foundation.text2.input.internal.selection.TextFieldMagnifierNode;
import androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.GlobalPositionAwareModifierNode;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextPainter;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006BG\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001d\u001a\u00020\u0019*\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010\u001d\u001a\u00020\u0019*\u00020\u001fH\u0016¢\u0006\u0004\b\u001d\u0010 J&\u0010\u001a\u001a\u00020$*\u00020!2\u0006\u0010\b\u001a\u00020\"2\u0006\u0010\n\u001a\u00020#H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010%R\u0018\u0010\u001a\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010'R \u0010-\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020*0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010.R\u0016\u0010\u001d\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00102\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u001b\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010<\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010;R\u0014\u0010=\u001a\u00020\u00078CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010A\u001a\u00020?8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b6\u0010@R\u0016\u00108\u001a\u00020\r8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b<\u0010BR\u0016\u0010D\u001a\u00020\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b:\u0010CR\u0016\u00104\u001a\u00020\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bA\u0010ER\u0016\u0010F\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b=\u00100\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TextFieldCoreModifierNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/node/GlobalPositionAwareModifierNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "", "p0", "Landroidx/compose/foundation/text2/input/internal/TextLayoutState;", "p1", "Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;", "p2", "Landroidx/compose/foundation/text2/input/internal/selection/TextFieldSelectionState;", "p3", "Landroidx/compose/ui/graphics/Brush;", "p4", "p5", "Landroidx/compose/foundation/ScrollState;", "p6", "Landroidx/compose/foundation/gestures/Orientation;", "p7", "<init>", "(ZLandroidx/compose/foundation/text2/input/internal/TextLayoutState;Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text2/input/internal/selection/TextFieldSelectionState;Landroidx/compose/ui/graphics/Brush;ZLandroidx/compose/foundation/ScrollState;Landroidx/compose/foundation/gestures/Orientation;)V", "Landroidx/compose/ui/layout/LayoutCoordinates;", "", "IsEnabledMessage", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)V", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)V", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/Job;", "Landroidx/compose/animation/core/Animatable;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/compose/animation/core/Animatable;", "ColorUtilsCompanion", "Landroidx/compose/ui/graphics/Brush;", "FlutterError", "Z", "Landroidx/compose/foundation/gestures/Orientation;", "ColorUtils", "Landroidx/compose/ui/geometry/Rect;", "WakelockPlusApiCodec", "Landroidx/compose/ui/geometry/Rect;", "ToggleMessage", "Landroidx/compose/ui/text/TextRange;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/ui/text/TextRange;", "WakelockPlusApi", "Landroidx/compose/foundation/ScrollState;", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "()Z", "Landroidx/compose/foundation/text2/input/internal/selection/TextFieldMagnifierNode;", "Landroidx/compose/foundation/text2/input/internal/selection/TextFieldMagnifierNode;", "Messages_gKt", "Landroidx/compose/foundation/text2/input/internal/selection/TextFieldSelectionState;", "Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/foundation/text2/input/internal/TextLayoutState;", "ArtificialStackFrames"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextFieldCoreModifierNode extends DelegatingNode implements LayoutModifierNode, DrawModifierNode, CompositionLocalConsumerModifierNode, GlobalPositionAwareModifierNode, SemanticsModifierNode {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    ScrollState WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    Orientation ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    boolean IsEnabledMessageCompanion;
    Job IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    Brush FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    TextLayoutState WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    final TextFieldMagnifierNode Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    boolean ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    TransformedTextFieldState WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    TextFieldSelectionState WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private TextRange WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final Animatable<Float, AnimationVector1D> ColorUtilsCompanion = AnimatableKt.FlutterError(0.0f);

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private Rect ToggleMessage = new Rect(-1.0f, -1.0f, -1.0f, -1.0f);

    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ void ColorUtilsCompanion(androidx.compose.foundation.text2.input.internal.TextFieldCoreModifierNode r6, androidx.compose.ui.geometry.Rect r7, int r8, int r9) {
        /*
            androidx.compose.foundation.ScrollState r0 = r6.WakelockPlusApiCompanion
            int r9 = r9 - r8
            r0.ColorUtilsCompanion(r9)
            boolean r9 = r6.ToggleMessageCompanion()
            if (r9 == 0) goto L89
            if (r7 == 0) goto L89
            float r9 = r7.getColorUtils()
            androidx.compose.ui.geometry.Rect r0 = r6.ToggleMessage
            float r0 = r0.getColorUtils()
            int r9 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r9 != 0) goto L2a
            float r9 = r7.getFlutterError()
            androidx.compose.ui.geometry.Rect r0 = r6.ToggleMessage
            float r0 = r0.getFlutterError()
            int r9 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r9 == 0) goto L89
        L2a:
            androidx.compose.foundation.gestures.Orientation r9 = r6.ColorUtils
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r9 != r0) goto L32
            r9 = 1
            goto L33
        L32:
            r9 = 0
        L33:
            if (r9 == 0) goto L3a
            float r0 = r7.getFlutterError()
            goto L3e
        L3a:
            float r0 = r7.getColorUtils()
        L3e:
            if (r9 == 0) goto L45
            float r9 = r7.getIsEnabledMessage()
            goto L49
        L45:
            float r9 = r7.getIsEnabledMessageCompanion()
        L49:
            androidx.compose.foundation.ScrollState r1 = r6.WakelockPlusApiCompanion
            int r1 = r1.ColorUtilsCompanion()
            int r2 = r1 + r8
            float r2 = (float) r2
            int r3 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r3 <= 0) goto L57
            goto L64
        L57:
            float r1 = (float) r1
            int r3 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r3 >= 0) goto L66
            float r4 = r9 - r0
            float r5 = (float) r8
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 > 0) goto L64
            goto L66
        L64:
            float r9 = r9 - r2
            goto L72
        L66:
            if (r3 >= 0) goto L71
            float r9 = r9 - r0
            float r8 = (float) r8
            int r8 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
            if (r8 > 0) goto L71
            float r9 = r0 - r1
            goto L72
        L71:
            r9 = 0
        L72:
            r6.ToggleMessage = r7
            kotlinx.coroutines.CoroutineScope r0 = r6.CoroutineDebuggingKt()
            r1 = 0
            kotlinx.coroutines.CoroutineStart r2 = kotlinx.coroutines.CoroutineStart.UNDISPATCHED
            androidx.compose.foundation.text2.input.internal.TextFieldCoreModifierNode$updateScrollState$1 r7 = new androidx.compose.foundation.text2.input.internal.TextFieldCoreModifierNode$updateScrollState$1
            r8 = 0
            r7.<init>(r6, r9, r8)
            r3 = r7
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4 = 1
            r5 = 0
            kotlinx.coroutines.BuildersKt.ColorUtilsCompanion$default(r0, r1, r2, r3, r4, r5)
        L89:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text2.input.internal.TextFieldCoreModifierNode.ColorUtilsCompanion(androidx.compose.foundation.text2.input.internal.TextFieldCoreModifierNode, androidx.compose.ui.geometry.Rect, int, int):void");
    }

    public static final /* synthetic */ int FlutterError(TextFieldCoreModifierNode textFieldCoreModifierNode, long j) {
        TextRange textRange = textFieldCoreModifierNode.WakelockPlusApi;
        if (textRange == null || TextRange.IsEnabledMessage(j) != TextRange.IsEnabledMessage(textRange.Messages_gKt)) {
            return TextRange.IsEnabledMessage(j);
        }
        TextRange textRange2 = textFieldCoreModifierNode.WakelockPlusApi;
        if (textRange2 == null || TextRange.Messages_gKt(j) != TextRange.Messages_gKt(textRange2.Messages_gKt)) {
            return TextRange.Messages_gKt(j);
        }
        return -1;
    }

    public TextFieldCoreModifierNode(boolean z, TextLayoutState textLayoutState, TransformedTextFieldState transformedTextFieldState, TextFieldSelectionState textFieldSelectionState, Brush brush, boolean z2, ScrollState scrollState, Orientation orientation) {
        this.IsEnabledMessageCompanion = z;
        this.WakelockPlusApiCodec = textLayoutState;
        this.WakelockPlusApiCompanioncodec2 = transformedTextFieldState;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = textFieldSelectionState;
        this.FlutterError = brush;
        this.ArtificialStackFrames = z2;
        this.WakelockPlusApiCompanion = scrollState;
        this.ColorUtils = orientation;
        this.Messages_gKt = (TextFieldMagnifierNode) ColorUtils(AndroidTextFieldMagnifier_androidKt.IsEnabledMessageCompanion(this.WakelockPlusApiCompanioncodec2, this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.WakelockPlusApiCodec, this.IsEnabledMessageCompanion));
    }

    final boolean ToggleMessageCompanion() {
        return this.ArtificialStackFrames && this.IsEnabledMessageCompanion && TextFieldCoreModifierKt.ColorUtilsCompanion(this.FlutterError);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult IsEnabledMessage(final MeasureScope measureScope, Measurable measurable, long j) {
        if (this.ColorUtils == Orientation.Vertical) {
            final Placeable placeableColorUtilsCompanion = measurable.ColorUtilsCompanion(Constraints.IsEnabledMessageCompanion(j, 0, 0, 0, Integer.MAX_VALUE, 7));
            final int iMin = Math.min(placeableColorUtilsCompanion.IsEnabledMessage, Constraints.Messages_gKt(j));
            return measureScope.IsEnabledMessage(placeableColorUtilsCompanion.Messages_gKt, iMin, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldCoreModifierNode$measureVerticalScroll$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                    ColorUtils(placementScope);
                    return Unit.INSTANCE;
                }

                public final void ColorUtils(Placeable.PlacementScope placementScope) {
                    Rect rectIsEnabledMessage;
                    long colorUtilsCompanion = this.FlutterError.WakelockPlusApiCompanioncodec2.ColorUtils().getColorUtilsCompanion();
                    int iFlutterError = TextFieldCoreModifierNode.FlutterError(this.FlutterError, colorUtilsCompanion);
                    if (iFlutterError >= 0) {
                        rectIsEnabledMessage = TextFieldCoreModifierKt.IsEnabledMessage(measureScope, iFlutterError, this.FlutterError.WakelockPlusApiCodec.IsEnabledMessageCompanion(), measureScope.getColorUtilsCompanion() == LayoutDirection.Rtl, placeableColorUtilsCompanion.Messages_gKt);
                    } else {
                        rectIsEnabledMessage = null;
                    }
                    TextFieldCoreModifierNode.ColorUtilsCompanion(this.FlutterError, rectIsEnabledMessage, iMin, placeableColorUtilsCompanion.IsEnabledMessage);
                    if (this.FlutterError.IsEnabledMessageCompanion) {
                        this.FlutterError.WakelockPlusApi = TextRange.ColorUtilsCompanion(colorUtilsCompanion);
                    }
                    Placeable.PlacementScope.IsEnabledMessage(placementScope, placeableColorUtilsCompanion, 0, -this.FlutterError.WakelockPlusApiCompanion.ColorUtilsCompanion());
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            });
        }
        final Placeable placeableColorUtilsCompanion2 = measurable.ColorUtilsCompanion(measurable.ColorUtils(Constraints.Messages_gKt(j)) < Constraints.WakelockPlusApiCompanion(j) ? j : Constraints.IsEnabledMessageCompanion(j, 0, Integer.MAX_VALUE, 0, 0, 13));
        final int iMin2 = Math.min(placeableColorUtilsCompanion2.Messages_gKt, Constraints.WakelockPlusApiCompanion(j));
        return measureScope.IsEnabledMessage(iMin2, placeableColorUtilsCompanion2.IsEnabledMessage, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldCoreModifierNode$measureHorizontalScroll$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                ColorUtilsCompanion(placementScope);
                return Unit.INSTANCE;
            }

            public final void ColorUtilsCompanion(Placeable.PlacementScope placementScope) {
                Rect rectIsEnabledMessage;
                long colorUtilsCompanion = this.ColorUtils.WakelockPlusApiCompanioncodec2.ColorUtils().getColorUtilsCompanion();
                int iFlutterError = TextFieldCoreModifierNode.FlutterError(this.ColorUtils, colorUtilsCompanion);
                if (iFlutterError >= 0) {
                    rectIsEnabledMessage = TextFieldCoreModifierKt.IsEnabledMessage(measureScope, iFlutterError, this.ColorUtils.WakelockPlusApiCodec.IsEnabledMessageCompanion(), measureScope.getColorUtilsCompanion() == LayoutDirection.Rtl, placeableColorUtilsCompanion2.Messages_gKt);
                } else {
                    rectIsEnabledMessage = null;
                }
                TextFieldCoreModifierNode.ColorUtilsCompanion(this.ColorUtils, rectIsEnabledMessage, iMin2, placeableColorUtilsCompanion2.Messages_gKt);
                if (this.ColorUtils.IsEnabledMessageCompanion) {
                    this.ColorUtils.WakelockPlusApi = TextRange.ColorUtilsCompanion(colorUtilsCompanion);
                }
                Placeable.PlacementScope.IsEnabledMessage(placementScope, placeableColorUtilsCompanion2, -this.ColorUtils.WakelockPlusApiCompanion.ColorUtilsCompanion(), 0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final void IsEnabledMessageCompanion(ContentDrawScope contentDrawScope) {
        contentDrawScope.FlutterError();
        TextFieldCharSequence textFieldCharSequenceColorUtils = this.WakelockPlusApiCompanioncodec2.ColorUtils();
        TextLayoutResult textLayoutResultIsEnabledMessageCompanion = this.WakelockPlusApiCodec.IsEnabledMessageCompanion();
        if (textLayoutResultIsEnabledMessageCompanion == null) {
            return;
        }
        if (TextRange.ColorUtils(textFieldCharSequenceColorUtils.getColorUtilsCompanion())) {
            ContentDrawScope contentDrawScope2 = contentDrawScope;
            Canvas canvasIsEnabledMessageCompanion = contentDrawScope2.getFlutterError().IsEnabledMessageCompanion();
            TextPainter textPainter = TextPainter.INSTANCE;
            TextPainter.ColorUtils(canvasIsEnabledMessageCompanion, textLayoutResultIsEnabledMessageCompanion);
            if (((Number) this.ColorUtilsCompanion.ColorUtils.getIsEnabledMessage()).floatValue() > 0.0f && ToggleMessageCompanion()) {
                float fCoerceIn = RangesKt.coerceIn(((Number) this.ColorUtilsCompanion.ColorUtils.getIsEnabledMessage()).floatValue(), 0.0f, 1.0f);
                if (fCoerceIn != 0.0f) {
                    Rect rectColorUtilsCompanion = this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion();
                    DrawScope.CC.FlutterError(contentDrawScope2, this.FlutterError, OffsetKt.ColorUtils(rectColorUtilsCompanion.ColorUtils + ((rectColorUtilsCompanion.IsEnabledMessageCompanion - rectColorUtilsCompanion.ColorUtils) / 2.0f), rectColorUtilsCompanion.FlutterError), OffsetKt.ColorUtils(rectColorUtilsCompanion.ColorUtils + ((rectColorUtilsCompanion.IsEnabledMessageCompanion - rectColorUtilsCompanion.ColorUtils) / 2.0f), rectColorUtilsCompanion.IsEnabledMessage), rectColorUtilsCompanion.IsEnabledMessageCompanion - rectColorUtilsCompanion.ColorUtils, 0, fCoerceIn, 0, 432);
                }
            }
        } else {
            ContentDrawScope contentDrawScope3 = contentDrawScope;
            long colorUtilsCompanion = textFieldCharSequenceColorUtils.getColorUtilsCompanion();
            int iToggleMessageCompanion = TextRange.ToggleMessageCompanion(colorUtilsCompanion);
            int iToggleMessage = TextRange.ToggleMessage(colorUtilsCompanion);
            if (iToggleMessageCompanion != iToggleMessage) {
                DrawScope.CC.ColorUtils(contentDrawScope3, textLayoutResultIsEnabledMessageCompanion.FlutterError.FlutterError(iToggleMessageCompanion, iToggleMessage), ((TextSelectionColors) CompositionLocalConsumerModifierNodeKt.ColorUtils(this, TextSelectionColorsKt.ColorUtils())).getColorUtils(), 0.0f, null, 0, 60);
            }
            Canvas canvasIsEnabledMessageCompanion2 = contentDrawScope3.getFlutterError().IsEnabledMessageCompanion();
            TextPainter textPainter2 = TextPainter.INSTANCE;
            TextPainter.ColorUtils(canvasIsEnabledMessageCompanion2, textLayoutResultIsEnabledMessageCompanion);
        }
        this.Messages_gKt.IsEnabledMessageCompanion(contentDrawScope);
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public final void IsEnabledMessage(LayoutCoordinates p0) {
        this.WakelockPlusApiCodec.IsEnabledMessageCompanion(p0);
        this.Messages_gKt.IsEnabledMessageCompanion(p0);
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final void IsEnabledMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        this.Messages_gKt.IsEnabledMessageCompanion(semanticsPropertyReceiver);
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public final /* synthetic */ void ColorUtilsCompanion() {
        DrawModifierNode.CC.IsEnabledMessageCompanion();
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final /* synthetic */ int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return LayoutModifierNode.CC.ColorUtilsCompanion(this, intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final /* synthetic */ int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return LayoutModifierNode.CC.IsEnabledMessageCompanion(this, intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final /* synthetic */ int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return LayoutModifierNode.CC.ColorUtils(this, intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final /* synthetic */ int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return LayoutModifierNode.CC.IsEnabledMessage(this, intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public final /* synthetic */ boolean getFlutterError() {
        return SemanticsModifierNode.CC.IsEnabledMessageCompanion();
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: o_ */
    public final /* synthetic */ boolean getColorUtils() {
        return SemanticsModifierNode.CC.ColorUtilsCompanion();
    }
}
