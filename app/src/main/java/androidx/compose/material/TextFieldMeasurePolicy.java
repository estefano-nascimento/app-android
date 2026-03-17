package androidx.compose.material;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ?\u0010\u000e\u001a\u00020\f2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\f2\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJC\u0010\u0011\u001a\u00020\f*\u00020\u00102\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\f2\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u000e\u001a\u00020\f*\u00020\u00102\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u0013J)\u0010\u0014\u001a\u00020\f*\u00020\u00102\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J,\u0010\u0011\u001a\u00020\u0018*\u00020\u00152\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00160\n2\u0006\u0010\u0005\u001a\u00020\u0017H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0019J)\u0010\u001a\u001a\u00020\f*\u00020\u00102\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001a\u0010\u0013J)\u0010\u001b\u001a\u00020\f*\u00020\u00102\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u0013R\u0014\u0010\u001b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001cR\u0014\u0010\u001a\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001dR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/material/TextFieldMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "", "p0", "", "p1", "Landroidx/compose/foundation/layout/PaddingValues;", "p2", "<init>", "(ZFLandroidx/compose/foundation/layout/PaddingValues;)V", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "", "Lkotlin/Function2;", "ColorUtilsCompanion", "(Ljava/util/List;ILkotlin/jvm/functions/Function2;)I", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "IsEnabledMessage", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Ljava/util/List;ILkotlin/jvm/functions/Function2;)I", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Ljava/util/List;I)I", "ColorUtils", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "FlutterError", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "Landroidx/compose/foundation/layout/PaddingValues;", "Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class TextFieldMeasurePolicy implements MeasurePolicy {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final PaddingValues FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final boolean IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final float IsEnabledMessageCompanion;

    public TextFieldMeasurePolicy(boolean z, float f, PaddingValues paddingValues) {
        this.IsEnabledMessage = z;
        this.IsEnabledMessageCompanion = f;
        this.FlutterError = paddingValues;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final MeasureResult IsEnabledMessage(final MeasureScope measureScope, List<? extends Measurable> list, long j) {
        Measurable measurable;
        Measurable measurable2;
        Measurable measurable3;
        int iIsEnabledMessageCompanion;
        Measurable measurable4;
        TextFieldMeasurePolicy textFieldMeasurePolicy = this;
        List<? extends Measurable> list2 = list;
        final int iColorUtils = measureScope.ColorUtils(textFieldMeasurePolicy.FlutterError.getFlutterError());
        int iColorUtils2 = measureScope.ColorUtils(textFieldMeasurePolicy.FlutterError.getColorUtils());
        final int iColorUtils3 = measureScope.ColorUtils(TextFieldKt.ColorUtilsCompanion());
        long jIsEnabledMessageCompanion = Constraints.IsEnabledMessageCompanion(j, 0, 0, 0, 0, 10);
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                measurable = null;
                break;
            }
            measurable = list2.get(i);
            if (Intrinsics.areEqual(LayoutIdKt.ColorUtils(measurable), "Leading")) {
                break;
            }
            i++;
        }
        Measurable measurable5 = measurable;
        Placeable placeableColorUtilsCompanion = measurable5 != null ? measurable5.ColorUtilsCompanion(jIsEnabledMessageCompanion) : null;
        int iIsEnabledMessage = TextFieldImplKt.IsEnabledMessage(placeableColorUtilsCompanion);
        int size2 = list.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size2) {
                measurable2 = null;
                break;
            }
            measurable2 = list2.get(i2);
            if (Intrinsics.areEqual(LayoutIdKt.ColorUtils(measurable2), "Trailing")) {
                break;
            }
            i2++;
        }
        Measurable measurable6 = measurable2;
        Placeable placeableColorUtilsCompanion2 = measurable6 != null ? measurable6.ColorUtilsCompanion(ConstraintsKt.IsEnabledMessageCompanion(jIsEnabledMessageCompanion, -iIsEnabledMessage, 0, 2)) : null;
        int i3 = -iColorUtils2;
        int i4 = -(iIsEnabledMessage + TextFieldImplKt.IsEnabledMessage(placeableColorUtilsCompanion2));
        long jFlutterError = ConstraintsKt.FlutterError(jIsEnabledMessageCompanion, i4, i3);
        int size3 = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size3) {
                measurable3 = null;
                break;
            }
            measurable3 = list2.get(i5);
            int i6 = size3;
            if (Intrinsics.areEqual(LayoutIdKt.ColorUtils(measurable3), "Label")) {
                break;
            }
            i5++;
            size3 = i6;
        }
        Measurable measurable7 = measurable3;
        Placeable placeableColorUtilsCompanion3 = measurable7 != null ? measurable7.ColorUtilsCompanion(jFlutterError) : null;
        if (placeableColorUtilsCompanion3 != null) {
            iIsEnabledMessageCompanion = placeableColorUtilsCompanion3.IsEnabledMessageCompanion(AlignmentLineKt.ColorUtilsCompanion());
            if (iIsEnabledMessageCompanion == Integer.MIN_VALUE) {
                iIsEnabledMessageCompanion = placeableColorUtilsCompanion3.IsEnabledMessage;
            }
        } else {
            iIsEnabledMessageCompanion = 0;
        }
        final int iMax = Math.max(iIsEnabledMessageCompanion, iColorUtils);
        long jFlutterError2 = ConstraintsKt.FlutterError(Constraints.IsEnabledMessageCompanion(j, 0, 0, 0, 0, 11), i4, placeableColorUtilsCompanion3 != null ? (i3 - iColorUtils3) - iMax : (-iColorUtils) - iColorUtils2);
        int size4 = list.size();
        int i7 = 0;
        while (i7 < size4) {
            Measurable measurable8 = list2.get(i7);
            int i8 = size4;
            if (Intrinsics.areEqual(LayoutIdKt.ColorUtils(measurable8), "TextField")) {
                final Placeable placeableColorUtilsCompanion4 = measurable8.ColorUtilsCompanion(jFlutterError2);
                long jIsEnabledMessageCompanion2 = Constraints.IsEnabledMessageCompanion(jFlutterError2, 0, 0, 0, 0, 14);
                int size5 = list.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size5) {
                        measurable4 = null;
                        break;
                    }
                    measurable4 = list2.get(i9);
                    int i10 = size5;
                    if (Intrinsics.areEqual(LayoutIdKt.ColorUtils(measurable4), "Hint")) {
                        break;
                    }
                    i9++;
                    list2 = list;
                    size5 = i10;
                }
                Measurable measurable9 = measurable4;
                Placeable placeableColorUtilsCompanion5 = measurable9 != null ? measurable9.ColorUtilsCompanion(jIsEnabledMessageCompanion2) : null;
                final int iMax2 = Math.max(TextFieldImplKt.IsEnabledMessage(placeableColorUtilsCompanion) + Math.max(placeableColorUtilsCompanion4.Messages_gKt, Math.max(TextFieldImplKt.IsEnabledMessage(placeableColorUtilsCompanion3), TextFieldImplKt.IsEnabledMessage(placeableColorUtilsCompanion5))) + TextFieldImplKt.IsEnabledMessage(placeableColorUtilsCompanion2), Constraints.WakelockPlusApi(j));
                final int iColorUtilsCompanion = TextFieldKt.ColorUtilsCompanion(placeableColorUtilsCompanion4.IsEnabledMessage, placeableColorUtilsCompanion3 != null, iMax, TextFieldImplKt.ColorUtils(placeableColorUtilsCompanion), TextFieldImplKt.ColorUtils(placeableColorUtilsCompanion2), TextFieldImplKt.ColorUtils(placeableColorUtilsCompanion5), j, measureScope.getColorUtilsCompanion(), textFieldMeasurePolicy.FlutterError);
                final Placeable placeable = placeableColorUtilsCompanion3;
                final int i11 = iIsEnabledMessageCompanion;
                final Placeable placeable2 = placeableColorUtilsCompanion5;
                final Placeable placeable3 = placeableColorUtilsCompanion;
                final Placeable placeable4 = placeableColorUtilsCompanion2;
                return measureScope.IsEnabledMessage(iMax2, iColorUtilsCompanion, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.TextFieldMeasurePolicy$measure$1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                        FlutterError(placementScope);
                        return Unit.INSTANCE;
                    }

                    public final void FlutterError(Placeable.PlacementScope placementScope) {
                        if (placeable != null) {
                            int iCoerceAtLeast = RangesKt.coerceAtLeast(iColorUtils - i11, 0);
                            TextFieldKt.IsEnabledMessageCompanion(placementScope, iMax2, iColorUtilsCompanion, placeableColorUtilsCompanion4, placeable, placeable2, placeable3, placeable4, this.IsEnabledMessage, iCoerceAtLeast, iMax + iColorUtils3, this.IsEnabledMessageCompanion, measureScope.getColorUtilsCompanion());
                            return;
                        }
                        TextFieldKt.ColorUtils(placementScope, iMax2, iColorUtilsCompanion, placeableColorUtilsCompanion4, placeable2, placeable3, placeable4, this.IsEnabledMessage, measureScope.getColorUtilsCompanion(), this.FlutterError);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                });
            }
            i7++;
            textFieldMeasurePolicy = this;
            list2 = list;
            size4 = i8;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return IsEnabledMessage(intrinsicMeasureScope, list, i, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.material.TextFieldMeasurePolicy$maxIntrinsicHeight$1
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num) {
                return FlutterError(intrinsicMeasurable, num.intValue());
            }

            public final Integer FlutterError(IntrinsicMeasurable intrinsicMeasurable, int i2) {
                return Integer.valueOf(intrinsicMeasurable.ColorUtilsCompanion(i2));
            }
        });
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return IsEnabledMessage(intrinsicMeasureScope, list, i, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.material.TextFieldMeasurePolicy$minIntrinsicHeight$1
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num) {
                return ColorUtils(intrinsicMeasurable, num.intValue());
            }

            public final Integer ColorUtils(IntrinsicMeasurable intrinsicMeasurable, int i2) {
                return Integer.valueOf(intrinsicMeasurable.IsEnabledMessage(i2));
            }
        });
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return ColorUtilsCompanion(list, i, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.material.TextFieldMeasurePolicy$maxIntrinsicWidth$1
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num) {
                return IsEnabledMessage(intrinsicMeasurable, num.intValue());
            }

            public final Integer IsEnabledMessage(IntrinsicMeasurable intrinsicMeasurable, int i2) {
                return Integer.valueOf(intrinsicMeasurable.ColorUtils(i2));
            }
        });
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return ColorUtilsCompanion(list, i, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.material.TextFieldMeasurePolicy$minIntrinsicWidth$1
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num) {
                return ColorUtilsCompanion(intrinsicMeasurable, num.intValue());
            }

            public final Integer ColorUtilsCompanion(IntrinsicMeasurable intrinsicMeasurable, int i2) {
                return Integer.valueOf(intrinsicMeasurable.IsEnabledMessageCompanion(i2));
            }
        });
    }

    private static int ColorUtilsCompanion(List<? extends IntrinsicMeasurable> p0, int p1, Function2<? super IntrinsicMeasurable, ? super Integer, Integer> p2) {
        IntrinsicMeasurable intrinsicMeasurable;
        IntrinsicMeasurable intrinsicMeasurable2;
        IntrinsicMeasurable intrinsicMeasurable3;
        IntrinsicMeasurable intrinsicMeasurable4;
        int size = p0.size();
        for (int i = 0; i < size; i++) {
            IntrinsicMeasurable intrinsicMeasurable5 = p0.get(i);
            if (Intrinsics.areEqual(TextFieldImplKt.IsEnabledMessageCompanion(intrinsicMeasurable5), "TextField")) {
                int iIntValue = p2.invoke(intrinsicMeasurable5, Integer.valueOf(p1)).intValue();
                int size2 = p0.size();
                int i2 = 0;
                while (true) {
                    intrinsicMeasurable = null;
                    if (i2 >= size2) {
                        intrinsicMeasurable2 = null;
                        break;
                    }
                    intrinsicMeasurable2 = p0.get(i2);
                    if (Intrinsics.areEqual(TextFieldImplKt.IsEnabledMessageCompanion(intrinsicMeasurable2), "Label")) {
                        break;
                    }
                    i2++;
                }
                IntrinsicMeasurable intrinsicMeasurable6 = intrinsicMeasurable2;
                int iIntValue2 = intrinsicMeasurable6 != null ? p2.invoke(intrinsicMeasurable6, Integer.valueOf(p1)).intValue() : 0;
                int size3 = p0.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size3) {
                        intrinsicMeasurable3 = null;
                        break;
                    }
                    intrinsicMeasurable3 = p0.get(i3);
                    if (Intrinsics.areEqual(TextFieldImplKt.IsEnabledMessageCompanion(intrinsicMeasurable3), "Trailing")) {
                        break;
                    }
                    i3++;
                }
                IntrinsicMeasurable intrinsicMeasurable7 = intrinsicMeasurable3;
                int iIntValue3 = intrinsicMeasurable7 != null ? p2.invoke(intrinsicMeasurable7, Integer.valueOf(p1)).intValue() : 0;
                int size4 = p0.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size4) {
                        intrinsicMeasurable4 = null;
                        break;
                    }
                    intrinsicMeasurable4 = p0.get(i4);
                    if (Intrinsics.areEqual(TextFieldImplKt.IsEnabledMessageCompanion(intrinsicMeasurable4), "Leading")) {
                        break;
                    }
                    i4++;
                }
                IntrinsicMeasurable intrinsicMeasurable8 = intrinsicMeasurable4;
                int iIntValue4 = intrinsicMeasurable8 != null ? p2.invoke(intrinsicMeasurable8, Integer.valueOf(p1)).intValue() : 0;
                int size5 = p0.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size5) {
                        break;
                    }
                    IntrinsicMeasurable intrinsicMeasurable9 = p0.get(i5);
                    if (Intrinsics.areEqual(TextFieldImplKt.IsEnabledMessageCompanion(intrinsicMeasurable9), "Hint")) {
                        intrinsicMeasurable = intrinsicMeasurable9;
                        break;
                    }
                    i5++;
                }
                IntrinsicMeasurable intrinsicMeasurable10 = intrinsicMeasurable;
                return Math.max(iIntValue4 + Math.max(iIntValue, Math.max(iIntValue2, intrinsicMeasurable10 != null ? p2.invoke(intrinsicMeasurable10, Integer.valueOf(p1)).intValue() : 0)) + iIntValue3, Constraints.WakelockPlusApi(TextFieldImplKt.ColorUtils()));
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    private final int IsEnabledMessage(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i, Function2<? super IntrinsicMeasurable, ? super Integer, Integer> function2) {
        IntrinsicMeasurable intrinsicMeasurable;
        IntrinsicMeasurable intrinsicMeasurable2;
        int iColorUtils;
        int iIntValue;
        IntrinsicMeasurable intrinsicMeasurable3;
        int iIntValue2;
        IntrinsicMeasurable intrinsicMeasurable4;
        int size = list.size();
        int i2 = 0;
        while (true) {
            intrinsicMeasurable = null;
            if (i2 >= size) {
                intrinsicMeasurable2 = null;
                break;
            }
            intrinsicMeasurable2 = list.get(i2);
            if (Intrinsics.areEqual(TextFieldImplKt.IsEnabledMessageCompanion(intrinsicMeasurable2), "Leading")) {
                break;
            }
            i2++;
        }
        IntrinsicMeasurable intrinsicMeasurable5 = intrinsicMeasurable2;
        if (intrinsicMeasurable5 != null) {
            iColorUtils = i - intrinsicMeasurable5.ColorUtils(Integer.MAX_VALUE);
            iIntValue = function2.invoke(intrinsicMeasurable5, Integer.valueOf(i)).intValue();
        } else {
            iColorUtils = i;
            iIntValue = 0;
        }
        int size2 = list.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size2) {
                intrinsicMeasurable3 = null;
                break;
            }
            intrinsicMeasurable3 = list.get(i3);
            if (Intrinsics.areEqual(TextFieldImplKt.IsEnabledMessageCompanion(intrinsicMeasurable3), "Trailing")) {
                break;
            }
            i3++;
        }
        IntrinsicMeasurable intrinsicMeasurable6 = intrinsicMeasurable3;
        if (intrinsicMeasurable6 != null) {
            iColorUtils -= intrinsicMeasurable6.ColorUtils(Integer.MAX_VALUE);
            iIntValue2 = function2.invoke(intrinsicMeasurable6, Integer.valueOf(i)).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size3) {
                intrinsicMeasurable4 = null;
                break;
            }
            intrinsicMeasurable4 = list.get(i4);
            if (Intrinsics.areEqual(TextFieldImplKt.IsEnabledMessageCompanion(intrinsicMeasurable4), "Label")) {
                break;
            }
            i4++;
        }
        IntrinsicMeasurable intrinsicMeasurable7 = intrinsicMeasurable4;
        int iIntValue3 = intrinsicMeasurable7 != null ? function2.invoke(intrinsicMeasurable7, Integer.valueOf(iColorUtils)).intValue() : 0;
        int size4 = list.size();
        for (int i5 = 0; i5 < size4; i5++) {
            IntrinsicMeasurable intrinsicMeasurable8 = list.get(i5);
            if (Intrinsics.areEqual(TextFieldImplKt.IsEnabledMessageCompanion(intrinsicMeasurable8), "TextField")) {
                int iIntValue4 = function2.invoke(intrinsicMeasurable8, Integer.valueOf(iColorUtils)).intValue();
                int size5 = list.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size5) {
                        break;
                    }
                    IntrinsicMeasurable intrinsicMeasurable9 = list.get(i6);
                    if (Intrinsics.areEqual(TextFieldImplKt.IsEnabledMessageCompanion(intrinsicMeasurable9), "Hint")) {
                        intrinsicMeasurable = intrinsicMeasurable9;
                        break;
                    }
                    i6++;
                }
                IntrinsicMeasurable intrinsicMeasurable10 = intrinsicMeasurable;
                return TextFieldKt.ColorUtilsCompanion(iIntValue4, iIntValue3 > 0, iIntValue3, iIntValue, iIntValue2, intrinsicMeasurable10 != null ? function2.invoke(intrinsicMeasurable10, Integer.valueOf(iColorUtils)).intValue() : 0, TextFieldImplKt.ColorUtils(), intrinsicMeasureScope.getColorUtilsCompanion(), this.FlutterError);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
