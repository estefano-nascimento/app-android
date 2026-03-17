package androidx.compose.material3;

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

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B3\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJC\u0010\u0013\u001a\u00020\u0011*\u00020\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0007\u001a\u00020\u00112\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014JC\u0010\u0015\u001a\u00020\u0011*\u00020\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0007\u001a\u00020\u00112\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J)\u0010\u0013\u001a\u00020\u0011*\u00020\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0007\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0016J)\u0010\u0015\u001a\u00020\u0011*\u00020\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0007\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J,\u0010\u001b\u001a\u00020\u001a*\u00020\u00172\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f2\u0006\u0010\u0007\u001a\u00020\u0019H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\u001d\u001a\u00020\u0011*\u00020\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0007\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001d\u0010\u0016J)\u0010\u001e\u001a\u00020\u0011*\u00020\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0007\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u0016R\u0014\u0010\u001e\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001fR \u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010 R\u0014\u0010\u001d\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010!R\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\"\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/material3/OutlinedTextFieldMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "Lkotlin/Function1;", "Landroidx/compose/ui/geometry/Size;", "", "p0", "", "p1", "", "p2", "Landroidx/compose/foundation/layout/PaddingValues;", "p3", "<init>", "(Lkotlin/jvm/functions/Function1;ZFLandroidx/compose/foundation/layout/PaddingValues;)V", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "", "Lkotlin/Function2;", "ColorUtilsCompanion", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Ljava/util/List;ILkotlin/jvm/functions/Function2;)I", "ColorUtils", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Ljava/util/List;I)I", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessage", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "FlutterError", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "Lkotlin/jvm/functions/Function1;", "Landroidx/compose/foundation/layout/PaddingValues;", "Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class OutlinedTextFieldMeasurePolicy implements MeasurePolicy {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final PaddingValues FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final boolean ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Function1<Size, Unit> IsEnabledMessage;

    /* JADX WARN: Multi-variable type inference failed */
    public OutlinedTextFieldMeasurePolicy(Function1<? super Size, Unit> function1, boolean z, float f, PaddingValues paddingValues) {
        this.IsEnabledMessage = function1;
        this.ColorUtils = z;
        this.IsEnabledMessageCompanion = f;
        this.FlutterError = paddingValues;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final MeasureResult IsEnabledMessage(final MeasureScope measureScope, List<? extends Measurable> list, long j) {
        Measurable measurable;
        Measurable measurable2;
        Measurable measurable3;
        Measurable measurable4;
        Placeable placeable;
        Placeable placeable2;
        Placeable placeableColorUtilsCompanion;
        long j2;
        Measurable measurable5;
        Measurable measurable6;
        Measurable measurable7;
        OutlinedTextFieldMeasurePolicy outlinedTextFieldMeasurePolicy = this;
        MeasureScope measureScope2 = measureScope;
        int iColorUtils = measureScope2.ColorUtils(outlinedTextFieldMeasurePolicy.FlutterError.getColorUtils());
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
        Measurable measurable8 = measurable;
        Placeable placeableColorUtilsCompanion2 = measurable8 != null ? measurable8.ColorUtilsCompanion(jIsEnabledMessageCompanion) : null;
        int iColorUtils2 = TextFieldImplKt.ColorUtils(placeableColorUtilsCompanion2);
        int iMax = Math.max(0, TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion2));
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
        Measurable measurable9 = measurable2;
        Placeable placeableColorUtilsCompanion3 = measurable9 != null ? measurable9.ColorUtilsCompanion(ConstraintsKt.IsEnabledMessageCompanion(jIsEnabledMessageCompanion, -iColorUtils2, 0, 2)) : null;
        int iColorUtils3 = iColorUtils2 + TextFieldImplKt.ColorUtils(placeableColorUtilsCompanion3);
        int iMax2 = Math.max(iMax, TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion3));
        int size3 = list.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size3) {
                measurable3 = null;
                break;
            }
            measurable3 = list.get(i3);
            if (Intrinsics.areEqual(LayoutIdKt.ColorUtils(measurable3), "Prefix")) {
                break;
            }
            i3++;
        }
        Measurable measurable10 = measurable3;
        Placeable placeableColorUtilsCompanion4 = measurable10 != null ? measurable10.ColorUtilsCompanion(ConstraintsKt.IsEnabledMessageCompanion(jIsEnabledMessageCompanion, -iColorUtils3, 0, 2)) : null;
        int iColorUtils4 = iColorUtils3 + TextFieldImplKt.ColorUtils(placeableColorUtilsCompanion4);
        int iMax3 = Math.max(iMax2, TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion4));
        int size4 = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size4) {
                measurable4 = null;
                break;
            }
            measurable4 = list.get(i4);
            if (Intrinsics.areEqual(LayoutIdKt.ColorUtils(measurable4), "Suffix")) {
                break;
            }
            i4++;
        }
        Measurable measurable11 = measurable4;
        if (measurable11 != null) {
            placeable = placeableColorUtilsCompanion2;
            placeable2 = placeableColorUtilsCompanion4;
            placeableColorUtilsCompanion = measurable11.ColorUtilsCompanion(ConstraintsKt.IsEnabledMessageCompanion(jIsEnabledMessageCompanion, -iColorUtils4, 0, 2));
        } else {
            placeable = placeableColorUtilsCompanion2;
            placeable2 = placeableColorUtilsCompanion4;
            placeableColorUtilsCompanion = null;
        }
        int iColorUtils5 = TextFieldImplKt.ColorUtils(placeableColorUtilsCompanion);
        int iMax4 = Math.max(iMax3, TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion));
        int iColorUtils6 = measureScope2.ColorUtils(outlinedTextFieldMeasurePolicy.FlutterError.ColorUtilsCompanion(measureScope.getColorUtilsCompanion())) + measureScope2.ColorUtils(outlinedTextFieldMeasurePolicy.FlutterError.IsEnabledMessageCompanion(measureScope.getColorUtilsCompanion()));
        int i5 = -(iColorUtils4 + iColorUtils5);
        int iIsEnabledMessageCompanion = MathHelpersKt.IsEnabledMessageCompanion(i5 - iColorUtils6, -iColorUtils6, outlinedTextFieldMeasurePolicy.IsEnabledMessageCompanion);
        int i6 = -iColorUtils;
        long jFlutterError = ConstraintsKt.FlutterError(jIsEnabledMessageCompanion, iIsEnabledMessageCompanion, i6);
        int size5 = list.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size5) {
                j2 = jIsEnabledMessageCompanion;
                measurable5 = null;
                break;
            }
            measurable5 = list.get(i7);
            int i8 = size5;
            j2 = jIsEnabledMessageCompanion;
            if (Intrinsics.areEqual(LayoutIdKt.ColorUtils(measurable5), "Label")) {
                break;
            }
            i7++;
            size5 = i8;
            jIsEnabledMessageCompanion = j2;
        }
        Measurable measurable12 = measurable5;
        Placeable placeableColorUtilsCompanion5 = measurable12 != null ? measurable12.ColorUtilsCompanion(jFlutterError) : null;
        if (placeableColorUtilsCompanion5 != null) {
            outlinedTextFieldMeasurePolicy.IsEnabledMessage.invoke(Size.ColorUtils(SizeKt.ColorUtils(placeableColorUtilsCompanion5.Messages_gKt, placeableColorUtilsCompanion5.IsEnabledMessage)));
        }
        int size6 = list.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size6) {
                measurable6 = null;
                break;
            }
            measurable6 = list.get(i9);
            if (Intrinsics.areEqual(LayoutIdKt.ColorUtils(measurable6), "Supporting")) {
                break;
            }
            i9++;
        }
        Measurable measurable13 = measurable6;
        int iIsEnabledMessage = measurable13 != null ? measurable13.IsEnabledMessage(Constraints.WakelockPlusApi(j)) : 0;
        int iMax5 = Math.max(TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion5) / 2, measureScope2.ColorUtils(outlinedTextFieldMeasurePolicy.FlutterError.getFlutterError()));
        long jIsEnabledMessageCompanion2 = Constraints.IsEnabledMessageCompanion(ConstraintsKt.FlutterError(j, i5, (i6 - iMax5) - iIsEnabledMessage), 0, 0, 0, 0, 11);
        int size7 = list.size();
        int i10 = 0;
        while (i10 < size7) {
            int i11 = size7;
            Measurable measurable14 = list.get(i10);
            int i12 = i10;
            if (Intrinsics.areEqual(LayoutIdKt.ColorUtils(measurable14), "TextField")) {
                final Placeable placeableColorUtilsCompanion6 = measurable14.ColorUtilsCompanion(jIsEnabledMessageCompanion2);
                long jIsEnabledMessageCompanion3 = Constraints.IsEnabledMessageCompanion(jIsEnabledMessageCompanion2, 0, 0, 0, 0, 14);
                int size8 = list.size();
                int i13 = 0;
                while (true) {
                    if (i13 >= size8) {
                        measurable7 = null;
                        break;
                    }
                    measurable7 = list.get(i13);
                    int i14 = size8;
                    if (Intrinsics.areEqual(LayoutIdKt.ColorUtils(measurable7), "Hint")) {
                        break;
                    }
                    i13++;
                    size8 = i14;
                }
                Measurable measurable15 = measurable7;
                Placeable placeableColorUtilsCompanion7 = measurable15 != null ? measurable15.ColorUtilsCompanion(jIsEnabledMessageCompanion3) : null;
                int iMax6 = Math.max(iMax4, Math.max(TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion6), TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion7)) + iMax5 + iColorUtils);
                final int iIsEnabledMessage2 = OutlinedTextFieldKt.IsEnabledMessage(TextFieldImplKt.ColorUtils(placeable), TextFieldImplKt.ColorUtils(placeableColorUtilsCompanion3), TextFieldImplKt.ColorUtils(placeable2), TextFieldImplKt.ColorUtils(placeableColorUtilsCompanion), placeableColorUtilsCompanion6.Messages_gKt, TextFieldImplKt.ColorUtils(placeableColorUtilsCompanion5), TextFieldImplKt.ColorUtils(placeableColorUtilsCompanion7), outlinedTextFieldMeasurePolicy.IsEnabledMessageCompanion, j, measureScope.getColorUtilsCompanion(), outlinedTextFieldMeasurePolicy.FlutterError);
                final Placeable placeable3 = placeableColorUtilsCompanion7;
                final Placeable placeableColorUtilsCompanion8 = measurable13 != null ? measurable13.ColorUtilsCompanion(Constraints.IsEnabledMessageCompanion(ConstraintsKt.IsEnabledMessageCompanion(j2, 0, -iMax6, 1), 0, iIsEnabledMessage2, 0, 0, 9)) : null;
                int iColorUtilsCompanion = TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion8);
                final int iIsEnabledMessage3 = OutlinedTextFieldKt.IsEnabledMessage(TextFieldImplKt.ColorUtilsCompanion(placeable), TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion3), TextFieldImplKt.ColorUtilsCompanion(placeable2), TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion), placeableColorUtilsCompanion6.IsEnabledMessage, TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion5), TextFieldImplKt.ColorUtilsCompanion(placeable3), TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion8), outlinedTextFieldMeasurePolicy.IsEnabledMessageCompanion, j, measureScope.getColorUtilsCompanion(), outlinedTextFieldMeasurePolicy.FlutterError);
                int i15 = iIsEnabledMessage3 - iColorUtilsCompanion;
                int size9 = list.size();
                for (int i16 = 0; i16 < size9; i16++) {
                    Measurable measurable16 = list.get(i16);
                    if (Intrinsics.areEqual(LayoutIdKt.ColorUtils(measurable16), "Container")) {
                        final Placeable placeableColorUtilsCompanion9 = measurable16.ColorUtilsCompanion(ConstraintsKt.IsEnabledMessage(iIsEnabledMessage2 != Integer.MAX_VALUE ? iIsEnabledMessage2 : 0, iIsEnabledMessage2, i15 != Integer.MAX_VALUE ? i15 : 0, i15));
                        final Placeable placeable4 = placeable;
                        final Placeable placeable5 = placeableColorUtilsCompanion3;
                        final Placeable placeable6 = placeable2;
                        final Placeable placeable7 = placeableColorUtilsCompanion;
                        final Placeable placeable8 = placeableColorUtilsCompanion5;
                        return measureScope.IsEnabledMessage(iIsEnabledMessage2, iIsEnabledMessage3, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldMeasurePolicy$measure$2
                            @Override // kotlin.jvm.functions.Function1
                            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                IsEnabledMessage(placementScope);
                                return Unit.INSTANCE;
                            }

                            public final void IsEnabledMessage(Placeable.PlacementScope placementScope) {
                                OutlinedTextFieldKt.IsEnabledMessageCompanion(placementScope, iIsEnabledMessage3, iIsEnabledMessage2, placeable4, placeable5, placeable6, placeable7, placeableColorUtilsCompanion6, placeable8, placeable3, placeableColorUtilsCompanion9, placeableColorUtilsCompanion8, this.IsEnabledMessageCompanion, this.ColorUtils, measureScope.getColorUtilsCompanion(), measureScope.getColorUtilsCompanion(), this.FlutterError);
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
            i10 = i12 + 1;
            jIsEnabledMessageCompanion2 = jIsEnabledMessageCompanion2;
            size7 = i11;
            outlinedTextFieldMeasurePolicy = this;
            measureScope2 = measureScope2;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return ColorUtilsCompanion(intrinsicMeasureScope, list, i, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.material3.OutlinedTextFieldMeasurePolicy$maxIntrinsicHeight$1
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num) {
                return IsEnabledMessage(intrinsicMeasurable, num.intValue());
            }

            public final Integer IsEnabledMessage(IntrinsicMeasurable intrinsicMeasurable, int i2) {
                return Integer.valueOf(intrinsicMeasurable.ColorUtilsCompanion(i2));
            }
        });
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return ColorUtilsCompanion(intrinsicMeasureScope, list, i, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.material3.OutlinedTextFieldMeasurePolicy$minIntrinsicHeight$1
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num) {
                return FlutterError(intrinsicMeasurable, num.intValue());
            }

            public final Integer FlutterError(IntrinsicMeasurable intrinsicMeasurable, int i2) {
                return Integer.valueOf(intrinsicMeasurable.IsEnabledMessage(i2));
            }
        });
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return ColorUtils(intrinsicMeasureScope, list, i, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.material3.OutlinedTextFieldMeasurePolicy$maxIntrinsicWidth$1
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
        return ColorUtils(intrinsicMeasureScope, list, i, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.material3.OutlinedTextFieldMeasurePolicy$minIntrinsicWidth$1
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num) {
                return ColorUtils(intrinsicMeasurable, num.intValue());
            }

            public final Integer ColorUtils(IntrinsicMeasurable intrinsicMeasurable, int i2) {
                return Integer.valueOf(intrinsicMeasurable.IsEnabledMessageCompanion(i2));
            }
        });
    }

    private final int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i, Function2<? super IntrinsicMeasurable, ? super Integer, Integer> function2) {
        IntrinsicMeasurable intrinsicMeasurable;
        IntrinsicMeasurable intrinsicMeasurable2;
        IntrinsicMeasurable intrinsicMeasurable3;
        IntrinsicMeasurable intrinsicMeasurable4;
        IntrinsicMeasurable intrinsicMeasurable5;
        IntrinsicMeasurable intrinsicMeasurable6;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            IntrinsicMeasurable intrinsicMeasurable7 = list.get(i2);
            if (Intrinsics.areEqual(TextFieldImplKt.ColorUtilsCompanion(intrinsicMeasurable7), "TextField")) {
                int iIntValue = function2.invoke(intrinsicMeasurable7, Integer.valueOf(i)).intValue();
                int size2 = list.size();
                int i3 = 0;
                while (true) {
                    intrinsicMeasurable = null;
                    if (i3 >= size2) {
                        intrinsicMeasurable2 = null;
                        break;
                    }
                    intrinsicMeasurable2 = list.get(i3);
                    if (Intrinsics.areEqual(TextFieldImplKt.ColorUtilsCompanion(intrinsicMeasurable2), "Label")) {
                        break;
                    }
                    i3++;
                }
                IntrinsicMeasurable intrinsicMeasurable8 = intrinsicMeasurable2;
                int iIntValue2 = intrinsicMeasurable8 != null ? function2.invoke(intrinsicMeasurable8, Integer.valueOf(i)).intValue() : 0;
                int size3 = list.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size3) {
                        intrinsicMeasurable3 = null;
                        break;
                    }
                    intrinsicMeasurable3 = list.get(i4);
                    if (Intrinsics.areEqual(TextFieldImplKt.ColorUtilsCompanion(intrinsicMeasurable3), "Trailing")) {
                        break;
                    }
                    i4++;
                }
                IntrinsicMeasurable intrinsicMeasurable9 = intrinsicMeasurable3;
                int iIntValue3 = intrinsicMeasurable9 != null ? function2.invoke(intrinsicMeasurable9, Integer.valueOf(i)).intValue() : 0;
                int size4 = list.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size4) {
                        intrinsicMeasurable4 = null;
                        break;
                    }
                    intrinsicMeasurable4 = list.get(i5);
                    if (Intrinsics.areEqual(TextFieldImplKt.ColorUtilsCompanion(intrinsicMeasurable4), "Leading")) {
                        break;
                    }
                    i5++;
                }
                IntrinsicMeasurable intrinsicMeasurable10 = intrinsicMeasurable4;
                int iIntValue4 = intrinsicMeasurable10 != null ? function2.invoke(intrinsicMeasurable10, Integer.valueOf(i)).intValue() : 0;
                int size5 = list.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size5) {
                        intrinsicMeasurable5 = null;
                        break;
                    }
                    intrinsicMeasurable5 = list.get(i6);
                    if (Intrinsics.areEqual(TextFieldImplKt.ColorUtilsCompanion(intrinsicMeasurable5), "Prefix")) {
                        break;
                    }
                    i6++;
                }
                IntrinsicMeasurable intrinsicMeasurable11 = intrinsicMeasurable5;
                int iIntValue5 = intrinsicMeasurable11 != null ? function2.invoke(intrinsicMeasurable11, Integer.valueOf(i)).intValue() : 0;
                int size6 = list.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size6) {
                        intrinsicMeasurable6 = null;
                        break;
                    }
                    intrinsicMeasurable6 = list.get(i7);
                    if (Intrinsics.areEqual(TextFieldImplKt.ColorUtilsCompanion(intrinsicMeasurable6), "Suffix")) {
                        break;
                    }
                    i7++;
                }
                IntrinsicMeasurable intrinsicMeasurable12 = intrinsicMeasurable6;
                int iIntValue6 = intrinsicMeasurable12 != null ? function2.invoke(intrinsicMeasurable12, Integer.valueOf(i)).intValue() : 0;
                int size7 = list.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size7) {
                        break;
                    }
                    IntrinsicMeasurable intrinsicMeasurable13 = list.get(i8);
                    if (Intrinsics.areEqual(TextFieldImplKt.ColorUtilsCompanion(intrinsicMeasurable13), "Hint")) {
                        intrinsicMeasurable = intrinsicMeasurable13;
                        break;
                    }
                    i8++;
                }
                IntrinsicMeasurable intrinsicMeasurable14 = intrinsicMeasurable;
                return OutlinedTextFieldKt.IsEnabledMessage(iIntValue4, iIntValue3, iIntValue5, iIntValue6, iIntValue, iIntValue2, intrinsicMeasurable14 != null ? function2.invoke(intrinsicMeasurable14, Integer.valueOf(i)).intValue() : 0, this.IsEnabledMessageCompanion, TextFieldImplKt.ToggleMessage(), intrinsicMeasureScope.getColorUtilsCompanion(), this.FlutterError);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    private final int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i, Function2<? super IntrinsicMeasurable, ? super Integer, Integer> function2) {
        IntrinsicMeasurable intrinsicMeasurable;
        int iFlutterError;
        int iIntValue;
        IntrinsicMeasurable intrinsicMeasurable2;
        int iIntValue2;
        IntrinsicMeasurable intrinsicMeasurable3;
        IntrinsicMeasurable intrinsicMeasurable4;
        int iIntValue3;
        IntrinsicMeasurable intrinsicMeasurable5;
        int i2;
        IntrinsicMeasurable intrinsicMeasurable6;
        IntrinsicMeasurable intrinsicMeasurable7;
        int size = list.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                intrinsicMeasurable = null;
                break;
            }
            intrinsicMeasurable = list.get(i3);
            if (Intrinsics.areEqual(TextFieldImplKt.ColorUtilsCompanion(intrinsicMeasurable), "Leading")) {
                break;
            }
            i3++;
        }
        IntrinsicMeasurable intrinsicMeasurable8 = intrinsicMeasurable;
        if (intrinsicMeasurable8 != null) {
            iFlutterError = OutlinedTextFieldKt.FlutterError(i, intrinsicMeasurable8.ColorUtils(Integer.MAX_VALUE));
            iIntValue = function2.invoke(intrinsicMeasurable8, Integer.valueOf(i)).intValue();
        } else {
            iFlutterError = i;
            iIntValue = 0;
        }
        int size2 = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size2) {
                intrinsicMeasurable2 = null;
                break;
            }
            intrinsicMeasurable2 = list.get(i4);
            if (Intrinsics.areEqual(TextFieldImplKt.ColorUtilsCompanion(intrinsicMeasurable2), "Trailing")) {
                break;
            }
            i4++;
        }
        IntrinsicMeasurable intrinsicMeasurable9 = intrinsicMeasurable2;
        if (intrinsicMeasurable9 != null) {
            iFlutterError = OutlinedTextFieldKt.FlutterError(iFlutterError, intrinsicMeasurable9.ColorUtils(Integer.MAX_VALUE));
            iIntValue2 = function2.invoke(intrinsicMeasurable9, Integer.valueOf(i)).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size3) {
                intrinsicMeasurable3 = null;
                break;
            }
            intrinsicMeasurable3 = list.get(i5);
            if (Intrinsics.areEqual(TextFieldImplKt.ColorUtilsCompanion(intrinsicMeasurable3), "Label")) {
                break;
            }
            i5++;
        }
        IntrinsicMeasurable intrinsicMeasurable10 = intrinsicMeasurable3;
        int iIntValue4 = intrinsicMeasurable10 != null ? function2.invoke(intrinsicMeasurable10, Integer.valueOf(MathHelpersKt.IsEnabledMessageCompanion(iFlutterError, i, this.IsEnabledMessageCompanion))).intValue() : 0;
        int size4 = list.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size4) {
                intrinsicMeasurable4 = null;
                break;
            }
            intrinsicMeasurable4 = list.get(i6);
            if (Intrinsics.areEqual(TextFieldImplKt.ColorUtilsCompanion(intrinsicMeasurable4), "Prefix")) {
                break;
            }
            i6++;
        }
        IntrinsicMeasurable intrinsicMeasurable11 = intrinsicMeasurable4;
        if (intrinsicMeasurable11 != null) {
            iIntValue3 = function2.invoke(intrinsicMeasurable11, Integer.valueOf(iFlutterError)).intValue();
            iFlutterError = OutlinedTextFieldKt.FlutterError(iFlutterError, intrinsicMeasurable11.ColorUtils(Integer.MAX_VALUE));
        } else {
            iIntValue3 = 0;
        }
        int size5 = list.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size5) {
                intrinsicMeasurable5 = null;
                break;
            }
            intrinsicMeasurable5 = list.get(i7);
            if (Intrinsics.areEqual(TextFieldImplKt.ColorUtilsCompanion(intrinsicMeasurable5), "Suffix")) {
                break;
            }
            i7++;
        }
        IntrinsicMeasurable intrinsicMeasurable12 = intrinsicMeasurable5;
        if (intrinsicMeasurable12 != null) {
            int iIntValue5 = function2.invoke(intrinsicMeasurable12, Integer.valueOf(iFlutterError)).intValue();
            iFlutterError = OutlinedTextFieldKt.FlutterError(iFlutterError, intrinsicMeasurable12.ColorUtils(Integer.MAX_VALUE));
            i2 = iIntValue5;
        } else {
            i2 = 0;
        }
        int size6 = list.size();
        for (int i8 = 0; i8 < size6; i8++) {
            IntrinsicMeasurable intrinsicMeasurable13 = list.get(i8);
            if (Intrinsics.areEqual(TextFieldImplKt.ColorUtilsCompanion(intrinsicMeasurable13), "TextField")) {
                int iIntValue6 = function2.invoke(intrinsicMeasurable13, Integer.valueOf(iFlutterError)).intValue();
                int size7 = list.size();
                int i9 = 0;
                while (true) {
                    if (i9 >= size7) {
                        intrinsicMeasurable6 = null;
                        break;
                    }
                    intrinsicMeasurable6 = list.get(i9);
                    if (Intrinsics.areEqual(TextFieldImplKt.ColorUtilsCompanion(intrinsicMeasurable6), "Hint")) {
                        break;
                    }
                    i9++;
                }
                IntrinsicMeasurable intrinsicMeasurable14 = intrinsicMeasurable6;
                int iIntValue7 = intrinsicMeasurable14 != null ? function2.invoke(intrinsicMeasurable14, Integer.valueOf(iFlutterError)).intValue() : 0;
                int size8 = list.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size8) {
                        intrinsicMeasurable7 = null;
                        break;
                    }
                    IntrinsicMeasurable intrinsicMeasurable15 = list.get(i10);
                    if (Intrinsics.areEqual(TextFieldImplKt.ColorUtilsCompanion(intrinsicMeasurable15), "Supporting")) {
                        intrinsicMeasurable7 = intrinsicMeasurable15;
                        break;
                    }
                    i10++;
                }
                IntrinsicMeasurable intrinsicMeasurable16 = intrinsicMeasurable7;
                return OutlinedTextFieldKt.IsEnabledMessage(iIntValue, iIntValue2, iIntValue3, i2, iIntValue6, iIntValue4, iIntValue7, intrinsicMeasurable16 != null ? function2.invoke(intrinsicMeasurable16, Integer.valueOf(i)).intValue() : 0, this.IsEnabledMessageCompanion, TextFieldImplKt.ToggleMessage(), intrinsicMeasureScope.getColorUtilsCompanion(), this.FlutterError);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
