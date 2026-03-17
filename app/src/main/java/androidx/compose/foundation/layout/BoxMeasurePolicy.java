package androidx.compose.foundation.layout;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J,\u0010\u0016\u001a\u00020\u0015*\u00020\u00112\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0005\u001a\u00020\u0014H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/layout/BoxMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "Landroidx/compose/ui/Alignment;", "p0", "", "p1", "<init>", "(Landroidx/compose/ui/Alignment;Z)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/layout/MeasureScope;", "", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessage", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "ColorUtilsCompanion", "Landroidx/compose/ui/Alignment;", "ColorUtils", "Z", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class BoxMeasurePolicy implements MeasurePolicy {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Alignment ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final boolean IsEnabledMessageCompanion;

    public BoxMeasurePolicy(Alignment alignment, boolean z) {
        this.ColorUtils = alignment;
        this.IsEnabledMessageCompanion = z;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final MeasureResult IsEnabledMessage(final MeasureScope measureScope, final List<? extends Measurable> list, long j) {
        int iWakelockPlusApi;
        int iToggleMessage;
        Placeable placeableColorUtilsCompanion;
        if (list.isEmpty()) {
            return measureScope.IsEnabledMessage(Constraints.WakelockPlusApi(j), Constraints.ToggleMessage(j), MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.BoxMeasurePolicy$measure$1
                public final void FlutterError(Placeable.PlacementScope placementScope) {
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                    FlutterError(placementScope);
                    return Unit.INSTANCE;
                }
            });
        }
        long jIsEnabledMessageCompanion = this.IsEnabledMessageCompanion ? j : Constraints.IsEnabledMessageCompanion(j, 0, 0, 0, 0, 10);
        if (list.size() == 1) {
            final Measurable measurable = list.get(0);
            if (!BoxKt.FlutterError(measurable)) {
                placeableColorUtilsCompanion = measurable.ColorUtilsCompanion(jIsEnabledMessageCompanion);
                iWakelockPlusApi = Math.max(Constraints.WakelockPlusApi(j), placeableColorUtilsCompanion.Messages_gKt);
                iToggleMessage = Math.max(Constraints.ToggleMessage(j), placeableColorUtilsCompanion.IsEnabledMessage);
            } else {
                iWakelockPlusApi = Constraints.WakelockPlusApi(j);
                iToggleMessage = Constraints.ToggleMessage(j);
                placeableColorUtilsCompanion = measurable.ColorUtilsCompanion(Constraints.FlutterError.IsEnabledMessageCompanion(Constraints.WakelockPlusApi(j), Constraints.ToggleMessage(j)));
            }
            final int i = iWakelockPlusApi;
            final int i2 = iToggleMessage;
            final Placeable placeable = placeableColorUtilsCompanion;
            return measureScope.IsEnabledMessage(i, i2, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.BoxMeasurePolicy$measure$2
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                    ColorUtilsCompanion(placementScope);
                    return Unit.INSTANCE;
                }

                public final void ColorUtilsCompanion(Placeable.PlacementScope placementScope) {
                    BoxKt.FlutterError(placementScope, placeable, measurable, measureScope.getColorUtilsCompanion(), i, i2, this.ColorUtils);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            });
        }
        final Placeable[] placeableArr = new Placeable[list.size()];
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = Constraints.WakelockPlusApi(j);
        final Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = Constraints.ToggleMessage(j);
        int size = list.size();
        boolean z = false;
        for (int i3 = 0; i3 < size; i3++) {
            Measurable measurable2 = list.get(i3);
            if (BoxKt.FlutterError(measurable2)) {
                z = true;
            } else {
                Placeable placeableColorUtilsCompanion2 = measurable2.ColorUtilsCompanion(jIsEnabledMessageCompanion);
                placeableArr[i3] = placeableColorUtilsCompanion2;
                intRef.element = Math.max(intRef.element, placeableColorUtilsCompanion2.Messages_gKt);
                intRef2.element = Math.max(intRef2.element, placeableColorUtilsCompanion2.IsEnabledMessage);
            }
        }
        if (z) {
            long jIsEnabledMessage = ConstraintsKt.IsEnabledMessage(intRef.element != Integer.MAX_VALUE ? intRef.element : 0, intRef.element, intRef2.element != Integer.MAX_VALUE ? intRef2.element : 0, intRef2.element);
            int size2 = list.size();
            for (int i4 = 0; i4 < size2; i4++) {
                Measurable measurable3 = list.get(i4);
                if (BoxKt.FlutterError(measurable3)) {
                    placeableArr[i4] = measurable3.ColorUtilsCompanion(jIsEnabledMessage);
                }
            }
        }
        return measureScope.IsEnabledMessage(intRef.element, intRef2.element, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.BoxMeasurePolicy$measure$5
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                IsEnabledMessageCompanion(placementScope);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion(Placeable.PlacementScope placementScope) {
                Placeable[] placeableArr2 = placeableArr;
                List<Measurable> list2 = list;
                MeasureScope measureScope2 = measureScope;
                Ref.IntRef intRef3 = intRef;
                Ref.IntRef intRef4 = intRef2;
                BoxMeasurePolicy boxMeasurePolicy = this;
                int length = placeableArr2.length;
                int i5 = 0;
                int i6 = 0;
                while (i5 < length) {
                    Placeable placeable2 = placeableArr2[i5];
                    Intrinsics.checkNotNull(placeable2, "");
                    BoxKt.FlutterError(placementScope, placeable2, list2.get(i6), measureScope2.getColorUtilsCompanion(), intRef3.element, intRef4.element, boxMeasurePolicy.ColorUtils);
                    i5++;
                    i6++;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }
        });
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BoxMeasurePolicy(ColorUtils=");
        sb.append(this.ColorUtils);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(')');
        return sb.toString();
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final /* synthetic */ int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return MeasurePolicy.CC.FlutterError(this, intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final /* synthetic */ int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return MeasurePolicy.CC.IsEnabledMessageCompanion(this, intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final /* synthetic */ int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return MeasurePolicy.CC.ColorUtilsCompanion(this, intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final /* synthetic */ int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return MeasurePolicy.CC.IsEnabledMessage(this, intrinsicMeasureScope, list, i);
    }

    public final int hashCode() {
        return (this.ColorUtils.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessageCompanion);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof BoxMeasurePolicy)) {
            return false;
        }
        BoxMeasurePolicy boxMeasurePolicy = (BoxMeasurePolicy) p0;
        return Intrinsics.areEqual(this.ColorUtils, boxMeasurePolicy.ColorUtils) && this.IsEnabledMessageCompanion == boxMeasurePolicy.IsEnabledMessageCompanion;
    }
}
