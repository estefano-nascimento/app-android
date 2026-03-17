package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0080\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0003\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001d\u001a\u00020\u0014*\u00020\u001a2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0005\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010\u001f\u001a\u00020\u0014*\u00020\u001a2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0005\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ,\u0010$\u001a\u00020#*\u00020 2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020!0\u001b2\u0006\u0010\u0005\u001a\u00020\"H\u0016ø\u0001\u0000¢\u0006\u0004\b$\u0010%J)\u0010&\u001a\u00020\u0014*\u00020\u001a2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0005\u001a\u00020\u0014H\u0016¢\u0006\u0004\b&\u0010\u001eJ)\u0010'\u001a\u00020\u0014*\u00020\u001a2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0005\u001a\u00020\u0014H\u0016¢\u0006\u0004\b'\u0010\u001eR\u0017\u0010\u001f\u001a\u00020\b8\u0002X\u0082\u0004ø\u0001\u0001¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u001d\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010)R\u0014\u0010$\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010*R\u0016\u0010'\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010+R\u0014\u0010&\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010,R\u0016\u0010-\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/layout/RowColumnMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "Landroidx/compose/foundation/layout/LayoutOrientation;", "p0", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "p1", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "p2", "Landroidx/compose/ui/unit/Dp;", "p3", "Landroidx/compose/foundation/layout/SizeMode;", "p4", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "p5", "<init>", "(Landroidx/compose/foundation/layout/LayoutOrientation;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;FLandroidx/compose/foundation/layout/SizeMode;Landroidx/compose/foundation/layout/CrossAxisAlignment;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "ColorUtilsCompanion", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Ljava/util/List;I)I", "ColorUtils", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessage", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "FlutterError", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "Landroidx/compose/foundation/layout/SizeMode;", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "Landroidx/compose/foundation/layout/LayoutOrientation;", "WakelockPlusApiCompanion", "Landroidx/compose/foundation/layout/Arrangement$Vertical;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class RowColumnMeasurePolicy implements MeasurePolicy {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final LayoutOrientation FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SizeMode IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final CrossAxisAlignment ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Arrangement.Horizontal IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final float ColorUtils;
    private final Arrangement.Vertical WakelockPlusApiCompanion;

    private RowColumnMeasurePolicy(LayoutOrientation layoutOrientation, Arrangement.Horizontal horizontal, Arrangement.Vertical vertical, float f, SizeMode sizeMode, CrossAxisAlignment crossAxisAlignment) {
        this.FlutterError = layoutOrientation;
        this.IsEnabledMessageCompanion = horizontal;
        this.WakelockPlusApiCompanion = vertical;
        this.ColorUtils = f;
        this.IsEnabledMessage = sizeMode;
        this.ColorUtilsCompanion = crossAxisAlignment;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final MeasureResult IsEnabledMessage(final MeasureScope measureScope, List<? extends Measurable> list, long j) {
        int flutterError;
        int colorUtils;
        final RowColumnMeasurementHelper rowColumnMeasurementHelper = new RowColumnMeasurementHelper(this.FlutterError, this.IsEnabledMessageCompanion, this.WakelockPlusApiCompanion, this.ColorUtils, this.IsEnabledMessage, this.ColorUtilsCompanion, list, new Placeable[list.size()], null);
        final RowColumnMeasureHelperResult rowColumnMeasureHelperResultIsEnabledMessage = rowColumnMeasurementHelper.IsEnabledMessage(measureScope, j, 0, list.size());
        if (this.FlutterError == LayoutOrientation.Horizontal) {
            flutterError = rowColumnMeasureHelperResultIsEnabledMessage.getColorUtils();
            colorUtils = rowColumnMeasureHelperResultIsEnabledMessage.getFlutterError();
        } else {
            flutterError = rowColumnMeasureHelperResultIsEnabledMessage.getFlutterError();
            colorUtils = rowColumnMeasureHelperResultIsEnabledMessage.getColorUtils();
        }
        return measureScope.IsEnabledMessage(flutterError, colorUtils, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.RowColumnMeasurePolicy$measure$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                IsEnabledMessage(placementScope);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage(Placeable.PlacementScope placementScope) {
                rowColumnMeasurementHelper.IsEnabledMessageCompanion(placementScope, rowColumnMeasureHelperResultIsEnabledMessage, 0, measureScope.getColorUtilsCompanion());
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return ((Number) RowColumnImplKt.IsEnabledMessage(this.FlutterError).invoke(list, Integer.valueOf(i), Integer.valueOf(intrinsicMeasureScope.ColorUtils(this.ColorUtils)))).intValue();
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return ((Number) RowColumnImplKt.IsEnabledMessageCompanion(this.FlutterError).invoke(list, Integer.valueOf(i), Integer.valueOf(intrinsicMeasureScope.ColorUtils(this.ColorUtils)))).intValue();
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return ((Number) RowColumnImplKt.ColorUtils(this.FlutterError).invoke(list, Integer.valueOf(i), Integer.valueOf(intrinsicMeasureScope.ColorUtils(this.ColorUtils)))).intValue();
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return ((Number) RowColumnImplKt.ColorUtilsCompanion(this.FlutterError).invoke(list, Integer.valueOf(i), Integer.valueOf(intrinsicMeasureScope.ColorUtils(this.ColorUtils)))).intValue();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RowColumnMeasurePolicy(FlutterError=");
        sb.append(this.FlutterError);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", WakelockPlusApiCompanion=");
        sb.append(this.WakelockPlusApiCompanion);
        sb.append(", ColorUtils=");
        sb.append((Object) Dp.ColorUtilsCompanion(this.ColorUtils));
        sb.append(", IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(", ColorUtilsCompanion=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = this.FlutterError.hashCode();
        Arrangement.Horizontal horizontal = this.IsEnabledMessageCompanion;
        int iHashCode2 = horizontal == null ? 0 : horizontal.hashCode();
        Arrangement.Vertical vertical = this.WakelockPlusApiCompanion;
        return (((((((((iHashCode * 31) + iHashCode2) * 31) + (vertical != null ? vertical.hashCode() : 0)) * 31) + Dp.IsEnabledMessage(this.ColorUtils)) * 31) + this.IsEnabledMessage.hashCode()) * 31) + this.ColorUtilsCompanion.hashCode();
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof RowColumnMeasurePolicy)) {
            return false;
        }
        RowColumnMeasurePolicy rowColumnMeasurePolicy = (RowColumnMeasurePolicy) p0;
        return this.FlutterError == rowColumnMeasurePolicy.FlutterError && Intrinsics.areEqual(this.IsEnabledMessageCompanion, rowColumnMeasurePolicy.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.WakelockPlusApiCompanion, rowColumnMeasurePolicy.WakelockPlusApiCompanion) && Dp.ColorUtils(this.ColorUtils, rowColumnMeasurePolicy.ColorUtils) && this.IsEnabledMessage == rowColumnMeasurePolicy.IsEnabledMessage && Intrinsics.areEqual(this.ColorUtilsCompanion, rowColumnMeasurePolicy.ColorUtilsCompanion);
    }

    public /* synthetic */ RowColumnMeasurePolicy(LayoutOrientation layoutOrientation, Arrangement.Horizontal horizontal, Arrangement.Vertical vertical, float f, SizeMode sizeMode, CrossAxisAlignment crossAxisAlignment, DefaultConstructorMarker defaultConstructorMarker) {
        this(layoutOrientation, horizontal, vertical, f, sizeMode, crossAxisAlignment);
    }
}
