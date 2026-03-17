package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingValues;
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

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ?\u0010\u000e\u001a\u00020\f2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\f2\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJC\u0010\u0011\u001a\u00020\f*\u00020\u00102\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\f2\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u000e\u001a\u00020\f*\u00020\u00102\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u0013J)\u0010\u0014\u001a\u00020\f*\u00020\u00102\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J,\u0010\u0019\u001a\u00020\u0018*\u00020\u00152\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00160\n2\u0006\u0010\u0005\u001a\u00020\u0017H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001b\u001a\u00020\f*\u00020\u00102\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001b\u0010\u0013J)\u0010\u0011\u001a\u00020\f*\u00020\u00102\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0005\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0013R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001cR\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001dR\u0014\u0010\u001b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/material3/TextFieldMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "", "p0", "", "p1", "Landroidx/compose/foundation/layout/PaddingValues;", "p2", "<init>", "(ZFLandroidx/compose/foundation/layout/PaddingValues;)V", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "", "Lkotlin/Function2;", "ColorUtilsCompanion", "(Ljava/util/List;ILkotlin/jvm/functions/Function2;)I", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Ljava/util/List;ILkotlin/jvm/functions/Function2;)I", "(Landroidx/compose/ui/layout/IntrinsicMeasureScope;Ljava/util/List;I)I", "ColorUtils", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "IsEnabledMessage", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "FlutterError", CoreConstants.Wrapper.Type.FLUTTER, "Landroidx/compose/foundation/layout/PaddingValues;", "Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class TextFieldMeasurePolicy implements MeasurePolicy {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final boolean FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final PaddingValues ColorUtils;

    public TextFieldMeasurePolicy(boolean z, float f, PaddingValues paddingValues) {
        this.FlutterError = z;
        this.IsEnabledMessageCompanion = f;
        this.ColorUtils = paddingValues;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final MeasureResult IsEnabledMessage(final MeasureScope measureScope, List<? extends Measurable> list, long j) {
        Measurable measurable;
        Measurable measurable2;
        Measurable measurable3;
        Measurable measurable4;
        Measurable measurable5;
        Measurable measurable6;
        Measurable measurable7;
        List<? extends Measurable> list2 = list;
        final int iColorUtils = measureScope.ColorUtils(this.ColorUtils.getFlutterError());
        int iColorUtils2 = measureScope.ColorUtils(this.ColorUtils.getColorUtils());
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
        Measurable measurable8 = measurable;
        final Placeable placeableColorUtilsCompanion = measurable8 != null ? measurable8.ColorUtilsCompanion(jIsEnabledMessageCompanion) : null;
        int iColorUtils3 = TextFieldImplKt.ColorUtils(placeableColorUtilsCompanion);
        int iMax = Math.max(0, TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion));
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
        Measurable measurable9 = measurable2;
        Placeable placeableColorUtilsCompanion2 = measurable9 != null ? measurable9.ColorUtilsCompanion(ConstraintsKt.IsEnabledMessageCompanion(jIsEnabledMessageCompanion, -iColorUtils3, 0, 2)) : null;
        int iColorUtils4 = iColorUtils3 + TextFieldImplKt.ColorUtils(placeableColorUtilsCompanion2);
        int iMax2 = Math.max(iMax, TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion2));
        int size3 = list.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size3) {
                measurable3 = null;
                break;
            }
            measurable3 = list2.get(i3);
            if (Intrinsics.areEqual(LayoutIdKt.ColorUtils(measurable3), "Prefix")) {
                break;
            }
            i3++;
        }
        Measurable measurable10 = measurable3;
        Placeable placeableColorUtilsCompanion3 = measurable10 != null ? measurable10.ColorUtilsCompanion(ConstraintsKt.IsEnabledMessageCompanion(jIsEnabledMessageCompanion, -iColorUtils4, 0, 2)) : null;
        int iColorUtils5 = iColorUtils4 + TextFieldImplKt.ColorUtils(placeableColorUtilsCompanion3);
        int iMax3 = Math.max(iMax2, TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion3));
        int size4 = list.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size4) {
                measurable4 = null;
                break;
            }
            measurable4 = list2.get(i4);
            if (Intrinsics.areEqual(LayoutIdKt.ColorUtils(measurable4), "Suffix")) {
                break;
            }
            i4++;
        }
        Measurable measurable11 = measurable4;
        Placeable placeableColorUtilsCompanion4 = measurable11 != null ? measurable11.ColorUtilsCompanion(ConstraintsKt.IsEnabledMessageCompanion(jIsEnabledMessageCompanion, -iColorUtils5, 0, 2)) : null;
        int iColorUtils6 = TextFieldImplKt.ColorUtils(placeableColorUtilsCompanion4);
        int iMax4 = Math.max(iMax3, TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion4));
        int i5 = -(iColorUtils5 + iColorUtils6);
        long jFlutterError = ConstraintsKt.FlutterError(jIsEnabledMessageCompanion, i5, -iColorUtils2);
        int size5 = list.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size5) {
                measurable5 = null;
                break;
            }
            Measurable measurable12 = list2.get(i6);
            int i7 = size5;
            if (Intrinsics.areEqual(LayoutIdKt.ColorUtils(measurable12), "Label")) {
                measurable5 = measurable12;
                break;
            }
            i6++;
            size5 = i7;
        }
        Measurable measurable13 = measurable5;
        Placeable placeableColorUtilsCompanion5 = measurable13 != null ? measurable13.ColorUtilsCompanion(jFlutterError) : null;
        int size6 = list.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size6) {
                measurable6 = null;
                break;
            }
            measurable6 = list2.get(i8);
            int i9 = size6;
            if (Intrinsics.areEqual(LayoutIdKt.ColorUtils(measurable6), "Supporting")) {
                break;
            }
            i8++;
            size6 = i9;
        }
        Measurable measurable14 = measurable6;
        int iIsEnabledMessage = measurable14 != null ? measurable14.IsEnabledMessage(Constraints.WakelockPlusApi(j)) : 0;
        int iColorUtilsCompanion = TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion5) + iColorUtils;
        long jFlutterError2 = ConstraintsKt.FlutterError(Constraints.IsEnabledMessageCompanion(j, 0, 0, 0, 0, 11), i5, ((-iColorUtilsCompanion) - iColorUtils2) - iIsEnabledMessage);
        int size7 = list.size();
        int i10 = 0;
        while (i10 < size7) {
            int i11 = size7;
            Measurable measurable15 = list2.get(i10);
            int i12 = i10;
            if (Intrinsics.areEqual(LayoutIdKt.ColorUtils(measurable15), "TextField")) {
                final Placeable placeableColorUtilsCompanion6 = measurable15.ColorUtilsCompanion(jFlutterError2);
                long jIsEnabledMessageCompanion2 = Constraints.IsEnabledMessageCompanion(jFlutterError2, 0, 0, 0, 0, 14);
                int size8 = list.size();
                int i13 = 0;
                while (true) {
                    if (i13 >= size8) {
                        measurable7 = null;
                        break;
                    }
                    measurable7 = list2.get(i13);
                    int i14 = size8;
                    if (Intrinsics.areEqual(LayoutIdKt.ColorUtils(measurable7), "Hint")) {
                        break;
                    }
                    i13++;
                    list2 = list;
                    size8 = i14;
                }
                Measurable measurable16 = measurable7;
                Placeable placeableColorUtilsCompanion7 = measurable16 != null ? measurable16.ColorUtilsCompanion(jIsEnabledMessageCompanion2) : null;
                int iMax5 = Math.max(iMax4, Math.max(TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion6), TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion7)) + iColorUtilsCompanion + iColorUtils2);
                final int iIsEnabledMessage2 = TextFieldKt.IsEnabledMessage(TextFieldImplKt.ColorUtils(placeableColorUtilsCompanion), TextFieldImplKt.ColorUtils(placeableColorUtilsCompanion2), TextFieldImplKt.ColorUtils(placeableColorUtilsCompanion3), TextFieldImplKt.ColorUtils(placeableColorUtilsCompanion4), placeableColorUtilsCompanion6.Messages_gKt, TextFieldImplKt.ColorUtils(placeableColorUtilsCompanion5), TextFieldImplKt.ColorUtils(placeableColorUtilsCompanion7), j);
                Placeable placeableColorUtilsCompanion8 = measurable14 != null ? measurable14.ColorUtilsCompanion(Constraints.IsEnabledMessageCompanion(ConstraintsKt.IsEnabledMessageCompanion(jIsEnabledMessageCompanion, 0, -iMax5, 1), 0, iIsEnabledMessage2, 0, 0, 9)) : null;
                int iColorUtilsCompanion2 = TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion8);
                final int iColorUtilsCompanion3 = TextFieldKt.ColorUtilsCompanion(placeableColorUtilsCompanion6.IsEnabledMessage, TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion5), TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion), TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion2), TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion3), TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion4), TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion7), TextFieldImplKt.ColorUtilsCompanion(placeableColorUtilsCompanion8), this.IsEnabledMessageCompanion, j, measureScope.getColorUtilsCompanion(), this.ColorUtils);
                int i15 = iColorUtilsCompanion3 - iColorUtilsCompanion2;
                int size9 = list.size();
                int i16 = 0;
                while (i16 < size9) {
                    Measurable measurable17 = list.get(i16);
                    int i17 = size9;
                    if (Intrinsics.areEqual(LayoutIdKt.ColorUtils(measurable17), "Container")) {
                        final Placeable placeableColorUtilsCompanion9 = measurable17.ColorUtilsCompanion(ConstraintsKt.IsEnabledMessage(iIsEnabledMessage2 != Integer.MAX_VALUE ? iIsEnabledMessage2 : 0, iIsEnabledMessage2, i15 != Integer.MAX_VALUE ? i15 : 0, i15));
                        final Placeable placeable = placeableColorUtilsCompanion5;
                        final Placeable placeable2 = placeableColorUtilsCompanion7;
                        final Placeable placeable3 = placeableColorUtilsCompanion2;
                        final Placeable placeable4 = placeableColorUtilsCompanion3;
                        final Placeable placeable5 = placeableColorUtilsCompanion4;
                        final Placeable placeable6 = placeableColorUtilsCompanion8;
                        return measureScope.IsEnabledMessage(iIsEnabledMessage2, iColorUtilsCompanion3, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.TextFieldMeasurePolicy$measure$1
                            @Override // kotlin.jvm.functions.Function1
                            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                IsEnabledMessage(placementScope);
                                return Unit.INSTANCE;
                            }

                            public final void IsEnabledMessage(Placeable.PlacementScope placementScope) {
                                Placeable placeable7 = placeable;
                                if (placeable7 != null) {
                                    int i18 = iIsEnabledMessage2;
                                    int i19 = iColorUtilsCompanion3;
                                    Placeable placeable8 = placeableColorUtilsCompanion6;
                                    Placeable placeable9 = placeable2;
                                    Placeable placeable10 = placeableColorUtilsCompanion;
                                    Placeable placeable11 = placeable3;
                                    Placeable placeable12 = placeable4;
                                    Placeable placeable13 = placeable5;
                                    Placeable placeable14 = placeableColorUtilsCompanion9;
                                    Placeable placeable15 = placeable6;
                                    boolean z = this.FlutterError;
                                    int i20 = iColorUtils;
                                    TextFieldKt.ColorUtils(placementScope, i18, i19, placeable8, placeable7, placeable9, placeable10, placeable11, placeable12, placeable13, placeable14, placeable15, z, i20, placeable.IsEnabledMessage + i20, this.IsEnabledMessageCompanion, measureScope.getColorUtilsCompanion());
                                    return;
                                }
                                TextFieldKt.IsEnabledMessage(placementScope, iIsEnabledMessage2, iColorUtilsCompanion3, placeableColorUtilsCompanion6, placeable2, placeableColorUtilsCompanion, placeable3, placeable4, placeable5, placeableColorUtilsCompanion9, placeable6, this.FlutterError, measureScope.getColorUtilsCompanion(), this.ColorUtils);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }
                        });
                    }
                    i16++;
                    size9 = i17;
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            i10 = i12 + 1;
            size7 = i11;
            list2 = list;
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return IsEnabledMessageCompanion(intrinsicMeasureScope, list, i, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.material3.TextFieldMeasurePolicy$maxIntrinsicHeight$1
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
        return IsEnabledMessageCompanion(intrinsicMeasureScope, list, i, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.material3.TextFieldMeasurePolicy$minIntrinsicHeight$1
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num) {
                return ColorUtilsCompanion(intrinsicMeasurable, num.intValue());
            }

            public final Integer ColorUtilsCompanion(IntrinsicMeasurable intrinsicMeasurable, int i2) {
                return Integer.valueOf(intrinsicMeasurable.IsEnabledMessage(i2));
            }
        });
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public final int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return ColorUtilsCompanion(list, i, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.material3.TextFieldMeasurePolicy$maxIntrinsicWidth$1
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
        return ColorUtilsCompanion(list, i, new Function2<IntrinsicMeasurable, Integer, Integer>() { // from class: androidx.compose.material3.TextFieldMeasurePolicy$minIntrinsicWidth$1
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Integer invoke(IntrinsicMeasurable intrinsicMeasurable, Integer num) {
                return ColorUtils(intrinsicMeasurable, num.intValue());
            }

            public final Integer ColorUtils(IntrinsicMeasurable intrinsicMeasurable, int i2) {
                return Integer.valueOf(intrinsicMeasurable.IsEnabledMessageCompanion(i2));
            }
        });
    }

    private static int ColorUtilsCompanion(List<? extends IntrinsicMeasurable> p0, int p1, Function2<? super IntrinsicMeasurable, ? super Integer, Integer> p2) {
        IntrinsicMeasurable intrinsicMeasurable;
        IntrinsicMeasurable intrinsicMeasurable2;
        IntrinsicMeasurable intrinsicMeasurable3;
        IntrinsicMeasurable intrinsicMeasurable4;
        IntrinsicMeasurable intrinsicMeasurable5;
        IntrinsicMeasurable intrinsicMeasurable6;
        int size = p0.size();
        for (int i = 0; i < size; i++) {
            IntrinsicMeasurable intrinsicMeasurable7 = p0.get(i);
            if (Intrinsics.areEqual(TextFieldImplKt.ColorUtilsCompanion(intrinsicMeasurable7), "TextField")) {
                int iIntValue = p2.invoke(intrinsicMeasurable7, Integer.valueOf(p1)).intValue();
                int size2 = p0.size();
                int i2 = 0;
                while (true) {
                    intrinsicMeasurable = null;
                    if (i2 >= size2) {
                        intrinsicMeasurable2 = null;
                        break;
                    }
                    intrinsicMeasurable2 = p0.get(i2);
                    if (Intrinsics.areEqual(TextFieldImplKt.ColorUtilsCompanion(intrinsicMeasurable2), "Label")) {
                        break;
                    }
                    i2++;
                }
                IntrinsicMeasurable intrinsicMeasurable8 = intrinsicMeasurable2;
                int iIntValue2 = intrinsicMeasurable8 != null ? p2.invoke(intrinsicMeasurable8, Integer.valueOf(p1)).intValue() : 0;
                int size3 = p0.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size3) {
                        intrinsicMeasurable3 = null;
                        break;
                    }
                    intrinsicMeasurable3 = p0.get(i3);
                    if (Intrinsics.areEqual(TextFieldImplKt.ColorUtilsCompanion(intrinsicMeasurable3), "Trailing")) {
                        break;
                    }
                    i3++;
                }
                IntrinsicMeasurable intrinsicMeasurable9 = intrinsicMeasurable3;
                int iIntValue3 = intrinsicMeasurable9 != null ? p2.invoke(intrinsicMeasurable9, Integer.valueOf(p1)).intValue() : 0;
                int size4 = p0.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size4) {
                        intrinsicMeasurable4 = null;
                        break;
                    }
                    intrinsicMeasurable4 = p0.get(i4);
                    if (Intrinsics.areEqual(TextFieldImplKt.ColorUtilsCompanion(intrinsicMeasurable4), "Prefix")) {
                        break;
                    }
                    i4++;
                }
                IntrinsicMeasurable intrinsicMeasurable10 = intrinsicMeasurable4;
                int iIntValue4 = intrinsicMeasurable10 != null ? p2.invoke(intrinsicMeasurable10, Integer.valueOf(p1)).intValue() : 0;
                int size5 = p0.size();
                int i5 = 0;
                while (true) {
                    if (i5 >= size5) {
                        intrinsicMeasurable5 = null;
                        break;
                    }
                    intrinsicMeasurable5 = p0.get(i5);
                    if (Intrinsics.areEqual(TextFieldImplKt.ColorUtilsCompanion(intrinsicMeasurable5), "Suffix")) {
                        break;
                    }
                    i5++;
                }
                IntrinsicMeasurable intrinsicMeasurable11 = intrinsicMeasurable5;
                int iIntValue5 = intrinsicMeasurable11 != null ? p2.invoke(intrinsicMeasurable11, Integer.valueOf(p1)).intValue() : 0;
                int size6 = p0.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size6) {
                        intrinsicMeasurable6 = null;
                        break;
                    }
                    intrinsicMeasurable6 = p0.get(i6);
                    if (Intrinsics.areEqual(TextFieldImplKt.ColorUtilsCompanion(intrinsicMeasurable6), "Leading")) {
                        break;
                    }
                    i6++;
                }
                IntrinsicMeasurable intrinsicMeasurable12 = intrinsicMeasurable6;
                int iIntValue6 = intrinsicMeasurable12 != null ? p2.invoke(intrinsicMeasurable12, Integer.valueOf(p1)).intValue() : 0;
                int size7 = p0.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size7) {
                        break;
                    }
                    IntrinsicMeasurable intrinsicMeasurable13 = p0.get(i7);
                    if (Intrinsics.areEqual(TextFieldImplKt.ColorUtilsCompanion(intrinsicMeasurable13), "Hint")) {
                        intrinsicMeasurable = intrinsicMeasurable13;
                        break;
                    }
                    i7++;
                }
                IntrinsicMeasurable intrinsicMeasurable14 = intrinsicMeasurable;
                return TextFieldKt.IsEnabledMessage(iIntValue6, iIntValue3, iIntValue4, iIntValue5, iIntValue, iIntValue2, intrinsicMeasurable14 != null ? p2.invoke(intrinsicMeasurable14, Integer.valueOf(p1)).intValue() : 0, TextFieldImplKt.ToggleMessage());
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    private final int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i, Function2<? super IntrinsicMeasurable, ? super Integer, Integer> function2) {
        IntrinsicMeasurable intrinsicMeasurable;
        int iIsEnabledMessageCompanion;
        int iIntValue;
        IntrinsicMeasurable intrinsicMeasurable2;
        int iIntValue2;
        IntrinsicMeasurable intrinsicMeasurable3;
        IntrinsicMeasurable intrinsicMeasurable4;
        int i2;
        IntrinsicMeasurable intrinsicMeasurable5;
        int iIntValue3;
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
            iIsEnabledMessageCompanion = TextFieldKt.IsEnabledMessageCompanion(i, intrinsicMeasurable8.ColorUtils(Integer.MAX_VALUE));
            iIntValue = function2.invoke(intrinsicMeasurable8, Integer.valueOf(i)).intValue();
        } else {
            iIsEnabledMessageCompanion = i;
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
            iIsEnabledMessageCompanion = TextFieldKt.IsEnabledMessageCompanion(iIsEnabledMessageCompanion, intrinsicMeasurable9.ColorUtils(Integer.MAX_VALUE));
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
        int iIntValue4 = intrinsicMeasurable10 != null ? function2.invoke(intrinsicMeasurable10, Integer.valueOf(iIsEnabledMessageCompanion)).intValue() : 0;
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
            int iIntValue5 = function2.invoke(intrinsicMeasurable11, Integer.valueOf(iIsEnabledMessageCompanion)).intValue();
            iIsEnabledMessageCompanion = TextFieldKt.IsEnabledMessageCompanion(iIsEnabledMessageCompanion, intrinsicMeasurable11.ColorUtils(Integer.MAX_VALUE));
            i2 = iIntValue5;
        } else {
            i2 = 0;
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
            iIntValue3 = function2.invoke(intrinsicMeasurable12, Integer.valueOf(iIsEnabledMessageCompanion)).intValue();
            iIsEnabledMessageCompanion = TextFieldKt.IsEnabledMessageCompanion(iIsEnabledMessageCompanion, intrinsicMeasurable12.ColorUtils(Integer.MAX_VALUE));
        } else {
            iIntValue3 = 0;
        }
        int size6 = list.size();
        for (int i8 = 0; i8 < size6; i8++) {
            IntrinsicMeasurable intrinsicMeasurable13 = list.get(i8);
            if (Intrinsics.areEqual(TextFieldImplKt.ColorUtilsCompanion(intrinsicMeasurable13), "TextField")) {
                int iIntValue6 = function2.invoke(intrinsicMeasurable13, Integer.valueOf(iIsEnabledMessageCompanion)).intValue();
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
                int iIntValue7 = intrinsicMeasurable14 != null ? function2.invoke(intrinsicMeasurable14, Integer.valueOf(iIsEnabledMessageCompanion)).intValue() : 0;
                int size8 = list.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size8) {
                        intrinsicMeasurable7 = null;
                        break;
                    }
                    intrinsicMeasurable7 = list.get(i10);
                    if (Intrinsics.areEqual(TextFieldImplKt.ColorUtilsCompanion(intrinsicMeasurable7), "Supporting")) {
                        break;
                    }
                    i10++;
                }
                IntrinsicMeasurable intrinsicMeasurable15 = intrinsicMeasurable7;
                return TextFieldKt.ColorUtilsCompanion(iIntValue6, iIntValue4, iIntValue, iIntValue2, i2, iIntValue3, iIntValue7, intrinsicMeasurable15 != null ? function2.invoke(intrinsicMeasurable15, Integer.valueOf(i)).intValue() : 0, this.IsEnabledMessageCompanion, TextFieldImplKt.ToggleMessage(), intrinsicMeasureScope.getColorUtilsCompanion(), this.ColorUtils);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
