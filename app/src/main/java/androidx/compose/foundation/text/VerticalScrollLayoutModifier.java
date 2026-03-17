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
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J&\u0010\u001a\u001a\u00020\u0019*\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0018H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001c\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0012R\u001a\u0010\u001e\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b\u001a\u0010 R\"\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\"\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u001c\u0010&\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/text/VerticalScrollLayoutModifier;", "Landroidx/compose/ui/layout/LayoutModifier;", "Landroidx/compose/foundation/text/TextFieldScrollerPosition;", "p0", "", "p1", "Landroidx/compose/ui/text/input/TransformedText;", "p2", "Lkotlin/Function0;", "Landroidx/compose/foundation/text/TextLayoutResultProxy;", "p3", "<init>", "(Landroidx/compose/foundation/text/TextFieldScrollerPosition;ILandroidx/compose/ui/text/input/TransformedText;Lkotlin/jvm/functions/Function0;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "ColorUtilsCompanion", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "FlutterError", "I", "IsEnabledMessage", "Landroidx/compose/foundation/text/TextFieldScrollerPosition;", "()Landroidx/compose/foundation/text/TextFieldScrollerPosition;", "Lkotlin/jvm/functions/Function0;", "IsEnabledMessageCompanion", "()Lkotlin/jvm/functions/Function0;", "ColorUtils", "Landroidx/compose/ui/text/input/TransformedText;", "()Landroidx/compose/ui/text/input/TransformedText;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class VerticalScrollLayoutModifier implements LayoutModifier {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final TransformedText IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final TextFieldScrollerPosition IsEnabledMessage;
    private final int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Function0<TextLayoutResultProxy> ColorUtils;

    public VerticalScrollLayoutModifier(TextFieldScrollerPosition textFieldScrollerPosition, int i, TransformedText transformedText, Function0<TextLayoutResultProxy> function0) {
        this.IsEnabledMessage = textFieldScrollerPosition;
        this.FlutterError = i;
        this.IsEnabledMessageCompanion = transformedText;
        this.ColorUtils = function0;
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public final MeasureResult ColorUtilsCompanion(final MeasureScope measureScope, Measurable measurable, long j) {
        final Placeable placeableColorUtilsCompanion = measurable.ColorUtilsCompanion(Constraints.IsEnabledMessageCompanion(j, 0, 0, 0, Integer.MAX_VALUE, 7));
        final int iMin = Math.min(placeableColorUtilsCompanion.IsEnabledMessage, Constraints.Messages_gKt(j));
        return measureScope.IsEnabledMessage(placeableColorUtilsCompanion.Messages_gKt, iMin, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.text.VerticalScrollLayoutModifier$measure$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                IsEnabledMessage(placementScope);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage(Placeable.PlacementScope placementScope) {
                MeasureScope measureScope2 = measureScope;
                int flutterError = this.getFlutterError();
                TransformedText isEnabledMessageCompanion = this.getIsEnabledMessageCompanion();
                TextLayoutResultProxy textLayoutResultProxyInvoke = this.IsEnabledMessageCompanion().invoke();
                this.getIsEnabledMessage().FlutterError(Orientation.Vertical, TextFieldScrollKt.IsEnabledMessage(measureScope2, flutterError, isEnabledMessageCompanion, textLayoutResultProxyInvoke != null ? textLayoutResultProxyInvoke.getColorUtilsCompanion() : null, false, placeableColorUtilsCompanion.Messages_gKt), iMin, placeableColorUtilsCompanion.IsEnabledMessage);
                Placeable.PlacementScope.IsEnabledMessage(placementScope, placeableColorUtilsCompanion, 0, MathKt.roundToInt(-this.getIsEnabledMessage().FlutterError()));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VerticalScrollLayoutModifier(IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(", FlutterError=");
        sb.append(this.FlutterError);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", ColorUtils=");
        sb.append(this.ColorUtils);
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
        return (((((this.IsEnabledMessage.hashCode() * 31) + this.FlutterError) * 31) + this.IsEnabledMessageCompanion.hashCode()) * 31) + this.ColorUtils.hashCode();
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final TransformedText getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    public final Function0<TextLayoutResultProxy> IsEnabledMessageCompanion() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final TextFieldScrollerPosition getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final int getFlutterError() {
        return this.FlutterError;
    }

    @Override // androidx.compose.ui.Modifier
    public final /* synthetic */ Object ColorUtils(Object obj, Function2 function2) {
        return Modifier.Element.CC.IsEnabledMessageCompanion(this, obj, function2);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof VerticalScrollLayoutModifier)) {
            return false;
        }
        VerticalScrollLayoutModifier verticalScrollLayoutModifier = (VerticalScrollLayoutModifier) p0;
        return Intrinsics.areEqual(this.IsEnabledMessage, verticalScrollLayoutModifier.IsEnabledMessage) && this.FlutterError == verticalScrollLayoutModifier.FlutterError && Intrinsics.areEqual(this.IsEnabledMessageCompanion, verticalScrollLayoutModifier.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.ColorUtils, verticalScrollLayoutModifier.ColorUtils);
    }

    @Override // androidx.compose.ui.Modifier
    public final /* synthetic */ boolean IsEnabledMessageCompanion(Function1 function1) {
        return Modifier.Element.CC.IsEnabledMessageCompanion(this, function1);
    }
}
