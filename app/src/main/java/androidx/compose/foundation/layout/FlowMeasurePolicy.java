package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ3\u0010\u000f\u001a\u00020\u00072\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0011\u001a\u00020\u00072\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0016\u001a\u00020\u0007*\u00020\u00152\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u0011\u001a\u00020\u0007*\u00020\u00152\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0017J,\u0010\u001c\u001a\u00020\u001b*\u00020\u00182\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00190\n2\u0006\u0010\f\u001a\u00020\u001aH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010\u001e\u001a\u00020\u0007*\u00020\u00152\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001e\u0010\u0017J)\u0010\u000f\u001a\u00020\u0007*\u00020\u00152\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010 R\u0017\u0010\u0016\u001a\u00020!8\u0002X\u0082\u0004ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001c\u0010\"R\u0014\u0010\u000f\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010$R\u0016\u0010\u0011\u001a\u0004\u0018\u00010%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010&R\u0017\u0010\u001e\u001a\u00020!8\u0002X\u0082\u0004ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0011\u0010\"R\u0014\u0010)\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R.\u0010,\u001a\u001f\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070*¢\u0006\u0002\b+8\u0006¢\u0006\u0006\n\u0004\b,\u0010-R.\u0010'\u001a\u001f\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070*¢\u0006\u0002\b+8\u0006¢\u0006\u0006\n\u0004\b.\u0010-R.\u0010.\u001a\u001f\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070*¢\u0006\u0002\b+8\u0006¢\u0006\u0006\n\u0004\b)\u0010-R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00105\u001a\u0004\u0018\u0001028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/layout/FlowMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "p1", "p2", "p3", "IsEnabledMessageCompanion", "(Ljava/util/List;III)I", "ColorUtils", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "ColorUtilsCompanion", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Ljava/util/List;I)I", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessage", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "FlutterError", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "Landroidx/compose/ui/unit/Dp;", CoreConstants.Wrapper.Type.FLUTTER, "Landroidx/compose/foundation/layout/SizeMode;", "Landroidx/compose/foundation/layout/SizeMode;", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "Messages_gKt", "I", "WakelockPlusApiCompanion", "Lkotlin/Function3;", "Lkotlin/ExtensionFunctionType;", "WakelockPlusApi", "Lkotlin/jvm/functions/Function3;", "ToggleMessageCompanion", "Landroidx/compose/foundation/layout/LayoutOrientation;", "ToggleMessage", "Landroidx/compose/foundation/layout/LayoutOrientation;", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "ArtificialStackFrames", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "WakelockPlusApiCompanionExternalSyntheticLambda0"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class FlowMeasurePolicy implements MeasurePolicy {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final Arrangement.Vertical WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final float FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final CrossAxisAlignment IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SizeMode IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final float ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Arrangement.Horizontal ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final int WakelockPlusApiCompanion;
    private final LayoutOrientation ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Function3<IntrinsicMeasurable, Integer, Integer, Integer> Messages_gKt;
    private final Function3<IntrinsicMeasurable, Integer, Integer, Integer> WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Function3<IntrinsicMeasurable, Integer, Integer, Integer> ToggleMessageCompanion;

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final MeasureResult IsEnabledMessage(final MeasureScope measureScope, List<? extends Measurable> list, long j) {
        int isEnabledMessage;
        if (list.isEmpty()) {
            return measureScope.IsEnabledMessage(0, 0, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.FlowMeasurePolicy$measure$1
                public final void ColorUtils(Placeable.PlacementScope placementScope) {
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                    ColorUtils(placementScope);
                    return Unit.INSTANCE;
                }
            });
        }
        final RowColumnMeasurementHelper rowColumnMeasurementHelper = new RowColumnMeasurementHelper(this.ToggleMessage, this.ColorUtils, this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.FlutterError, this.IsEnabledMessageCompanion, this.IsEnabledMessage, list, new Placeable[list.size()], null);
        final FlowResult flowResultIsEnabledMessage = FlowLayoutKt.IsEnabledMessage(measureScope, rowColumnMeasurementHelper, this.ToggleMessage, OrientationIndependentConstraints.ColorUtilsCompanion(j, this.ToggleMessage), this.WakelockPlusApiCompanion);
        MutableVector<RowColumnMeasureHelperResult> mutableVectorIsEnabledMessage = flowResultIsEnabledMessage.IsEnabledMessage();
        int i = mutableVectorIsEnabledMessage.ColorUtils;
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = mutableVectorIsEnabledMessage.IsEnabledMessage[i2].getFlutterError();
        }
        final int[] iArr2 = new int[i];
        int colorUtils = flowResultIsEnabledMessage.getColorUtils() + (measureScope.ColorUtils(this.ColorUtilsCompanion) * (mutableVectorIsEnabledMessage.ColorUtils - 1));
        if (this.ToggleMessage == LayoutOrientation.Horizontal) {
            Arrangement.Vertical vertical = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            if (vertical == null) {
                throw new IllegalArgumentException("null verticalArrangement".toString());
            }
            vertical.IsEnabledMessageCompanion(measureScope, colorUtils, iArr, iArr2);
        } else {
            Arrangement.Horizontal horizontal = this.ColorUtils;
            if (horizontal == null) {
                throw new IllegalArgumentException("null horizontalArrangement".toString());
            }
            horizontal.ColorUtils(measureScope, colorUtils, iArr, measureScope.getColorUtilsCompanion(), iArr2);
        }
        if (this.ToggleMessage == LayoutOrientation.Horizontal) {
            colorUtils = flowResultIsEnabledMessage.getIsEnabledMessage();
            isEnabledMessage = colorUtils;
        } else {
            isEnabledMessage = flowResultIsEnabledMessage.getIsEnabledMessage();
        }
        return measureScope.IsEnabledMessage(ConstraintsKt.ColorUtilsCompanion(j, colorUtils), ConstraintsKt.ColorUtils(j, isEnabledMessage), MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.FlowMeasurePolicy$measure$6
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                FlutterError(placementScope);
                return Unit.INSTANCE;
            }

            public final void FlutterError(Placeable.PlacementScope placementScope) {
                MutableVector<RowColumnMeasureHelperResult> mutableVectorIsEnabledMessage2 = flowResultIsEnabledMessage.IsEnabledMessage();
                RowColumnMeasurementHelper rowColumnMeasurementHelper2 = rowColumnMeasurementHelper;
                int[] iArr3 = iArr2;
                MeasureScope measureScope2 = measureScope;
                int i3 = mutableVectorIsEnabledMessage2.ColorUtils;
                if (i3 > 0) {
                    RowColumnMeasureHelperResult[] rowColumnMeasureHelperResultArr = mutableVectorIsEnabledMessage2.IsEnabledMessage;
                    int i4 = 0;
                    do {
                        rowColumnMeasurementHelper2.IsEnabledMessageCompanion(placementScope, rowColumnMeasureHelperResultArr[i4], iArr3[i4], measureScope2.getColorUtilsCompanion());
                        i4++;
                    } while (i4 < i3);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        if (this.ToggleMessage == LayoutOrientation.Horizontal) {
            return ColorUtils(list, i, intrinsicMeasureScope.ColorUtils(this.FlutterError), intrinsicMeasureScope.ColorUtils(this.ColorUtilsCompanion));
        }
        return IsEnabledMessageCompanion(list, i, intrinsicMeasureScope.ColorUtils(this.FlutterError), intrinsicMeasureScope.ColorUtils(this.ColorUtilsCompanion));
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        if (this.ToggleMessage == LayoutOrientation.Horizontal) {
            return IsEnabledMessageCompanion(list, i, intrinsicMeasureScope.ColorUtils(this.FlutterError), intrinsicMeasureScope.ColorUtils(this.ColorUtilsCompanion));
        }
        return ColorUtils(list, i, intrinsicMeasureScope.ColorUtils(this.FlutterError), intrinsicMeasureScope.ColorUtils(this.ColorUtilsCompanion));
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        if (this.ToggleMessage == LayoutOrientation.Horizontal) {
            return IsEnabledMessageCompanion(list, i, intrinsicMeasureScope.ColorUtils(this.FlutterError), intrinsicMeasureScope.ColorUtils(this.ColorUtilsCompanion));
        }
        return FlowLayoutKt.ColorUtils(list, this.WakelockPlusApi, i, intrinsicMeasureScope.ColorUtils(this.FlutterError), this.WakelockPlusApiCompanion);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        if (this.ToggleMessage == LayoutOrientation.Horizontal) {
            return FlowLayoutKt.ColorUtils(list, this.WakelockPlusApi, i, intrinsicMeasureScope.ColorUtils(this.FlutterError), this.WakelockPlusApiCompanion);
        }
        return IsEnabledMessageCompanion(list, i, intrinsicMeasureScope.ColorUtils(this.FlutterError), intrinsicMeasureScope.ColorUtils(this.ColorUtilsCompanion));
    }

    private int ColorUtils(List<? extends IntrinsicMeasurable> p0, int p1, int p2, int p3) {
        return FlowLayoutKt.ColorUtils(p0, this.ToggleMessageCompanion, this.Messages_gKt, p1, p2, p3, this.WakelockPlusApiCompanion);
    }

    private int IsEnabledMessageCompanion(List<? extends IntrinsicMeasurable> p0, int p1, int p2, int p3) {
        return FlowLayoutKt.IsEnabledMessageCompanion(p0, this.ToggleMessageCompanion, this.Messages_gKt, p1, p2, p3, this.WakelockPlusApiCompanion);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FlowMeasurePolicy(ToggleMessage=");
        sb.append(this.ToggleMessage);
        sb.append(", ColorUtils=");
        sb.append(this.ColorUtils);
        sb.append(", WakelockPlusApiCompanionExternalSyntheticLambda0=");
        sb.append(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        sb.append(", FlutterError=");
        sb.append((Object) Dp.ColorUtilsCompanion(this.FlutterError));
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(", ColorUtilsCompanion=");
        sb.append((Object) Dp.ColorUtilsCompanion(this.ColorUtilsCompanion));
        sb.append(", WakelockPlusApiCompanion=");
        sb.append(this.WakelockPlusApiCompanion);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = this.ToggleMessage.hashCode();
        Arrangement.Horizontal horizontal = this.ColorUtils;
        int iHashCode2 = horizontal == null ? 0 : horizontal.hashCode();
        Arrangement.Vertical vertical = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        return (((((((((((((iHashCode * 31) + iHashCode2) * 31) + (vertical != null ? vertical.hashCode() : 0)) * 31) + Dp.IsEnabledMessage(this.FlutterError)) * 31) + this.IsEnabledMessageCompanion.hashCode()) * 31) + this.IsEnabledMessage.hashCode()) * 31) + Dp.IsEnabledMessage(this.ColorUtilsCompanion)) * 31) + this.WakelockPlusApiCompanion;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof FlowMeasurePolicy)) {
            return false;
        }
        FlowMeasurePolicy flowMeasurePolicy = (FlowMeasurePolicy) p0;
        return this.ToggleMessage == flowMeasurePolicy.ToggleMessage && Intrinsics.areEqual(this.ColorUtils, flowMeasurePolicy.ColorUtils) && Intrinsics.areEqual(this.WakelockPlusApiCompanionExternalSyntheticLambda0, flowMeasurePolicy.WakelockPlusApiCompanionExternalSyntheticLambda0) && Dp.ColorUtils(this.FlutterError, flowMeasurePolicy.FlutterError) && this.IsEnabledMessageCompanion == flowMeasurePolicy.IsEnabledMessageCompanion && Intrinsics.areEqual(this.IsEnabledMessage, flowMeasurePolicy.IsEnabledMessage) && Dp.ColorUtils(this.ColorUtilsCompanion, flowMeasurePolicy.ColorUtilsCompanion) && this.WakelockPlusApiCompanion == flowMeasurePolicy.WakelockPlusApiCompanion;
    }
}
