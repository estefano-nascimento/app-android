package androidx.compose.material;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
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
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.util.MathHelpersKt;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B3\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJC\u0010\u0013\u001a\u00020\u0011*\u00020\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0007\u001a\u00020\u00112\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014JC\u0010\u0015\u001a\u00020\u0011*\u00020\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0007\u001a\u00020\u00112\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J)\u0010\u0015\u001a\u00020\u0011*\u00020\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0007\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0017\u001a\u00020\u0011*\u00020\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0007\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J,\u0010\u0013\u001a\u00020\u001b*\u00020\u00182\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00190\u000f2\u0006\u0010\u0007\u001a\u00020\u001aH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u001cJ)\u0010\u001d\u001a\u00020\u0011*\u00020\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0007\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001d\u0010\u0016J)\u0010\u001e\u001a\u00020\u0011*\u00020\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0007\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u0016R\u0014\u0010\u001d\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR \u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010 R\u0014\u0010\u001e\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010!R\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\"\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/material/OutlinedTextFieldMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "Lkotlin/Function1;", "Landroidx/compose/ui/geometry/Size;", "", "p0", "", "p1", "", "p2", "Landroidx/compose/foundation/layout/PaddingValues;", "p3", "<init>", "(Lkotlin/jvm/functions/Function1;ZFLandroidx/compose/foundation/layout/PaddingValues;)V", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "", "Lkotlin/Function2;", "IsEnabledMessage", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Ljava/util/List;ILkotlin/jvm/functions/Function2;)I", "ColorUtilsCompanion", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Ljava/util/List;I)I", "ColorUtils", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "FlutterError", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "Lkotlin/jvm/functions/Function1;", "Landroidx/compose/foundation/layout/PaddingValues;", "Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class OutlinedTextFieldMeasurePolicy implements MeasurePolicy {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function1<Size, Unit> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final PaddingValues IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final float FlutterError;

    /* JADX WARN: Multi-variable type inference failed */
    public OutlinedTextFieldMeasurePolicy(Function1<? super Size, Unit> function1, boolean z, float f, PaddingValues paddingValues) {
        this.ColorUtils = function1;
        this.ColorUtilsCompanion = z;
        this.FlutterError = f;
        this.IsEnabledMessageCompanion = paddingValues;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final MeasureResult IsEnabledMessage(final MeasureScope measureScope, List<? extends Measurable> list, long j) {
        Measurable measurable;
        Measurable measurable2;
        Measurable measurable3;
        Measurable measurable4;
        int iColorUtils = measureScope.ColorUtils(this.IsEnabledMessageCompanion.getColorUtils());
        long jIsEnabledMessageCompanion = Constraints.IsEnabledMessageCompanion(j, 0, 0, 0, 0, 10);
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                measurable = null;
                break;
            }
            measurable = list.get(i);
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
            measurable2 = list.get(i2);
            if (Intrinsics.areEqual(LayoutIdKt.ColorUtils(measurable2), "Trailing")) {
                break;
            }
            i2++;
        }
        Measurable measurable6 = measurable2;
        Placeable placeableColorUtilsCompanion2 = measurable6 != null ? measurable6.ColorUtilsCompanion(ConstraintsKt.IsEnabledMessageCompanion(jIsEnabledMessageCompanion, -iIsEnabledMessage, 0, 2)) : null;
        int iIsEnabledMessage2 = TextFieldImplKt.IsEnabledMessage(placeableColorUtilsCompanion2);
        int iColorUtils2 = measureScope.ColorUtils(this.IsEnabledMessageCompanion.ColorUtilsCompanion(measureScope.getColorUtilsCompanion())) + measureScope.ColorUtils(this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(measureScope.getColorUtilsCompanion()));
        int i3 = -(iIsEnabledMessage + iIsEnabledMessage2);
        int i4 = -iColorUtils;
        long jFlutterError = ConstraintsKt.FlutterError(jIsEnabledMessageCompanion, MathHelpersKt.IsEnabledMessageCompanion(i3 - iColorUtils2, -iColorUtils2, this.FlutterError), i4);
        int size3 = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size3) {
                measurable3 = null;
                break;
            }
            measurable3 = list.get(i5);
            if (Intrinsics.areEqual(LayoutIdKt.ColorUtils(measurable3), "Label")) {
                break;
            }
            i5++;
        }
        Measurable measurable7 = measurable3;
        Placeable placeableColorUtilsCompanion3 = measurable7 != null ? measurable7.ColorUtilsCompanion(jFlutterError) : null;
        if (placeableColorUtilsCompanion3 != null) {
            this.ColorUtils.invoke(Size.ColorUtils(SizeKt.ColorUtils(placeableColorUtilsCompanion3.Messages_gKt, placeableColorUtilsCompanion3.IsEnabledMessage)));
        }
        long jIsEnabledMessageCompanion2 = Constraints.IsEnabledMessageCompanion(ConstraintsKt.FlutterError(j, i3, i4 - Math.max(TextFieldImplKt.ColorUtils(placeableColorUtilsCompanion3) / 2, measureScope.ColorUtils(this.IsEnabledMessageCompanion.getFlutterError()))), 0, 0, 0, 0, 11);
        int size4 = list.size();
        for (int i6 = 0; i6 < size4; i6++) {
            Measurable measurable8 = list.get(i6);
            if (Intrinsics.areEqual(LayoutIdKt.ColorUtils(measurable8), "TextField")) {
                final Placeable placeableColorUtilsCompanion4 = measurable8.ColorUtilsCompanion(jIsEnabledMessageCompanion2);
                long jIsEnabledMessageCompanion3 = Constraints.IsEnabledMessageCompanion(jIsEnabledMessageCompanion2, 0, 0, 0, 0, 14);
                int size5 = list.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size5) {
                        measurable4 = null;
                        break;
                    }
                    measurable4 = list.get(i7);
                    int i8 = size5;
                    if (Intrinsics.areEqual(LayoutIdKt.ColorUtils(measurable4), "Hint")) {
                        break;
                    }
                    i7++;
                    size5 = i8;
                }
                Measurable measurable9 = measurable4;
                Placeable placeableColorUtilsCompanion5 = measurable9 != null ? measurable9.ColorUtilsCompanion(jIsEnabledMessageCompanion3) : null;
                int iIsEnabledMessage3 = TextFieldImplKt.IsEnabledMessage(placeableColorUtilsCompanion);
                int iIsEnabledMessage4 = TextFieldImplKt.IsEnabledMessage(placeableColorUtilsCompanion2);
                int i9 = placeableColorUtilsCompanion4.Messages_gKt;
                int iIsEnabledMessage5 = TextFieldImplKt.IsEnabledMessage(placeableColorUtilsCompanion3);
                int iIsEnabledMessage6 = TextFieldImplKt.IsEnabledMessage(placeableColorUtilsCompanion5);
                float f = this.FlutterError;
                float fColorUtils = measureScope.getColorUtilsCompanion();
                PaddingValues paddingValues = this.IsEnabledMessageCompanion;
                final int iMax = Math.max(iIsEnabledMessage3 + Math.max(i9, Math.max(MathHelpersKt.IsEnabledMessageCompanion(iIsEnabledMessage5, 0, f), iIsEnabledMessage6)) + iIsEnabledMessage4, Math.max(MathKt.roundToInt((iIsEnabledMessage5 + (Dp.FlutterError(paddingValues.ColorUtilsCompanion(LayoutDirection.Ltr) + paddingValues.IsEnabledMessageCompanion(LayoutDirection.Ltr)) * fColorUtils)) * f), Constraints.WakelockPlusApi(j)));
                final int iColorUtils3 = OutlinedTextFieldKt.ColorUtils(TextFieldImplKt.ColorUtils(placeableColorUtilsCompanion), TextFieldImplKt.ColorUtils(placeableColorUtilsCompanion2), placeableColorUtilsCompanion4.IsEnabledMessage, TextFieldImplKt.ColorUtils(placeableColorUtilsCompanion3), TextFieldImplKt.ColorUtils(placeableColorUtilsCompanion5), this.FlutterError, j, measureScope.getColorUtilsCompanion(), this.IsEnabledMessageCompanion);
                int size6 = list.size();
                for (int i10 = 0; i10 < size6; i10++) {
                    Measurable measurable10 = list.get(i10);
                    if (Intrinsics.areEqual(LayoutIdKt.ColorUtils(measurable10), "border")) {
                        final Placeable placeableColorUtilsCompanion6 = measurable10.ColorUtilsCompanion(ConstraintsKt.IsEnabledMessage(iMax != Integer.MAX_VALUE ? iMax : 0, iMax, iColorUtils3 != Integer.MAX_VALUE ? iColorUtils3 : 0, iColorUtils3));
                        final Placeable placeable = placeableColorUtilsCompanion;
                        final Placeable placeable2 = placeableColorUtilsCompanion2;
                        final Placeable placeable3 = placeableColorUtilsCompanion3;
                        final Placeable placeable4 = placeableColorUtilsCompanion5;
                        return measureScope.IsEnabledMessage(iMax, iColorUtils3, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.OutlinedTextFieldMeasurePolicy$measure$2
                            @Override // kotlin.jvm.functions.Function1
                            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                FlutterError(placementScope);
                                return Unit.INSTANCE;
                            }

                            public final void FlutterError(Placeable.PlacementScope placementScope) {
                                OutlinedTextFieldKt.IsEnabledMessage(placementScope, iColorUtils3, iMax, placeable, placeable2, placeableColorUtilsCompanion4, placeable3, placeable4, placeableColorUtilsCompanion6, this.FlutterError, this.ColorUtilsCompanion, measureScope.getColorUtilsCompanion(), measureScope.getColorUtilsCompanion(), this.IsEnabledMessageCompanion);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }
                        });
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return IsEnabledMessage(intrinsicMeasureScope, list, i, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.material.OutlinedTextFieldMeasurePolicy$maxIntrinsicHeight$1
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num) {
                return ColorUtilsCompanion(intrinsicMeasurable, num.intValue());
            }

            public final Integer ColorUtilsCompanion(IntrinsicMeasurable intrinsicMeasurable, int i2) {
                return Integer.valueOf(intrinsicMeasurable.ColorUtilsCompanion(i2));
            }
        });
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return IsEnabledMessage(intrinsicMeasureScope, list, i, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.material.OutlinedTextFieldMeasurePolicy$minIntrinsicHeight$1
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num) {
                return IsEnabledMessage(intrinsicMeasurable, num.intValue());
            }

            public final Integer IsEnabledMessage(IntrinsicMeasurable intrinsicMeasurable, int i2) {
                return Integer.valueOf(intrinsicMeasurable.IsEnabledMessage(i2));
            }
        });
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return ColorUtilsCompanion(intrinsicMeasureScope, list, i, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.material.OutlinedTextFieldMeasurePolicy$maxIntrinsicWidth$1
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num) {
                return FlutterError(intrinsicMeasurable, num.intValue());
            }

            public final Integer FlutterError(IntrinsicMeasurable intrinsicMeasurable, int i2) {
                return Integer.valueOf(intrinsicMeasurable.ColorUtils(i2));
            }
        });
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return ColorUtilsCompanion(intrinsicMeasureScope, list, i, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.material.OutlinedTextFieldMeasurePolicy$minIntrinsicWidth$1
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num) {
                return IsEnabledMessageCompanion(intrinsicMeasurable, num.intValue());
            }

            public final Integer IsEnabledMessageCompanion(IntrinsicMeasurable intrinsicMeasurable, int i2) {
                return Integer.valueOf(intrinsicMeasurable.IsEnabledMessageCompanion(i2));
            }
        });
    }

    private final int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i, Function2<? super IntrinsicMeasurable, ? super Integer, Integer> function2) {
        IntrinsicMeasurable intrinsicMeasurable;
        IntrinsicMeasurable intrinsicMeasurable2;
        IntrinsicMeasurable intrinsicMeasurable3;
        IntrinsicMeasurable intrinsicMeasurable4;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            IntrinsicMeasurable intrinsicMeasurable5 = list.get(i2);
            if (Intrinsics.areEqual(TextFieldImplKt.IsEnabledMessageCompanion(intrinsicMeasurable5), "TextField")) {
                int iIntValue = function2.invoke(intrinsicMeasurable5, Integer.valueOf(i)).intValue();
                int size2 = list.size();
                int i3 = 0;
                while (true) {
                    intrinsicMeasurable = null;
                    if (i3 >= size2) {
                        intrinsicMeasurable2 = null;
                        break;
                    }
                    intrinsicMeasurable2 = list.get(i3);
                    if (Intrinsics.areEqual(TextFieldImplKt.IsEnabledMessageCompanion(intrinsicMeasurable2), "Label")) {
                        break;
                    }
                    i3++;
                }
                IntrinsicMeasurable intrinsicMeasurable6 = intrinsicMeasurable2;
                int iIntValue2 = intrinsicMeasurable6 != null ? function2.invoke(intrinsicMeasurable6, Integer.valueOf(i)).intValue() : 0;
                int size3 = list.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size3) {
                        intrinsicMeasurable3 = null;
                        break;
                    }
                    intrinsicMeasurable3 = list.get(i4);
                    if (Intrinsics.areEqual(TextFieldImplKt.IsEnabledMessageCompanion(intrinsicMeasurable3), "Trailing")) {
                        break;
                    }
                    i4++;
                }
                IntrinsicMeasurable intrinsicMeasurable7 = intrinsicMeasurable3;
                int iIntValue3 = intrinsicMeasurable7 != null ? function2.invoke(intrinsicMeasurable7, Integer.valueOf(i)).intValue() : 0;
                int size4 = list.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size4) {
                        intrinsicMeasurable4 = null;
                        break;
                    }
                    intrinsicMeasurable4 = list.get(i5);
                    if (Intrinsics.areEqual(TextFieldImplKt.IsEnabledMessageCompanion(intrinsicMeasurable4), "Leading")) {
                        break;
                    }
                    i5++;
                }
                IntrinsicMeasurable intrinsicMeasurable8 = intrinsicMeasurable4;
                int iIntValue4 = intrinsicMeasurable8 != null ? function2.invoke(intrinsicMeasurable8, Integer.valueOf(i)).intValue() : 0;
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
                int iIntValue5 = intrinsicMeasurable10 != null ? function2.invoke(intrinsicMeasurable10, Integer.valueOf(i)).intValue() : 0;
                float f = this.FlutterError;
                long jColorUtils = TextFieldImplKt.ColorUtils();
                float fColorUtils = intrinsicMeasureScope.getColorUtilsCompanion();
                PaddingValues paddingValues = this.IsEnabledMessageCompanion;
                return Math.max(iIntValue4 + Math.max(iIntValue, Math.max(MathHelpersKt.IsEnabledMessageCompanion(iIntValue2, 0, f), iIntValue5)) + iIntValue3, Math.max(MathKt.roundToInt((iIntValue2 + (Dp.FlutterError(paddingValues.ColorUtilsCompanion(LayoutDirection.Ltr) + paddingValues.IsEnabledMessageCompanion(LayoutDirection.Ltr)) * fColorUtils)) * f), Constraints.WakelockPlusApi(jColorUtils)));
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
        int iIntValue3 = intrinsicMeasurable7 != null ? function2.invoke(intrinsicMeasurable7, Integer.valueOf(MathHelpersKt.IsEnabledMessageCompanion(iColorUtils, i, this.FlutterError))).intValue() : 0;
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
                return OutlinedTextFieldKt.ColorUtils(iIntValue, iIntValue2, iIntValue4, iIntValue3, intrinsicMeasurable10 != null ? function2.invoke(intrinsicMeasurable10, Integer.valueOf(iColorUtils)).intValue() : 0, this.FlutterError, TextFieldImplKt.ColorUtils(), intrinsicMeasureScope.getColorUtilsCompanion(), this.IsEnabledMessageCompanion);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
