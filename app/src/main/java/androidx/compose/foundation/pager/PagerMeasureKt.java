package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.SnapPositionInLayout;
import androidx.compose.foundation.gestures.snapping.SnapPositionInLayoutKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aj\u0010\u0015\u001a\u00020\u0014*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0001H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001aé\u0001\u0010+\u001a\u00020**\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2/\u0010)\u001a+\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&0$¢\u0006\u0002\b'\u0012\u0004\u0012\u00020(0#H\u0000ø\u0001\u0000¢\u0006\u0004\b+\u0010,\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "", "p0", "Landroidx/compose/ui/unit/Constraints;", "p1", "Landroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;", "p2", "Landroidx/compose/ui/unit/IntOffset;", "p3", "Landroidx/compose/foundation/gestures/Orientation;", "p4", "Landroidx/compose/ui/Alignment$Horizontal;", "p5", "Landroidx/compose/ui/Alignment$Vertical;", "p6", "Landroidx/compose/ui/unit/LayoutDirection;", "p7", "", "p8", "p9", "Landroidx/compose/foundation/pager/MeasuredPage;", "FlutterError", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;IJLandroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;JLandroidx/compose/foundation/gestures/Orientation;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/ui/unit/LayoutDirection;ZI)Landroidx/compose/foundation/pager/MeasuredPage;", "p10", "p11", "p12", "p13", "p14", "p15", "", "p16", "Landroidx/compose/foundation/gestures/snapping/SnapPositionInLayout;", "p17", "Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", "p18", "Lkotlin/Function3;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/ui/layout/MeasureResult;", "p19", "Landroidx/compose/foundation/pager/PagerMeasureResult;", "IsEnabledMessageCompanion", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;ILandroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;IIIIIIJLandroidx/compose/foundation/gestures/Orientation;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/ui/Alignment$Horizontal;ZJIILjava/util/List;Landroidx/compose/foundation/gestures/snapping/SnapPositionInLayout;Landroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/pager/PagerMeasureResult;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PagerMeasureKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final PagerMeasureResult IsEnabledMessageCompanion(final LazyLayoutMeasureScope lazyLayoutMeasureScope, int i, final PagerLazyLayoutItemProvider pagerLazyLayoutItemProvider, int i2, int i3, int i4, int i5, int i6, int i7, long j, final Orientation orientation, final Alignment.Vertical vertical, final Alignment.Horizontal horizontal, final boolean z, final long j2, final int i8, int i9, List<Integer> list, SnapPositionInLayout snapPositionInLayout, final MutableState<Unit> mutableState, Function3<? super Integer, ? super Integer, ? super Function1<? super Placeable.PlacementScope, Unit>, ? extends MeasureResult> function3) {
        int i10;
        int i11;
        int i12;
        ArrayDeque arrayDeque;
        int i13;
        int i14;
        int i15;
        ArrayDeque arrayDeque2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        MeasuredPage measuredPage;
        int i21;
        long j3;
        int i22;
        ArrayList arrayList;
        Object obj;
        int i23;
        int i24;
        int i25;
        int i26;
        ArrayDeque arrayDeque3;
        if (i3 < 0) {
            throw new IllegalArgumentException("negative beforeContentPadding".toString());
        }
        if (i4 < 0) {
            throw new IllegalArgumentException("negative afterContentPadding".toString());
        }
        int i27 = i8 + i5;
        int i28 = 0;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i27, 0);
        if (i <= 0) {
            return new PagerMeasureResult(CollectionsKt.emptyList(), i8, i5, i4, orientation, -i3, i2 + i4, false, i9, null, null, 0.0f, 0, false, function3.invoke(Integer.valueOf(Constraints.WakelockPlusApi(j)), Integer.valueOf(Constraints.ToggleMessage(j)), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.pager.PagerMeasureKt$measurePager$4
                public final void ColorUtilsCompanion(Placeable.PlacementScope placementScope) {
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                    ColorUtilsCompanion(placementScope);
                    return Unit.INSTANCE;
                }
            }), false);
        }
        final long jIsEnabledMessage = ConstraintsKt.IsEnabledMessage(orientation == Orientation.Vertical ? Constraints.WakelockPlusApiCompanion(j) : i8, orientation != Orientation.Vertical ? Constraints.Messages_gKt(j) : i8, 5);
        int i29 = i6;
        int i30 = i7;
        while (i29 > 0 && i30 > 0) {
            i29--;
            i30 -= iCoerceAtLeast;
        }
        int i31 = i30 * (-1);
        if (i29 >= i) {
            i29 = i - 1;
            i31 = 0;
        }
        ArrayDeque arrayDeque4 = new ArrayDeque();
        int i32 = -i3;
        int i33 = i32 + (i5 < 0 ? i5 : 0);
        int i34 = i31 + i33;
        int iMax = 0;
        while (i34 < 0 && i29 > 0) {
            int i35 = i29 - 1;
            int i36 = iCoerceAtLeast;
            int i37 = i33;
            ArrayDeque arrayDeque5 = arrayDeque4;
            int i38 = i28;
            MeasuredPage measuredPageFlutterError = FlutterError(lazyLayoutMeasureScope, i35, jIsEnabledMessage, pagerLazyLayoutItemProvider, j2, orientation, horizontal, vertical, lazyLayoutMeasureScope.getColorUtilsCompanion(), z, i8);
            arrayDeque5.add(i38, measuredPageFlutterError);
            iMax = Math.max(iMax, measuredPageFlutterError.getColorUtilsCompanion());
            i34 += i36;
            iCoerceAtLeast = i36;
            arrayDeque4 = arrayDeque5;
            i28 = i38;
            i29 = i35;
            i27 = i27;
            i33 = i37;
        }
        int i39 = iCoerceAtLeast;
        int i40 = i28;
        int i41 = i27;
        int i42 = i33;
        ArrayDeque arrayDeque6 = arrayDeque4;
        int i43 = i34;
        if (i43 < i42) {
            i43 = i42;
        }
        int i44 = i43 - i42;
        int i45 = i2;
        int i46 = i45 + i4;
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(i46, i40);
        int i47 = -i44;
        int i48 = i29;
        int i49 = i40;
        int i50 = i49;
        while (i49 < arrayDeque6.size()) {
            if (i47 >= iCoerceAtLeast2) {
                arrayDeque6.remove(i49);
                i50 = 1;
            } else {
                i48++;
                i47 += i39;
                i49++;
            }
        }
        int i51 = i44;
        int i52 = i47;
        int i53 = i50;
        int i54 = i48;
        int i55 = iMax;
        int i56 = i;
        int i57 = i29;
        int i58 = i42;
        while (true) {
            if (i54 >= i56) {
                i10 = i55;
                i11 = i46;
                i12 = i57;
                arrayDeque = arrayDeque6;
                i13 = i54;
                i14 = i52;
                i15 = i2;
                break;
            }
            if (i52 >= iCoerceAtLeast2 && i52 > 0 && !arrayDeque6.isEmpty()) {
                i10 = i55;
                i11 = i46;
                i15 = i45;
                i12 = i57;
                arrayDeque = arrayDeque6;
                i13 = i54;
                i14 = i52;
                break;
            }
            int i59 = i56;
            int i60 = i57;
            int i61 = i58;
            ArrayDeque arrayDeque7 = arrayDeque6;
            int i62 = i55;
            int i63 = i54;
            int i64 = i52;
            int i65 = iCoerceAtLeast2;
            int i66 = i46;
            MeasuredPage measuredPageFlutterError2 = FlutterError(lazyLayoutMeasureScope, i54, jIsEnabledMessage, pagerLazyLayoutItemProvider, j2, orientation, horizontal, vertical, lazyLayoutMeasureScope.getColorUtilsCompanion(), z, i8);
            int i67 = i59 - 1;
            i52 = i64 + (i63 == i67 ? i8 : i39);
            if (i52 > i61 || i63 == i67) {
                int iMax2 = Math.max(i62, measuredPageFlutterError2.getColorUtilsCompanion());
                arrayDeque3 = arrayDeque7;
                arrayDeque3.add(measuredPageFlutterError2);
                i57 = i60;
                i55 = iMax2;
            } else {
                i51 -= i39;
                i57 = i63 + 1;
                i53 = 1;
                arrayDeque3 = arrayDeque7;
                i55 = i62;
            }
            i54 = i63 + 1;
            i58 = i61;
            arrayDeque6 = arrayDeque3;
            i56 = i59;
            i46 = i66;
            iCoerceAtLeast2 = i65;
            i45 = i2;
        }
        if (i14 < i15) {
            int i68 = i15 - i14;
            int i69 = i51 - i68;
            i14 += i68;
            int i70 = i3;
            int i71 = i12;
            int iMax3 = i10;
            int i72 = i69;
            while (i72 < i70 && i71 > 0) {
                int i73 = i71 - 1;
                ArrayDeque arrayDeque8 = arrayDeque;
                MeasuredPage measuredPageFlutterError3 = FlutterError(lazyLayoutMeasureScope, i73, jIsEnabledMessage, pagerLazyLayoutItemProvider, j2, orientation, horizontal, vertical, lazyLayoutMeasureScope.getColorUtilsCompanion(), z, i8);
                arrayDeque8.add(0, measuredPageFlutterError3);
                iMax3 = Math.max(iMax3, measuredPageFlutterError3.getColorUtilsCompanion());
                i72 += i39;
                i70 = i3;
                arrayDeque = arrayDeque8;
                i71 = i73;
                i13 = i13;
            }
            int i74 = i72;
            arrayDeque2 = arrayDeque;
            i16 = i13;
            i18 = iMax3;
            if (i74 < 0) {
                i17 = i71;
                i14 += i74;
                i19 = 0;
            } else {
                i17 = i71;
                i19 = i74;
            }
        } else {
            arrayDeque2 = arrayDeque;
            i16 = i13;
            i17 = i12;
            i18 = i10;
            i19 = i51;
        }
        if (i19 < 0) {
            throw new IllegalArgumentException("invalid currentFirstPageScrollOffset".toString());
        }
        int i75 = -i19;
        MeasuredPage measuredPage2 = (MeasuredPage) arrayDeque2.first();
        if (i3 > 0 || i5 < 0) {
            int size = arrayDeque2.size();
            int i76 = i19;
            int i77 = 0;
            while (i77 < size && i76 != 0) {
                i20 = i39;
                if (i20 > i76 || i77 == CollectionsKt.getLastIndex(arrayDeque2)) {
                    break;
                }
                i76 -= i20;
                i77++;
                measuredPage2 = (MeasuredPage) arrayDeque2.get(i77);
                i39 = i20;
            }
            i20 = i39;
            measuredPage = measuredPage2;
            i21 = i76;
        } else {
            i20 = i39;
            measuredPage = measuredPage2;
            i21 = i19;
        }
        int i78 = i18;
        MeasuredPage measuredPage3 = measuredPage;
        int i79 = i20;
        int i80 = i75;
        Function1<Integer, MeasuredPage> function1 = new Function1<Integer, MeasuredPage>() { // from class: androidx.compose.foundation.pager.PagerMeasureKt$measurePager$extraPagesBefore$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ MeasuredPage invoke(Integer num) {
                return IsEnabledMessage(num.intValue());
            }

            public final MeasuredPage IsEnabledMessage(int i81) {
                LazyLayoutMeasureScope lazyLayoutMeasureScope2 = lazyLayoutMeasureScope;
                return PagerMeasureKt.FlutterError(lazyLayoutMeasureScope2, i81, jIsEnabledMessage, pagerLazyLayoutItemProvider, j2, orientation, horizontal, vertical, lazyLayoutMeasureScope2.getColorUtilsCompanion(), z, i8);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        };
        int iMax4 = Math.max(0, i17 - i9);
        int i81 = i17 - 1;
        ArrayList arrayListEmptyList = null;
        if (iMax4 <= i81) {
            while (true) {
                if (arrayListEmptyList == null) {
                    arrayListEmptyList = new ArrayList();
                }
                arrayListEmptyList.add(function1.invoke(Integer.valueOf(i81)));
                if (i81 == iMax4) {
                    break;
                }
                i81--;
            }
        }
        int size2 = list.size();
        for (int i82 = 0; i82 < size2; i82++) {
            int iIntValue = list.get(i82).intValue();
            if (iIntValue < iMax4) {
                if (arrayListEmptyList == null) {
                    arrayListEmptyList = new ArrayList();
                }
                arrayListEmptyList.add(function1.invoke(Integer.valueOf(iIntValue)));
            }
        }
        if (arrayListEmptyList == null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        }
        List list2 = arrayListEmptyList;
        int size3 = list2.size();
        int iMax5 = i78;
        for (int i83 = 0; i83 < size3; i83++) {
            iMax5 = Math.max(iMax5, ((MeasuredPage) list2.get(i83)).getColorUtilsCompanion());
        }
        int isEnabledMessage = ((MeasuredPage) arrayDeque2.last()).getIsEnabledMessage();
        int i84 = iMax5;
        Function1<Integer, MeasuredPage> function12 = new Function1<Integer, MeasuredPage>() { // from class: androidx.compose.foundation.pager.PagerMeasureKt$measurePager$extraPagesAfter$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ MeasuredPage invoke(Integer num) {
                return ColorUtils(num.intValue());
            }

            public final MeasuredPage ColorUtils(int i85) {
                LazyLayoutMeasureScope lazyLayoutMeasureScope2 = lazyLayoutMeasureScope;
                return PagerMeasureKt.FlutterError(lazyLayoutMeasureScope2, i85, jIsEnabledMessage, pagerLazyLayoutItemProvider, j2, orientation, horizontal, vertical, lazyLayoutMeasureScope2.getColorUtilsCompanion(), z, i8);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        };
        ArrayDeque arrayDeque9 = arrayDeque2;
        int iMin = Math.min(i9 + isEnabledMessage, i - 1);
        int i85 = isEnabledMessage + 1;
        ArrayList arrayList2 = null;
        if (i85 <= iMin) {
            while (true) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(function12.invoke(Integer.valueOf(i85)));
                if (i85 == iMin) {
                    break;
                }
                i85++;
            }
        }
        int size4 = list.size();
        ArrayList arrayListEmptyList2 = arrayList2;
        for (int i86 = 0; i86 < size4; i86++) {
            int iIntValue2 = list.get(i86).intValue();
            if (iMin + 1 <= iIntValue2 && iIntValue2 < i) {
                if (arrayListEmptyList2 == null) {
                    arrayListEmptyList2 = new ArrayList();
                }
                arrayListEmptyList2.add(function12.invoke(Integer.valueOf(iIntValue2)));
            }
        }
        if (arrayListEmptyList2 == null) {
            arrayListEmptyList2 = CollectionsKt.emptyList();
        }
        int size5 = arrayListEmptyList2.size();
        int iMax6 = i84;
        for (int i87 = 0; i87 < size5; i87++) {
            iMax6 = Math.max(iMax6, ((MeasuredPage) arrayListEmptyList2.get(i87)).getColorUtilsCompanion());
        }
        boolean z2 = Intrinsics.areEqual(measuredPage3, arrayDeque9.first()) && list2.isEmpty() && arrayListEmptyList2.isEmpty();
        if (orientation == Orientation.Vertical) {
            j3 = j;
            i22 = iMax6;
        } else {
            j3 = j;
            i22 = i14;
        }
        int iColorUtilsCompanion = ConstraintsKt.ColorUtilsCompanion(j3, i22);
        if (orientation == Orientation.Vertical) {
            iMax6 = i14;
        }
        int iColorUtils = ConstraintsKt.ColorUtils(j3, iMax6);
        ArrayDeque arrayDeque10 = arrayDeque9;
        LazyLayoutMeasureScope lazyLayoutMeasureScope2 = lazyLayoutMeasureScope;
        int i88 = orientation == Orientation.Vertical ? iColorUtils : iColorUtilsCompanion;
        boolean z3 = i14 < Math.min(i88, i2);
        if (z3) {
            if (i80 != 0) {
                StringBuilder sb = new StringBuilder("non-zero pagesScrollOffset=");
                sb.append(i80);
                throw new IllegalStateException(sb.toString().toString());
            }
            i80 = i80;
        }
        ArrayList arrayList3 = new ArrayList(arrayDeque10.size() + list2.size() + arrayListEmptyList2.size());
        if (z3) {
            if (!list2.isEmpty() || !arrayListEmptyList2.isEmpty()) {
                throw new IllegalArgumentException("No extra pages".toString());
            }
            int size6 = arrayDeque10.size();
            int[] iArr = new int[size6];
            for (int i89 = 0; i89 < size6; i89++) {
                iArr[i89] = i8;
            }
            int[] iArr2 = new int[size6];
            for (int i90 = 0; i90 < size6; i90++) {
                iArr2[i90] = 0;
            }
            Arrangement.Absolute absolute = Arrangement.Absolute.INSTANCE;
            Arrangement.HorizontalOrVertical horizontalOrVerticalIsEnabledMessageCompanion = Arrangement.Absolute.IsEnabledMessageCompanion(lazyLayoutMeasureScope.a_(i5));
            if (orientation == Orientation.Vertical) {
                horizontalOrVerticalIsEnabledMessageCompanion.IsEnabledMessageCompanion(lazyLayoutMeasureScope2, i88, iArr, iArr2);
            } else {
                horizontalOrVerticalIsEnabledMessageCompanion.ColorUtils(lazyLayoutMeasureScope2, i88, iArr, LayoutDirection.Ltr, iArr2);
            }
            IntRange indices = ArraysKt.getIndices(iArr2);
            if (z) {
                indices = RangesKt.reversed(indices);
            }
            int first = indices.getFirst();
            int last = indices.getLast();
            int step = indices.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                while (true) {
                    int wakelockPlusApiCompanionExternalSyntheticLambda0 = iArr2[first];
                    if (z) {
                        i25 = size6;
                        i26 = (size6 - first) - 1;
                    } else {
                        i25 = size6;
                        i26 = first;
                    }
                    MeasuredPage measuredPage4 = (MeasuredPage) arrayDeque10.get(i26);
                    if (z) {
                        wakelockPlusApiCompanionExternalSyntheticLambda0 = (i88 - wakelockPlusApiCompanionExternalSyntheticLambda0) - measuredPage4.getWakelockPlusApiCompanionExternalSyntheticLambda0();
                    }
                    measuredPage4.IsEnabledMessage(wakelockPlusApiCompanionExternalSyntheticLambda0, iColorUtilsCompanion, iColorUtils);
                    arrayList3.add(measuredPage4);
                    if (first == last) {
                        break;
                    }
                    first += step;
                    size6 = i25;
                }
            }
        } else {
            int size7 = list2.size();
            int i91 = i80;
            for (int i92 = 0; i92 < size7; i92++) {
                MeasuredPage measuredPage5 = (MeasuredPage) list2.get(i92);
                i91 -= i41;
                measuredPage5.IsEnabledMessage(i91, iColorUtilsCompanion, iColorUtils);
                arrayList3.add(measuredPage5);
            }
            int size8 = arrayDeque10.size();
            int i93 = i80;
            for (int i94 = 0; i94 < size8; i94++) {
                MeasuredPage measuredPage6 = (MeasuredPage) arrayDeque10.get(i94);
                measuredPage6.IsEnabledMessage(i93, iColorUtilsCompanion, iColorUtils);
                arrayList3.add(measuredPage6);
                i93 += i41;
            }
            int size9 = arrayListEmptyList2.size();
            for (int i95 = 0; i95 < size9; i95++) {
                MeasuredPage measuredPage7 = (MeasuredPage) arrayListEmptyList2.get(i95);
                measuredPage7.IsEnabledMessage(i93, iColorUtilsCompanion, iColorUtils);
                arrayList3.add(measuredPage7);
                i93 += i41;
            }
        }
        final ArrayList arrayList4 = arrayList3;
        if (z2) {
            arrayList = arrayList4;
        } else {
            ArrayList arrayList5 = new ArrayList(arrayList4.size());
            int size10 = arrayList4.size();
            for (int i96 = 0; i96 < size10; i96++) {
                Object obj2 = arrayList4.get(i96);
                MeasuredPage measuredPage8 = (MeasuredPage) obj2;
                if (measuredPage8.getIsEnabledMessage() >= ((MeasuredPage) arrayDeque9.first()).getIsEnabledMessage() && measuredPage8.getIsEnabledMessage() <= ((MeasuredPage) arrayDeque9.last()).getIsEnabledMessage()) {
                    arrayList5.add(obj2);
                }
            }
            arrayList = arrayList5;
        }
        int i97 = orientation == Orientation.Vertical ? iColorUtils : iColorUtilsCompanion;
        if (arrayList.isEmpty()) {
            obj = null;
        } else {
            obj = arrayList.get(0);
            MeasuredPage measuredPage9 = (MeasuredPage) obj;
            float f = -Math.abs(SnapPositionInLayoutKt.IsEnabledMessage(i97, i3, i4, i79, measuredPage9.Messages_gKt, measuredPage9.getIsEnabledMessage(), snapPositionInLayout));
            int lastIndex = CollectionsKt.getLastIndex(arrayList);
            if (lastIndex > 0) {
                float f2 = f;
                int i98 = 1;
                while (true) {
                    Object obj3 = arrayList.get(i98);
                    MeasuredPage measuredPage10 = (MeasuredPage) obj3;
                    int i99 = measuredPage10.Messages_gKt;
                    int isEnabledMessage2 = measuredPage10.getIsEnabledMessage();
                    int i100 = i97;
                    int i101 = i98;
                    float f3 = f2;
                    int i102 = i97;
                    int i103 = lastIndex;
                    float f4 = -Math.abs(SnapPositionInLayoutKt.IsEnabledMessage(i100, i3, i4, i79, i99, isEnabledMessage2, snapPositionInLayout));
                    if (Float.compare(f3, f4) < 0) {
                        f2 = f4;
                        obj = obj3;
                    } else {
                        f2 = f3;
                    }
                    if (i101 == i103) {
                        break;
                    }
                    i98 = i101 + 1;
                    lastIndex = i103;
                    i97 = i102;
                }
            }
        }
        MeasuredPage measuredPage11 = (MeasuredPage) obj;
        if (measuredPage11 != null) {
            i24 = measuredPage11.Messages_gKt;
            i23 = i79;
        } else {
            i23 = i79;
            i24 = 0;
        }
        return new PagerMeasureResult(arrayList, i8, i5, i4, orientation, i32, i11, z, i9, measuredPage3, measuredPage11, i23 == 0 ? 0.0f : RangesKt.coerceIn((-i24) / i23, -0.5f, 0.5f), i21, i16 < i || i14 > i2, function3.invoke(Integer.valueOf(iColorUtilsCompanion), Integer.valueOf(iColorUtils), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.pager.PagerMeasureKt$measurePager$9
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                ColorUtilsCompanion(placementScope);
                return Unit.INSTANCE;
            }

            public final void ColorUtilsCompanion(Placeable.PlacementScope placementScope) {
                int i104;
                int iColorUtilsCompanion2;
                int iToggleMessageCompanion;
                int i105;
                List<MeasuredPage> list3 = arrayList4;
                int size11 = list3.size();
                for (int i106 = 0; i106 < size11; i106++) {
                    MeasuredPage measuredPage12 = list3.get(i106);
                    if (measuredPage12.ToggleMessage == Integer.MIN_VALUE) {
                        throw new IllegalArgumentException("position() should be called first".toString());
                    }
                    int size12 = measuredPage12.WakelockPlusApi.size();
                    for (int i107 = 0; i107 < size12; i107++) {
                        Placeable placeable = measuredPage12.WakelockPlusApi.get(i107);
                        int[] iArr3 = measuredPage12.ToggleMessageCompanion;
                        int i108 = i107 * 2;
                        long jColorUtilsCompanion = IntOffsetKt.ColorUtilsCompanion(iArr3[i108], iArr3[i108 + 1]);
                        if (measuredPage12.WakelockPlusApiCodec) {
                            if (!measuredPage12.FlutterError) {
                                int iColorUtilsCompanion3 = measuredPage12.ToggleMessage - IntOffset.ColorUtilsCompanion(jColorUtilsCompanion);
                                if (measuredPage12.FlutterError) {
                                    i104 = placeable.IsEnabledMessage;
                                } else {
                                    i104 = placeable.Messages_gKt;
                                }
                                iColorUtilsCompanion2 = iColorUtilsCompanion3 - i104;
                            } else {
                                iColorUtilsCompanion2 = IntOffset.ColorUtilsCompanion(jColorUtilsCompanion);
                            }
                            if (measuredPage12.FlutterError) {
                                int iToggleMessageCompanion2 = measuredPage12.ToggleMessage - IntOffset.ToggleMessageCompanion(jColorUtilsCompanion);
                                if (measuredPage12.FlutterError) {
                                    i105 = placeable.IsEnabledMessage;
                                } else {
                                    i105 = placeable.Messages_gKt;
                                }
                                iToggleMessageCompanion = iToggleMessageCompanion2 - i105;
                            } else {
                                iToggleMessageCompanion = IntOffset.ToggleMessageCompanion(jColorUtilsCompanion);
                            }
                            jColorUtilsCompanion = IntOffsetKt.ColorUtilsCompanion(iColorUtilsCompanion2, iToggleMessageCompanion);
                        }
                        long j4 = measuredPage12.WakelockPlusApiCompanioncodec2;
                        long jColorUtilsCompanion2 = IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(jColorUtilsCompanion) + IntOffset.ColorUtilsCompanion(j4), IntOffset.ToggleMessageCompanion(jColorUtilsCompanion) + IntOffset.ToggleMessageCompanion(j4));
                        if (measuredPage12.FlutterError) {
                            Placeable.PlacementScope.ColorUtilsCompanion(placeable, jColorUtilsCompanion2, null, 6);
                        } else {
                            Placeable.PlacementScope.FlutterError(placementScope, placeable, jColorUtilsCompanion2, null, 6);
                        }
                    }
                }
                ObservableScopeInvalidator.FlutterError(mutableState);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        }), i53);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MeasuredPage FlutterError(LazyLayoutMeasureScope lazyLayoutMeasureScope, int i, long j, PagerLazyLayoutItemProvider pagerLazyLayoutItemProvider, long j2, Orientation orientation, Alignment.Horizontal horizontal, Alignment.Vertical vertical, LayoutDirection layoutDirection, boolean z, int i2) {
        Object objColorUtils = pagerLazyLayoutItemProvider.IsEnabledMessage.ColorUtils(i);
        return new MeasuredPage(i, i2, lazyLayoutMeasureScope.ColorUtils(i, j), j2, objColorUtils == null ? pagerLazyLayoutItemProvider.ColorUtilsCompanion.ColorUtils(i) : objColorUtils, orientation, horizontal, vertical, layoutDirection, z, null);
    }
}
