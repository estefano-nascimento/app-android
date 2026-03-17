package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.text.TextDelegateKt;
import androidx.compose.foundation.text2.input.internal.TextFieldLayoutStateCache;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.GlobalPositionAwareModifierNode;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004BU\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012,\u0010\u0014\u001a(\u0012\u0004\u0012\u00020\u000e\u0012\u0011\u0012\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f¢\u0006\u0002\b\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\r¢\u0006\u0002\b\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J&\u0010\u0018\u001a\u00020\u001d*\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u001b2\u0006\u0010\b\u001a\u00020\u001cH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u001eR\u0016\u0010\u001f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010!\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TextFieldTextLayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/node/GlobalPositionAwareModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/foundation/text2/input/internal/TextLayoutState;", "p0", "Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;", "p1", "Landroidx/compose/ui/text/TextStyle;", "p2", "", "p3", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/Density;", "Lkotlin/Function0;", "Landroidx/compose/ui/text/TextLayoutResult;", "Lkotlin/ParameterName;", "", "Lkotlin/ExtensionFunctionType;", "p4", "<init>", "(Landroidx/compose/foundation/text2/input/internal/TextLayoutState;Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;Landroidx/compose/ui/text/TextStyle;ZLkotlin/jvm/functions/Function2;)V", "Landroidx/compose/ui/layout/LayoutCoordinates;", "IsEnabledMessage", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessageCompanion", "Z", "ColorUtils", "Landroidx/compose/foundation/text2/input/internal/TextLayoutState;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextFieldTextLayoutModifierNode extends Modifier.Node implements LayoutModifierNode, GlobalPositionAwareModifierNode, CompositionLocalConsumerModifierNode {
    TextLayoutState ColorUtils;
    boolean IsEnabledMessageCompanion;

    public TextFieldTextLayoutModifierNode(TextLayoutState textLayoutState, TransformedTextFieldState transformedTextFieldState, TextStyle textStyle, boolean z, Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function2) {
        this.ColorUtils = textLayoutState;
        this.IsEnabledMessageCompanion = z;
        textLayoutState.ColorUtilsCompanion = function2;
        TextLayoutState textLayoutState2 = this.ColorUtils;
        boolean z2 = this.IsEnabledMessageCompanion;
        textLayoutState2.ColorUtils.ColorUtilsCompanion(new TextFieldLayoutStateCache.NonMeasureInputs(transformedTextFieldState, textStyle, z2, !z2));
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public final void IsEnabledMessage(LayoutCoordinates p0) {
        this.ColorUtils.IsEnabledMessage(p0);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final MeasureResult IsEnabledMessage(MeasureScope measureScope, Measurable measurable, long j) {
        float fFlutterError;
        final TextLayoutState textLayoutState = this.ColorUtils;
        MeasureScope measureScope2 = measureScope;
        LayoutDirection layoutDirectionIsEnabledMessageCompanion = measureScope.getColorUtilsCompanion();
        FontFamily.Resolver resolver = (FontFamily.Resolver) CompositionLocalConsumerModifierNodeKt.ColorUtils(this, CompositionLocalsKt.FlutterError());
        TextFieldLayoutStateCache textFieldLayoutStateCache = textLayoutState.ColorUtils;
        TextFieldLayoutStateCache.MeasureInputs measureInputs = new TextFieldLayoutStateCache.MeasureInputs(measureScope2, layoutDirectionIsEnabledMessageCompanion, resolver, j, null);
        textFieldLayoutStateCache.IsEnabledMessage(measureInputs);
        TextFieldLayoutStateCache.NonMeasureInputs nonMeasureInputsColorUtils = textFieldLayoutStateCache.ColorUtils();
        if (nonMeasureInputsColorUtils == null) {
            throw new IllegalStateException("Called layoutWithNewMeasureInputs before updateNonMeasureInputs".toString());
        }
        TextLayoutResult textLayoutResultColorUtils = textFieldLayoutStateCache.ColorUtils(nonMeasureInputsColorUtils, measureInputs);
        Function2<? super Density, ? super Function0<TextLayoutResult>, Unit> function2 = textLayoutState.ColorUtilsCompanion;
        if (function2 != null) {
            function2.invoke(measureScope2, new Function0<TextLayoutResult>() { // from class: androidx.compose.foundation.text2.input.internal.TextLayoutState$layoutWithNewMeasureInputs$1$textLayoutProvider$1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                public final TextLayoutResult invoke() {
                    TextFieldLayoutStateCache.MeasureInputs measureInputsColorUtilsCompanion;
                    TextFieldLayoutStateCache textFieldLayoutStateCache2 = textLayoutState.ColorUtils;
                    TextFieldLayoutStateCache.NonMeasureInputs nonMeasureInputsColorUtils2 = textFieldLayoutStateCache2.ColorUtils();
                    if (nonMeasureInputsColorUtils2 == null || (measureInputsColorUtilsCompanion = textFieldLayoutStateCache2.ColorUtilsCompanion()) == null) {
                        return null;
                    }
                    return textFieldLayoutStateCache2.ColorUtils(nonMeasureInputsColorUtils2, measureInputsColorUtilsCompanion);
                }

                {
                    super(0);
                }
            });
        }
        final Placeable placeableColorUtilsCompanion = measurable.ColorUtilsCompanion(Constraints.FlutterError.IsEnabledMessageCompanion(IntSize.ColorUtilsCompanion(textLayoutResultColorUtils.getToggleMessageCompanion()), IntSize.IsEnabledMessageCompanion(textLayoutResultColorUtils.getToggleMessageCompanion())));
        TextLayoutState textLayoutState2 = this.ColorUtils;
        if (this.IsEnabledMessageCompanion) {
            fFlutterError = measureScope.a_(TextDelegateKt.ColorUtilsCompanion(textLayoutResultColorUtils.FlutterError.ToggleMessageCompanion(0)));
        } else {
            fFlutterError = Dp.FlutterError(0.0f);
        }
        textLayoutState2.FlutterError(fFlutterError);
        return measureScope.IsEnabledMessage(IntSize.ColorUtilsCompanion(textLayoutResultColorUtils.getToggleMessageCompanion()), IntSize.IsEnabledMessageCompanion(textLayoutResultColorUtils.getToggleMessageCompanion()), MapsKt.mapOf(TuplesKt.to(AlignmentLineKt.IsEnabledMessage(), Integer.valueOf(MathKt.roundToInt(textLayoutResultColorUtils.getColorUtils()))), TuplesKt.to(AlignmentLineKt.ColorUtilsCompanion(), Integer.valueOf(MathKt.roundToInt(textLayoutResultColorUtils.getIsEnabledMessage())))), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldTextLayoutModifierNode$measure$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                IsEnabledMessageCompanion(placementScope);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion(Placeable.PlacementScope placementScope) {
                Placeable.PlacementScope.IsEnabledMessage(placeableColorUtilsCompanion, 0, 0, 0.0f);
            }

            {
                super(1);
            }
        });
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
}
