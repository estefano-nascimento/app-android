package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J&\u0010\u001a\u001a\u00020\u0019*\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0018H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001c\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u0012R\u001a\u0010\u001e\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\"\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\"\u001a\u0004\b\u001e\u0010#R\u001a\u0010\u001a\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b \u0010$\u001a\u0004\b%\u0010&\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/text/HorizontalScrollLayoutModifier;", "Landroidx/compose/ui/layout/LayoutModifier;", "Landroidx/compose/foundation/text/TextFieldScrollerPosition;", "p0", "", "p1", "Landroidx/compose/ui/text/input/TransformedText;", "p2", "Lkotlin/Function0;", "Landroidx/compose/foundation/text/TextLayoutResultProxy;", "p3", "<init>", "(Landroidx/compose/foundation/text/TextFieldScrollerPosition;ILandroidx/compose/ui/text/input/TransformedText;Lkotlin/jvm/functions/Function0;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "ColorUtilsCompanion", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "ColorUtils", "I", "IsEnabledMessage", "Landroidx/compose/foundation/text/TextFieldScrollerPosition;", "FlutterError", "()Landroidx/compose/foundation/text/TextFieldScrollerPosition;", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "Landroidx/compose/ui/text/input/TransformedText;", "IsEnabledMessageCompanion", "()Landroidx/compose/ui/text/input/TransformedText;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class HorizontalScrollLayoutModifier implements LayoutModifier {
    private final int ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function0<TextLayoutResultProxy> FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final TransformedText ColorUtilsCompanion;
    private final TextFieldScrollerPosition IsEnabledMessage;

    public HorizontalScrollLayoutModifier(TextFieldScrollerPosition textFieldScrollerPosition, int i, TransformedText transformedText, Function0<TextLayoutResultProxy> function0) {
        this.IsEnabledMessage = textFieldScrollerPosition;
        this.ColorUtils = i;
        this.ColorUtilsCompanion = transformedText;
        this.FlutterError = function0;
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final MeasureResult ColorUtilsCompanion(final MeasureScope measureScope, Measurable measurable, long j) {
        final Placeable placeableColorUtilsCompanion = measurable.ColorUtilsCompanion(measurable.ColorUtils(Constraints.Messages_gKt(j)) < Constraints.WakelockPlusApiCompanion(j) ? j : Constraints.IsEnabledMessageCompanion(j, 0, Integer.MAX_VALUE, 0, 0, 13));
        final int iMin = Math.min(placeableColorUtilsCompanion.Messages_gKt, Constraints.WakelockPlusApiCompanion(j));
        return measureScope.IsEnabledMessage(iMin, placeableColorUtilsCompanion.IsEnabledMessage, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.text.HorizontalScrollLayoutModifier$measure$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                IsEnabledMessage(placementScope);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage(Placeable.PlacementScope placementScope) {
                MeasureScope measureScope2 = measureScope;
                int colorUtils = this.getColorUtils();
                TransformedText colorUtilsCompanion = this.getColorUtilsCompanion();
                TextLayoutResultProxy textLayoutResultProxyInvoke = this.IsEnabledMessage().invoke();
                this.getIsEnabledMessage().FlutterError(Orientation.Horizontal, TextFieldScrollKt.IsEnabledMessage(measureScope2, colorUtils, colorUtilsCompanion, textLayoutResultProxyInvoke != null ? textLayoutResultProxyInvoke.getColorUtilsCompanion() : null, measureScope.getColorUtilsCompanion() == LayoutDirection.Rtl, placeableColorUtilsCompanion.Messages_gKt), iMin, placeableColorUtilsCompanion.Messages_gKt);
                Placeable.PlacementScope.IsEnabledMessage(placementScope, placeableColorUtilsCompanion, MathKt.roundToInt(-this.getIsEnabledMessage().FlutterError()), 0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HorizontalScrollLayoutModifier(IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(", ColorUtils=");
        sb.append(this.ColorUtils);
        sb.append(", ColorUtilsCompanion=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", FlutterError=");
        sb.append(this.FlutterError);
        sb.append(')');
        return sb.toString();
    }

    @Override // androidx.compose.ui.Modifier
    public final /* synthetic */ Modifier FlutterError(Modifier modifier) {
        return Modifier.CC.FlutterError(this, modifier);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final /* synthetic */ int IsEnabledMessage(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return LayoutModifier.CC.ColorUtilsCompanion(this, intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final /* synthetic */ int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return LayoutModifier.CC.FlutterError(this, intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final /* synthetic */ int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return LayoutModifier.CC.ColorUtils(this, intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final /* synthetic */ int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return LayoutModifier.CC.IsEnabledMessageCompanion(this, intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    public final int hashCode() {
        return (((((this.IsEnabledMessage.hashCode() * 31) + this.ColorUtils) * 31) + this.ColorUtilsCompanion.hashCode()) * 31) + this.FlutterError.hashCode();
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final TransformedText getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    public final Function0<TextLayoutResultProxy> IsEnabledMessage() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final TextFieldScrollerPosition getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final int getColorUtils() {
        return this.ColorUtils;
    }

    @Override // androidx.compose.ui.Modifier
    public final /* synthetic */ Object ColorUtils(Object obj, Function2 function2) {
        return Modifier.Element.CC.IsEnabledMessageCompanion(this, obj, function2);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof HorizontalScrollLayoutModifier)) {
            return false;
        }
        HorizontalScrollLayoutModifier horizontalScrollLayoutModifier = (HorizontalScrollLayoutModifier) p0;
        return Intrinsics.areEqual(this.IsEnabledMessage, horizontalScrollLayoutModifier.IsEnabledMessage) && this.ColorUtils == horizontalScrollLayoutModifier.ColorUtils && Intrinsics.areEqual(this.ColorUtilsCompanion, horizontalScrollLayoutModifier.ColorUtilsCompanion) && Intrinsics.areEqual(this.FlutterError, horizontalScrollLayoutModifier.FlutterError);
    }

    @Override // androidx.compose.ui.Modifier
    public final /* synthetic */ boolean IsEnabledMessageCompanion(Function1 function1) {
        return Modifier.Element.CC.IsEnabledMessageCompanion(this, function1);
    }
}
