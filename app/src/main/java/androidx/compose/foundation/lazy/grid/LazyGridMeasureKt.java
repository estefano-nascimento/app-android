package androidx.compose.foundation.lazy.grid;

import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimation;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimationSpecsNode;
import androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aõ\u0001\u0010+\u001a\u00020*2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00000\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2/\u0010)\u001a+\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&0$¢\u0006\u0002\b'\u0012\u0004\u0012\u00020(0#H\u0000ø\u0001\u0000¢\u0006\u0004\b+\u0010,\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"", "p0", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLineProvider;", "p1", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItemProvider;", "p2", "p3", "p4", "p5", "p6", "p7", "p8", "", "p9", "Landroidx/compose/ui/unit/Constraints;", "p10", "", "p11", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "p12", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "p13", "p14", "Landroidx/compose/ui/unit/Density;", "p15", "Landroidx/compose/foundation/lazy/grid/LazyGridItemPlacementAnimator;", "p16", "Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider;", "p17", "", "p18", "Lkotlinx/coroutines/CoroutineScope;", "p19", "Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", "p20", "Lkotlin/Function3;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/ui/layout/MeasureResult;", "p21", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasureResult;", "ColorUtilsCompanion", "(ILandroidx/compose/foundation/lazy/grid/LazyGridMeasuredLineProvider;Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItemProvider;IIIIIIFJZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;ZLandroidx/compose/ui/unit/Density;Landroidx/compose/foundation/lazy/grid/LazyGridItemPlacementAnimator;Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider;Ljava/util/List;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/lazy/grid/LazyGridMeasureResult;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyGridMeasureKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final LazyGridMeasureResult ColorUtilsCompanion(int i, LazyGridMeasuredLineProvider lazyGridMeasuredLineProvider, LazyGridMeasuredItemProvider lazyGridMeasuredItemProvider, int i2, int i3, int i4, int i5, int i6, int i7, float f, long j, boolean z, Arrangement.Vertical vertical, Arrangement.Horizontal horizontal, boolean z2, Density density, LazyGridItemPlacementAnimator lazyGridItemPlacementAnimator, LazyGridSpanLayoutProvider lazyGridSpanLayoutProvider, List<Integer> list, CoroutineScope coroutineScope, final MutableState<Unit> mutableState, Function3<? super Integer, ? super Integer, ? super Function1<? super Placeable.PlacementScope, Unit>, ? extends MeasureResult> function3) {
        int i8;
        LazyGridMeasuredLine lazyGridMeasuredLine;
        int iCustomTabsCallback;
        LazyGridMeasuredLine lazyGridMeasuredLine2;
        int i9;
        int iColorUtilsCompanion;
        int iMessages_gKt;
        LazyGridMeasuredLine lazyGridMeasuredLine3;
        int i10;
        List list2;
        final LazyGridItemPlacementAnimator lazyGridItemPlacementAnimator2;
        float f2;
        int i11;
        List list3;
        int i12;
        List list4;
        int i13;
        int i14;
        ArrayList arrayList;
        long jColorUtilsCompanion;
        int i15;
        int i16;
        long[] jArr;
        Object[] objArr;
        long[] jArr2;
        Object[] objArr2;
        long jIsEnabledMessage;
        LazyLayoutAnimation[] lazyLayoutAnimationArr;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        Object[] objArr3;
        long[] jArr3;
        Object[] objArr4;
        long[] jArr4;
        int i26;
        int i27;
        int i28;
        int i29;
        List list5;
        float f3;
        int i30;
        int i31;
        LazyGridMeasuredItem[] colorUtilsCompanion;
        LazyGridMeasuredItem lazyGridMeasuredItem;
        int i32;
        List<Integer> list6 = list;
        if (i3 < 0) {
            throw new IllegalArgumentException("negative beforeContentPadding".toString());
        }
        if (i4 < 0) {
            throw new IllegalArgumentException("negative afterContentPadding".toString());
        }
        if (i <= 0) {
            return new LazyGridMeasureResult(null, 0, false, 0.0f, function3.invoke(Integer.valueOf(Constraints.WakelockPlusApi(j)), Integer.valueOf(Constraints.ToggleMessage(j)), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridMeasureKt$measureLazyGrid$3
                public final void FlutterError(Placeable.PlacementScope placementScope) {
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                    FlutterError(placementScope);
                    return Unit.INSTANCE;
                }
            }), false, CollectionsKt.emptyList(), -i3, i2 + i4, 0, z2, z ? Orientation.Vertical : Orientation.Horizontal, i4, i5);
        }
        int iRoundToInt = MathKt.roundToInt(f);
        int i33 = i7 - iRoundToInt;
        if (i6 == 0 && i33 < 0) {
            iRoundToInt += i33;
            i33 = 0;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        int i34 = -i3;
        int i35 = (i5 < 0 ? i5 : 0) + i34;
        int isEnabledMessage = i33 + i35;
        int i36 = i6;
        while (isEnabledMessage < 0 && i36 > 0) {
            int i37 = i36 - 1;
            LazyGridMeasuredLine lazyGridMeasuredLineIsEnabledMessageCompanion = lazyGridMeasuredLineProvider.IsEnabledMessageCompanion(i37);
            arrayDeque.add(0, lazyGridMeasuredLineIsEnabledMessageCompanion);
            isEnabledMessage += lazyGridMeasuredLineIsEnabledMessageCompanion.getIsEnabledMessage();
            i36 = i37;
        }
        if (isEnabledMessage < i35) {
            iRoundToInt += isEnabledMessage;
            isEnabledMessage = i35;
        }
        int i38 = isEnabledMessage - i35;
        int i39 = i2 + i4;
        int i40 = i36;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i39, 0);
        int i41 = i40;
        int isEnabledMessage2 = -i38;
        int i42 = 0;
        boolean z3 = false;
        while (i42 < arrayDeque.size()) {
            if (isEnabledMessage2 >= iCoerceAtLeast) {
                arrayDeque.remove(i42);
                z3 = true;
            } else {
                i41++;
                isEnabledMessage2 += ((LazyGridMeasuredLine) arrayDeque.get(i42)).getIsEnabledMessage();
                i42++;
            }
        }
        int i43 = i40;
        int i44 = i41;
        int isEnabledMessage3 = i38;
        while (i44 < i && (isEnabledMessage2 < iCoerceAtLeast || isEnabledMessage2 <= 0 || arrayDeque.isEmpty())) {
            int i45 = iCoerceAtLeast;
            LazyGridMeasuredLine lazyGridMeasuredLineIsEnabledMessageCompanion2 = lazyGridMeasuredLineProvider.IsEnabledMessageCompanion(i44);
            i8 = i43;
            if (lazyGridMeasuredLineIsEnabledMessageCompanion2.ColorUtilsCompanion.length == 0) {
                break;
            }
            int isEnabledMessage4 = isEnabledMessage2 + lazyGridMeasuredLineIsEnabledMessageCompanion2.getIsEnabledMessage();
            if (isEnabledMessage4 <= i35) {
                i32 = isEnabledMessage4;
                if (((LazyGridMeasuredItem) ArraysKt.last(lazyGridMeasuredLineIsEnabledMessageCompanion2.getColorUtilsCompanion())).getICustomTabsCallback() != i - 1) {
                    isEnabledMessage3 -= lazyGridMeasuredLineIsEnabledMessageCompanion2.getIsEnabledMessage();
                    i43 = i44 + 1;
                    z3 = true;
                }
                i44++;
                iCoerceAtLeast = i45;
                isEnabledMessage2 = i32;
            } else {
                i32 = isEnabledMessage4;
            }
            arrayDeque.add(lazyGridMeasuredLineIsEnabledMessageCompanion2);
            i43 = i8;
            i44++;
            iCoerceAtLeast = i45;
            isEnabledMessage2 = i32;
        }
        i8 = i43;
        if (isEnabledMessage2 < i2) {
            int i46 = i2 - isEnabledMessage2;
            isEnabledMessage2 += i46;
            isEnabledMessage3 -= i46;
            int i47 = i8;
            while (isEnabledMessage3 < i3 && i47 > 0) {
                i47--;
                LazyGridMeasuredLine lazyGridMeasuredLineIsEnabledMessageCompanion3 = lazyGridMeasuredLineProvider.IsEnabledMessageCompanion(i47);
                arrayDeque.add(0, lazyGridMeasuredLineIsEnabledMessageCompanion3);
                isEnabledMessage3 += lazyGridMeasuredLineIsEnabledMessageCompanion3.getIsEnabledMessage();
            }
            iRoundToInt += i46;
            if (isEnabledMessage3 < 0) {
                iRoundToInt += isEnabledMessage3;
                isEnabledMessage2 += isEnabledMessage3;
                isEnabledMessage3 = 0;
            }
        }
        float f4 = (MathKt.getSign(MathKt.roundToInt(f)) != MathKt.getSign(iRoundToInt) || Math.abs(MathKt.roundToInt(f)) < Math.abs(iRoundToInt)) ? f : iRoundToInt;
        if (isEnabledMessage3 < 0) {
            throw new IllegalArgumentException("negative initial offset".toString());
        }
        int i48 = -isEnabledMessage3;
        LazyGridMeasuredLine lazyGridMeasuredLine4 = (LazyGridMeasuredLine) arrayDeque.first();
        LazyGridMeasuredItem lazyGridMeasuredItem2 = (LazyGridMeasuredItem) ArraysKt.firstOrNull(lazyGridMeasuredLine4.getColorUtilsCompanion());
        int iCustomTabsCallback2 = lazyGridMeasuredItem2 != null ? lazyGridMeasuredItem2.getICustomTabsCallback() : 0;
        LazyGridMeasuredLine lazyGridMeasuredLine5 = (LazyGridMeasuredLine) arrayDeque.lastOrNull();
        if (lazyGridMeasuredLine5 == null || (colorUtilsCompanion = lazyGridMeasuredLine5.getColorUtilsCompanion()) == null || (lazyGridMeasuredItem = (LazyGridMeasuredItem) ArraysKt.lastOrNull(colorUtilsCompanion)) == null) {
            lazyGridMeasuredLine = lazyGridMeasuredLine4;
            iCustomTabsCallback = 0;
        } else {
            iCustomTabsCallback = lazyGridMeasuredItem.getICustomTabsCallback();
            lazyGridMeasuredLine = lazyGridMeasuredLine4;
        }
        int size = list.size();
        int i49 = isEnabledMessage3;
        List listEmptyList = null;
        int i50 = 0;
        while (i50 < size) {
            int i51 = size;
            int iIntValue = list6.get(i50).intValue();
            if (iIntValue < 0 || iIntValue >= iCustomTabsCallback2) {
                f3 = f4;
                i30 = i48;
                i31 = iCustomTabsCallback2;
            } else {
                i31 = iCustomTabsCallback2;
                LazyGridSpanLayoutProvider lazyGridSpanLayoutProvider2 = lazyGridMeasuredLineProvider.ToggleMessage;
                f3 = f4;
                i30 = i48;
                LazyGridMeasuredItem lazyGridMeasuredItemFlutterError = lazyGridMeasuredItemProvider.FlutterError(iIntValue, lazyGridMeasuredItemProvider.IsEnabledMessage, lazyGridMeasuredLineProvider.ColorUtils(0, lazyGridSpanLayoutProvider2.IsEnabledMessage(iIntValue, lazyGridSpanLayoutProvider2.WakelockPlusApiCompanion)));
                ArrayList arrayList2 = listEmptyList == null ? new ArrayList() : listEmptyList;
                arrayList2.add(lazyGridMeasuredItemFlutterError);
                listEmptyList = arrayList2;
            }
            i50++;
            iCustomTabsCallback2 = i31;
            size = i51;
            f4 = f3;
            i48 = i30;
        }
        float f5 = f4;
        int i52 = i48;
        int i53 = iCustomTabsCallback2;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List list7 = listEmptyList;
        int size2 = list.size();
        List listEmptyList2 = null;
        int i54 = 0;
        while (i54 < size2) {
            int iIntValue2 = list6.get(i54).intValue();
            int i55 = size2;
            if (iCustomTabsCallback + 1 > iIntValue2 || iIntValue2 >= i) {
                list5 = list7;
            } else {
                LazyGridSpanLayoutProvider lazyGridSpanLayoutProvider3 = lazyGridMeasuredLineProvider.ToggleMessage;
                list5 = list7;
                LazyGridMeasuredItem lazyGridMeasuredItemFlutterError2 = lazyGridMeasuredItemProvider.FlutterError(iIntValue2, lazyGridMeasuredItemProvider.IsEnabledMessage, lazyGridMeasuredLineProvider.ColorUtils(0, lazyGridSpanLayoutProvider3.IsEnabledMessage(iIntValue2, lazyGridSpanLayoutProvider3.WakelockPlusApiCompanion)));
                if (listEmptyList2 == null) {
                    listEmptyList2 = new ArrayList();
                }
                listEmptyList2.add(lazyGridMeasuredItemFlutterError2);
            }
            i54++;
            list6 = list;
            size2 = i55;
            list7 = list5;
        }
        List list8 = list7;
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        if (i3 > 0 || i5 < 0) {
            int size3 = arrayDeque.size();
            lazyGridMeasuredLine2 = lazyGridMeasuredLine;
            i9 = i49;
            int i56 = 0;
            while (i56 < size3) {
                int isEnabledMessage5 = ((LazyGridMeasuredLine) arrayDeque.get(i56)).getIsEnabledMessage();
                if (i9 == 0 || isEnabledMessage5 > i9 || i56 == CollectionsKt.getLastIndex(arrayDeque)) {
                    break;
                }
                i9 -= isEnabledMessage5;
                i56++;
                lazyGridMeasuredLine2 = (LazyGridMeasuredLine) arrayDeque.get(i56);
            }
        } else {
            lazyGridMeasuredLine2 = lazyGridMeasuredLine;
            i9 = i49;
        }
        if (z) {
            iColorUtilsCompanion = Constraints.WakelockPlusApiCompanion(j);
        } else {
            iColorUtilsCompanion = ConstraintsKt.ColorUtilsCompanion(j, isEnabledMessage2);
        }
        if (z) {
            iMessages_gKt = ConstraintsKt.ColorUtils(j, isEnabledMessage2);
        } else {
            iMessages_gKt = Constraints.Messages_gKt(j);
        }
        ArrayDeque arrayDeque2 = arrayDeque;
        int i57 = z ? iMessages_gKt : iColorUtilsCompanion;
        boolean z4 = isEnabledMessage2 < Math.min(i57, i2);
        if (z4 && i52 != 0) {
            throw new IllegalStateException("non-zero firstLineScrollOffset".toString());
        }
        int i58 = 0;
        int length = 0;
        for (int size4 = arrayDeque2.size(); i58 < size4; size4 = size4) {
            length += ((LazyGridMeasuredLine) arrayDeque2.get(i58)).getColorUtilsCompanion().length;
            i58++;
        }
        ArrayList arrayList3 = new ArrayList(length);
        if (z4) {
            if (!list8.isEmpty() || !listEmptyList2.isEmpty()) {
                throw new IllegalArgumentException("no items".toString());
            }
            int size5 = arrayDeque2.size();
            int[] iArr = new int[size5];
            int i59 = 0;
            while (i59 < size5) {
                if (z2) {
                    i28 = i9;
                    i29 = (size5 - i59) - 1;
                } else {
                    i28 = i9;
                    i29 = i59;
                }
                iArr[i59] = ((LazyGridMeasuredLine) arrayDeque2.get(i29)).getIsEnabledMessageCompanion();
                i59++;
                i9 = i28;
            }
            i10 = i9;
            int[] iArr2 = new int[size5];
            for (int i60 = 0; i60 < size5; i60++) {
                iArr2[i60] = 0;
            }
            if (z) {
                lazyGridMeasuredLine3 = lazyGridMeasuredLine2;
                if (vertical == null) {
                    throw new IllegalArgumentException("null verticalArrangement".toString());
                }
                vertical.IsEnabledMessageCompanion(density, i57, iArr, iArr2);
            } else {
                lazyGridMeasuredLine3 = lazyGridMeasuredLine2;
                if (horizontal == null) {
                    throw new IllegalArgumentException("null horizontalArrangement".toString());
                }
                horizontal.ColorUtils(density, i57, iArr, LayoutDirection.Ltr, iArr2);
            }
            IntRange indices = ArraysKt.getIndices(iArr2);
            if (z2) {
                indices = RangesKt.reversed(indices);
            }
            int first = indices.getFirst();
            int last = indices.getLast();
            int step = indices.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                while (true) {
                    int isEnabledMessageCompanion = iArr2[first];
                    if (z2) {
                        i26 = size5;
                        i27 = (size5 - first) - 1;
                    } else {
                        i26 = size5;
                        i27 = first;
                    }
                    LazyGridMeasuredLine lazyGridMeasuredLine6 = (LazyGridMeasuredLine) arrayDeque2.get(i27);
                    if (z2) {
                        isEnabledMessageCompanion = (i57 - isEnabledMessageCompanion) - lazyGridMeasuredLine6.getIsEnabledMessageCompanion();
                    }
                    int i61 = i57;
                    int i62 = isEnabledMessageCompanion;
                    int[] iArr3 = iArr2;
                    CollectionsKt.addAll(arrayList3, lazyGridMeasuredLine6.ColorUtils(i62, iColorUtilsCompanion, iMessages_gKt));
                    if (first == last) {
                        break;
                    }
                    first += step;
                    size5 = i26;
                    iArr2 = iArr3;
                    i57 = i61;
                }
            }
            list2 = list8;
        } else {
            lazyGridMeasuredLine3 = lazyGridMeasuredLine2;
            i10 = i9;
            int size6 = list8.size() - 1;
            if (size6 >= 0) {
                int iCustomTabsCallbackStubProxy = i52;
                while (true) {
                    int i63 = size6 - 1;
                    list2 = list8;
                    LazyGridMeasuredItem lazyGridMeasuredItem3 = (LazyGridMeasuredItem) list2.get(size6);
                    iCustomTabsCallbackStubProxy -= lazyGridMeasuredItem3.getICustomTabsCallbackStubProxy();
                    lazyGridMeasuredItem3.IsEnabledMessage(iCustomTabsCallbackStubProxy, 0, iColorUtilsCompanion, iMessages_gKt, -1, -1);
                    arrayList3.add(lazyGridMeasuredItem3);
                    if (i63 < 0) {
                        break;
                    }
                    size6 = i63;
                    list8 = list2;
                }
            } else {
                list2 = list8;
            }
            int iCustomTabsCallbackStubProxy2 = i52;
            int i64 = 0;
            for (int size7 = arrayDeque2.size(); i64 < size7; size7 = size7) {
                LazyGridMeasuredLine lazyGridMeasuredLine7 = (LazyGridMeasuredLine) arrayDeque2.get(i64);
                CollectionsKt.addAll(arrayList3, lazyGridMeasuredLine7.ColorUtils(iCustomTabsCallbackStubProxy2, iColorUtilsCompanion, iMessages_gKt));
                iCustomTabsCallbackStubProxy2 += lazyGridMeasuredLine7.getIsEnabledMessage();
                i64++;
            }
            int size8 = listEmptyList2.size();
            for (int i65 = 0; i65 < size8; i65++) {
                LazyGridMeasuredItem lazyGridMeasuredItem4 = (LazyGridMeasuredItem) listEmptyList2.get(i65);
                lazyGridMeasuredItem4.IsEnabledMessage(iCustomTabsCallbackStubProxy2, 0, iColorUtilsCompanion, iMessages_gKt, -1, -1);
                arrayList3.add(lazyGridMeasuredItem4);
                iCustomTabsCallbackStubProxy2 += lazyGridMeasuredItem4.getICustomTabsCallbackStubProxy();
            }
        }
        final ArrayList arrayList4 = arrayList3;
        int i66 = (int) f5;
        int size9 = arrayList4.size();
        int i67 = 0;
        while (true) {
            if (i67 < size9) {
                if (LazyGridItemPlacementAnimator.IsEnabledMessage((LazyGridMeasuredItem) arrayList4.get(i67))) {
                    lazyGridItemPlacementAnimator2 = lazyGridItemPlacementAnimator;
                    break;
                }
                i67++;
            } else {
                lazyGridItemPlacementAnimator2 = lazyGridItemPlacementAnimator;
                if (lazyGridItemPlacementAnimator2.IsEnabledMessage.ColorUtils == 0) {
                    lazyGridItemPlacementAnimator2.IsEnabledMessage.ColorUtils();
                    lazyGridItemPlacementAnimator2.FlutterError = LazyLayoutKeyIndexMap.INSTANCE;
                    lazyGridItemPlacementAnimator2.IsEnabledMessageCompanion = -1;
                    f2 = f5;
                    i11 = isEnabledMessage2;
                    list3 = list2;
                    i12 = iCustomTabsCallback;
                    list4 = listEmptyList2;
                    i13 = iColorUtilsCompanion;
                    i14 = iMessages_gKt;
                }
            }
        }
        int i68 = lazyGridItemPlacementAnimator2.IsEnabledMessageCompanion;
        LazyGridMeasuredItem lazyGridMeasuredItem5 = (LazyGridMeasuredItem) CollectionsKt.firstOrNull((List) arrayList4);
        lazyGridItemPlacementAnimator2.IsEnabledMessageCompanion = lazyGridMeasuredItem5 != null ? lazyGridMeasuredItem5.getICustomTabsCallback() : 0;
        final LazyLayoutKeyIndexMap lazyLayoutKeyIndexMap = lazyGridItemPlacementAnimator2.FlutterError;
        lazyGridItemPlacementAnimator2.FlutterError = lazyGridMeasuredItemProvider.Messages_gKt.getFlutterError();
        int i69 = z ? iMessages_gKt : iColorUtilsCompanion;
        if (z) {
            f2 = f5;
            jColorUtilsCompanion = IntOffsetKt.ColorUtilsCompanion(0, i66);
        } else {
            f2 = f5;
            jColorUtilsCompanion = IntOffsetKt.ColorUtilsCompanion(i66, 0);
        }
        MutableScatterMap<Object, ItemInfo> mutableScatterMap = lazyGridItemPlacementAnimator2.IsEnabledMessage;
        Object[] objArr5 = mutableScatterMap.IsEnabledMessage;
        long[] jArr5 = mutableScatterMap.FlutterError;
        list4 = listEmptyList2;
        int length2 = jArr5.length - 2;
        list3 = list2;
        if (length2 >= 0) {
            i16 = iMessages_gKt;
            int i70 = 0;
            while (true) {
                long j2 = jArr5[i70];
                i15 = iColorUtilsCompanion;
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i71 = 8 - ((~(i70 - length2)) >>> 31);
                    int i72 = 0;
                    while (i72 < i71) {
                        if ((j2 & 255) < 128) {
                            jArr4 = jArr5;
                            objArr4 = objArr5;
                            lazyGridItemPlacementAnimator2.ColorUtils.IsEnabledMessage(objArr5[(i70 << 3) + i72]);
                        } else {
                            objArr4 = objArr5;
                            jArr4 = jArr5;
                        }
                        j2 >>= 8;
                        i72++;
                        objArr5 = objArr4;
                        jArr5 = jArr4;
                    }
                    objArr3 = objArr5;
                    jArr3 = jArr5;
                    if (i71 != 8) {
                        break;
                    }
                } else {
                    objArr3 = objArr5;
                    jArr3 = jArr5;
                }
                if (i70 == length2) {
                    break;
                }
                i70++;
                iColorUtilsCompanion = i15;
                objArr5 = objArr3;
                jArr5 = jArr3;
            }
        } else {
            i15 = iColorUtilsCompanion;
            i16 = iMessages_gKt;
        }
        int size10 = arrayList4.size();
        int i73 = 0;
        while (i73 < size10) {
            LazyGridMeasuredItem lazyGridMeasuredItem6 = (LazyGridMeasuredItem) arrayList4.get(i73);
            lazyGridItemPlacementAnimator2.ColorUtils.FlutterError(lazyGridMeasuredItem6.getCoroutineDebuggingKt());
            if (LazyGridItemPlacementAnimator.IsEnabledMessage(lazyGridMeasuredItem6)) {
                ItemInfo itemInfoIsEnabledMessageCompanion = lazyGridItemPlacementAnimator2.IsEnabledMessage.IsEnabledMessageCompanion(lazyGridMeasuredItem6.getCoroutineDebuggingKt());
                if (itemInfoIsEnabledMessageCompanion == null) {
                    ItemInfo itemInfo = new ItemInfo(lazyGridMeasuredItem6.get_BOUNDARY(), lazyGridMeasuredItem6.IsEnabledMessage ? IntOffset.ColorUtilsCompanion(lazyGridMeasuredItem6.Messages_gKt) : IntOffset.ToggleMessageCompanion(lazyGridMeasuredItem6.Messages_gKt));
                    int length3 = itemInfo.FlutterError.length;
                    for (int size11 = lazyGridMeasuredItem6.WakelockPlusApi.size(); size11 < length3; size11++) {
                        LazyLayoutAnimation lazyLayoutAnimation = itemInfo.FlutterError[size11];
                        if (lazyLayoutAnimation != null) {
                            lazyLayoutAnimation.ToggleMessage();
                        }
                    }
                    if (itemInfo.FlutterError.length != lazyGridMeasuredItem6.WakelockPlusApi.size()) {
                        Object[] objArrCopyOf = Arrays.copyOf(itemInfo.FlutterError, lazyGridMeasuredItem6.WakelockPlusApi.size());
                        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
                        itemInfo.FlutterError = (LazyLayoutAnimation[]) objArrCopyOf;
                    }
                    int size12 = lazyGridMeasuredItem6.WakelockPlusApi.size();
                    int i74 = 0;
                    while (i74 < size12) {
                        LazyLayoutAnimationSpecsNode lazyLayoutAnimationSpecsNodeColorUtils = LazyGridItemPlacementAnimatorKt.ColorUtils(lazyGridMeasuredItem6.WakelockPlusApi.get(i74).getICustomTabsServiceDefault());
                        if (lazyLayoutAnimationSpecsNodeColorUtils == null) {
                            LazyLayoutAnimation lazyLayoutAnimation2 = itemInfo.FlutterError[i74];
                            if (lazyLayoutAnimation2 != null) {
                                lazyLayoutAnimation2.ToggleMessage();
                            }
                            itemInfo.FlutterError[i74] = null;
                            i25 = size10;
                        } else {
                            LazyLayoutAnimation lazyLayoutAnimation3 = itemInfo.FlutterError[i74];
                            if (lazyLayoutAnimation3 == null) {
                                i25 = size10;
                                lazyLayoutAnimation3 = new LazyLayoutAnimation(coroutineScope);
                                itemInfo.FlutterError[i74] = lazyLayoutAnimation3;
                            } else {
                                i25 = size10;
                            }
                            lazyLayoutAnimation3.ColorUtils = lazyLayoutAnimationSpecsNodeColorUtils.IsEnabledMessageCompanion;
                            lazyLayoutAnimation3.WakelockPlusApi = lazyLayoutAnimationSpecsNodeColorUtils.ColorUtilsCompanion;
                        }
                        i74++;
                        size10 = i25;
                    }
                    i19 = size10;
                    lazyGridItemPlacementAnimator2.IsEnabledMessage.ColorUtilsCompanion(lazyGridMeasuredItem6.getCoroutineDebuggingKt(), itemInfo);
                    int iColorUtilsCompanion2 = lazyLayoutKeyIndexMap.ColorUtilsCompanion(lazyGridMeasuredItem6.getCoroutineDebuggingKt());
                    if (iColorUtilsCompanion2 == -1 || lazyGridMeasuredItem6.getICustomTabsCallback() == iColorUtilsCompanion2) {
                        long j3 = lazyGridMeasuredItem6.Messages_gKt;
                        LazyGridItemPlacementAnimator.IsEnabledMessage(lazyGridMeasuredItem6, lazyGridMeasuredItem6.getIsEnabledMessage() ? IntOffset.ToggleMessageCompanion(j3) : IntOffset.ColorUtilsCompanion(j3), itemInfo);
                    } else if (iColorUtilsCompanion2 < i68) {
                        lazyGridItemPlacementAnimator2.ToggleMessageCompanion.add(lazyGridMeasuredItem6);
                    } else {
                        lazyGridItemPlacementAnimator2.Messages_gKt.add(lazyGridMeasuredItem6);
                    }
                    i20 = isEnabledMessage2;
                    i21 = i68;
                    i22 = iCustomTabsCallback;
                } else {
                    i19 = size10;
                    LazyLayoutAnimation[] lazyLayoutAnimationArr2 = itemInfoIsEnabledMessageCompanion.FlutterError;
                    int length4 = lazyLayoutAnimationArr2.length;
                    int i75 = 0;
                    while (i75 < length4) {
                        LazyLayoutAnimation lazyLayoutAnimation4 = lazyLayoutAnimationArr2[i75];
                        int i76 = isEnabledMessage2;
                        if (lazyLayoutAnimation4 != null) {
                            long j4 = lazyLayoutAnimation4.WakelockPlusApiCompanion;
                            LazyLayoutAnimation.Companion companion = LazyLayoutAnimation.INSTANCE;
                            i23 = i68;
                            i24 = iCustomTabsCallback;
                            if (!IntOffset.IsEnabledMessageCompanion(j4, LazyLayoutAnimation.Companion.FlutterError())) {
                                long j5 = lazyLayoutAnimation4.WakelockPlusApiCompanion;
                                lazyLayoutAnimation4.WakelockPlusApiCompanion = IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(j5) + IntOffset.ColorUtilsCompanion(jColorUtilsCompanion), IntOffset.ToggleMessageCompanion(j5) + IntOffset.ToggleMessageCompanion(jColorUtilsCompanion));
                            }
                        } else {
                            i23 = i68;
                            i24 = iCustomTabsCallback;
                        }
                        i75++;
                        i68 = i23;
                        isEnabledMessage2 = i76;
                        iCustomTabsCallback = i24;
                    }
                    i20 = isEnabledMessage2;
                    i21 = i68;
                    i22 = iCustomTabsCallback;
                    itemInfoIsEnabledMessageCompanion.ColorUtilsCompanion = lazyGridMeasuredItem6.get_BOUNDARY();
                    itemInfoIsEnabledMessageCompanion.IsEnabledMessage = lazyGridMeasuredItem6.IsEnabledMessage ? IntOffset.ColorUtilsCompanion(lazyGridMeasuredItem6.Messages_gKt) : IntOffset.ToggleMessageCompanion(lazyGridMeasuredItem6.Messages_gKt);
                    lazyGridItemPlacementAnimator2.FlutterError(lazyGridMeasuredItem6);
                }
            } else {
                i19 = size10;
                i20 = isEnabledMessage2;
                i21 = i68;
                i22 = iCustomTabsCallback;
                lazyGridItemPlacementAnimator2.IsEnabledMessage.ColorUtils(lazyGridMeasuredItem6.getCoroutineDebuggingKt());
            }
            i73++;
            size10 = i19;
            i68 = i21;
            isEnabledMessage2 = i20;
            iCustomTabsCallback = i22;
        }
        i11 = isEnabledMessage2;
        i12 = iCustomTabsCallback;
        List<LazyGridMeasuredItem> list9 = lazyGridItemPlacementAnimator2.ToggleMessageCompanion;
        if (list9.size() > 1) {
            CollectionsKt.sortWith(list9, new Comparator() { // from class: androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator$onMeasured$$inlined$sortByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(lazyLayoutKeyIndexMap.ColorUtilsCompanion(((LazyGridMeasuredItem) t2).getCoroutineDebuggingKt())), Integer.valueOf(lazyLayoutKeyIndexMap.ColorUtilsCompanion(((LazyGridMeasuredItem) t).getCoroutineDebuggingKt())));
                }
            });
        }
        List<LazyGridMeasuredItem> list10 = lazyGridItemPlacementAnimator2.ToggleMessageCompanion;
        int size13 = list10.size();
        int i77 = -1;
        int i78 = 0;
        int iCustomTabsCallbackDefault = 0;
        for (int i79 = 0; i79 < size13; i79++) {
            LazyGridMeasuredItem lazyGridMeasuredItem7 = list10.get(i79);
            if (z) {
                i18 = lazyGridMeasuredItem7.WakelockPlusApiCompanioncodec2;
            } else {
                i18 = lazyGridMeasuredItem7.IsEnabledMessageCompanion;
            }
            if (i18 != -1 && i18 == i77) {
                iCustomTabsCallbackDefault = Math.max(iCustomTabsCallbackDefault, lazyGridMeasuredItem7.getICustomTabsCallbackDefault());
            } else {
                i78 += iCustomTabsCallbackDefault;
                iCustomTabsCallbackDefault = lazyGridMeasuredItem7.getICustomTabsCallbackDefault();
                i77 = i18;
            }
            LazyGridItemPlacementAnimator.FlutterError(lazyGridItemPlacementAnimator2, lazyGridMeasuredItem7, (0 - i78) - lazyGridMeasuredItem7.getICustomTabsCallbackDefault());
            lazyGridItemPlacementAnimator2.FlutterError(lazyGridMeasuredItem7);
        }
        List<LazyGridMeasuredItem> list11 = lazyGridItemPlacementAnimator2.Messages_gKt;
        if (list11.size() > 1) {
            CollectionsKt.sortWith(list11, new Comparator() { // from class: androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator$onMeasured$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(lazyLayoutKeyIndexMap.ColorUtilsCompanion(((LazyGridMeasuredItem) t).getCoroutineDebuggingKt())), Integer.valueOf(lazyLayoutKeyIndexMap.ColorUtilsCompanion(((LazyGridMeasuredItem) t2).getCoroutineDebuggingKt())));
                }
            });
        }
        List<LazyGridMeasuredItem> list12 = lazyGridItemPlacementAnimator2.Messages_gKt;
        int size14 = list12.size();
        int i80 = -1;
        int i81 = 0;
        int iCustomTabsCallbackDefault2 = 0;
        for (int i82 = 0; i82 < size14; i82++) {
            LazyGridMeasuredItem lazyGridMeasuredItem8 = list12.get(i82);
            if (z) {
                i17 = lazyGridMeasuredItem8.WakelockPlusApiCompanioncodec2;
            } else {
                i17 = lazyGridMeasuredItem8.IsEnabledMessageCompanion;
            }
            if (i17 != -1 && i17 == i80) {
                iCustomTabsCallbackDefault2 = Math.max(iCustomTabsCallbackDefault2, lazyGridMeasuredItem8.getICustomTabsCallbackDefault());
            } else {
                i81 += iCustomTabsCallbackDefault2;
                iCustomTabsCallbackDefault2 = lazyGridMeasuredItem8.getICustomTabsCallbackDefault();
                i80 = i17;
            }
            LazyGridItemPlacementAnimator.FlutterError(lazyGridItemPlacementAnimator2, lazyGridMeasuredItem8, i69 + i81);
            lazyGridItemPlacementAnimator2.FlutterError(lazyGridMeasuredItem8);
        }
        MutableScatterSet<Object> mutableScatterSet = lazyGridItemPlacementAnimator2.ColorUtils;
        Object[] objArr6 = mutableScatterSet.IsEnabledMessage;
        long[] jArr6 = mutableScatterSet.ColorUtils;
        int length5 = jArr6.length - 2;
        if (length5 >= 0) {
            int i83 = 0;
            while (true) {
                long j6 = jArr6[i83];
                if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i84 = 8 - ((~(i83 - length5)) >>> 31);
                    int i85 = 0;
                    while (i85 < i84) {
                        if ((j6 & 255) < 128) {
                            Object obj = objArr6[(i83 << 3) + i85];
                            ItemInfo itemInfoIsEnabledMessageCompanion2 = lazyGridItemPlacementAnimator2.IsEnabledMessage.IsEnabledMessageCompanion(obj);
                            Intrinsics.checkNotNull(itemInfoIsEnabledMessageCompanion2);
                            ItemInfo itemInfo2 = itemInfoIsEnabledMessageCompanion2;
                            int iColorUtilsCompanion3 = lazyGridItemPlacementAnimator2.FlutterError.ColorUtilsCompanion(obj);
                            jArr2 = jArr6;
                            if (iColorUtilsCompanion3 != -1) {
                                if (z) {
                                    objArr2 = objArr6;
                                    jIsEnabledMessage = Constraints.FlutterError.IsEnabledMessageCompanion(itemInfo2.ColorUtilsCompanion);
                                } else {
                                    objArr2 = objArr6;
                                    jIsEnabledMessage = Constraints.FlutterError.IsEnabledMessage(itemInfo2.ColorUtilsCompanion);
                                }
                                LazyGridMeasuredItem lazyGridMeasuredItemFlutterError3 = lazyGridMeasuredItemProvider.FlutterError(iColorUtilsCompanion3, lazyGridMeasuredItemProvider.IsEnabledMessage, jIsEnabledMessage);
                                lazyGridMeasuredItemFlutterError3.ToggleMessage = true;
                                LazyLayoutAnimation[] lazyLayoutAnimationArr3 = itemInfo2.FlutterError;
                                int length6 = lazyLayoutAnimationArr3.length;
                                int i86 = 0;
                                while (true) {
                                    if (i86 < length6) {
                                        LazyLayoutAnimation lazyLayoutAnimation5 = lazyLayoutAnimationArr3[i86];
                                        int i87 = length6;
                                        if (lazyLayoutAnimation5 != null) {
                                            boolean zMessages_gKt = lazyLayoutAnimation5.Messages_gKt();
                                            lazyLayoutAnimationArr = lazyLayoutAnimationArr3;
                                            if (zMessages_gKt) {
                                                break;
                                            }
                                        } else {
                                            lazyLayoutAnimationArr = lazyLayoutAnimationArr3;
                                        }
                                        i86++;
                                        length6 = i87;
                                        lazyLayoutAnimationArr3 = lazyLayoutAnimationArr;
                                    } else if (iColorUtilsCompanion3 == lazyLayoutKeyIndexMap.ColorUtilsCompanion(obj)) {
                                        lazyGridItemPlacementAnimator2.IsEnabledMessage.ColorUtils(obj);
                                    }
                                }
                                if (iColorUtilsCompanion3 < lazyGridItemPlacementAnimator2.IsEnabledMessageCompanion) {
                                    lazyGridItemPlacementAnimator2.ToggleMessage.add(lazyGridMeasuredItemFlutterError3);
                                } else {
                                    lazyGridItemPlacementAnimator2.ColorUtilsCompanion.add(lazyGridMeasuredItemFlutterError3);
                                }
                                j6 >>= 8;
                                i85++;
                                jArr6 = jArr2;
                                objArr6 = objArr2;
                            } else {
                                lazyGridItemPlacementAnimator2.IsEnabledMessage.ColorUtils(obj);
                            }
                        } else {
                            jArr2 = jArr6;
                        }
                        objArr2 = objArr6;
                        j6 >>= 8;
                        i85++;
                        jArr6 = jArr2;
                        objArr6 = objArr2;
                    }
                    jArr = jArr6;
                    objArr = objArr6;
                    if (i84 != 8) {
                        break;
                    }
                } else {
                    jArr = jArr6;
                    objArr = objArr6;
                }
                if (i83 == length5) {
                    break;
                }
                i83++;
                jArr6 = jArr;
                objArr6 = objArr;
            }
        }
        List<LazyGridMeasuredItem> list13 = lazyGridItemPlacementAnimator2.ToggleMessage;
        if (list13.size() > 1) {
            CollectionsKt.sortWith(list13, new Comparator() { // from class: androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator$onMeasured$$inlined$sortByDescending$2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(lazyGridItemPlacementAnimator2.FlutterError.ColorUtilsCompanion(((LazyGridMeasuredItem) t2).getCoroutineDebuggingKt())), Integer.valueOf(lazyGridItemPlacementAnimator2.FlutterError.ColorUtilsCompanion(((LazyGridMeasuredItem) t).getCoroutineDebuggingKt())));
                }
            });
        }
        List<LazyGridMeasuredItem> list14 = lazyGridItemPlacementAnimator2.ToggleMessage;
        int size15 = list14.size();
        int iCustomTabsCallbackDefault3 = 0;
        int i88 = -1;
        int i89 = 0;
        for (int i90 = 0; i90 < size15; i90++) {
            LazyGridMeasuredItem lazyGridMeasuredItem9 = list14.get(i90);
            int iColorUtilsCompanion4 = lazyGridSpanLayoutProvider.ColorUtilsCompanion(lazyGridMeasuredItem9.getICustomTabsCallback());
            if (iColorUtilsCompanion4 != -1 && iColorUtilsCompanion4 == i88) {
                iCustomTabsCallbackDefault3 = Math.max(iCustomTabsCallbackDefault3, lazyGridMeasuredItem9.getICustomTabsCallbackDefault());
            } else {
                i89 += iCustomTabsCallbackDefault3;
                iCustomTabsCallbackDefault3 = lazyGridMeasuredItem9.getICustomTabsCallbackDefault();
                i88 = iColorUtilsCompanion4;
            }
            int iCustomTabsCallbackDefault4 = lazyGridMeasuredItem9.getICustomTabsCallbackDefault();
            ItemInfo itemInfoIsEnabledMessageCompanion3 = lazyGridItemPlacementAnimator2.IsEnabledMessage.IsEnabledMessageCompanion(lazyGridMeasuredItem9.getCoroutineDebuggingKt());
            Intrinsics.checkNotNull(itemInfoIsEnabledMessageCompanion3);
            lazyGridMeasuredItem9.IsEnabledMessage((0 - i89) - iCustomTabsCallbackDefault4, itemInfoIsEnabledMessageCompanion3.IsEnabledMessage, i15, i16, -1, -1);
            arrayList4.add(lazyGridMeasuredItem9);
            lazyGridItemPlacementAnimator2.FlutterError(lazyGridMeasuredItem9);
        }
        i14 = i16;
        i13 = i15;
        List<LazyGridMeasuredItem> list15 = lazyGridItemPlacementAnimator2.ColorUtilsCompanion;
        if (list15.size() > 1) {
            CollectionsKt.sortWith(list15, new Comparator() { // from class: androidx.compose.foundation.lazy.grid.LazyGridItemPlacementAnimator$onMeasured$$inlined$sortBy$2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(lazyGridItemPlacementAnimator2.FlutterError.ColorUtilsCompanion(((LazyGridMeasuredItem) t).getCoroutineDebuggingKt())), Integer.valueOf(lazyGridItemPlacementAnimator2.FlutterError.ColorUtilsCompanion(((LazyGridMeasuredItem) t2).getCoroutineDebuggingKt())));
                }
            });
        }
        List<LazyGridMeasuredItem> list16 = lazyGridItemPlacementAnimator2.ColorUtilsCompanion;
        int size16 = list16.size();
        int i91 = -1;
        int iCustomTabsCallbackDefault5 = 0;
        int i92 = 0;
        for (int i93 = 0; i93 < size16; i93++) {
            LazyGridMeasuredItem lazyGridMeasuredItem10 = list16.get(i93);
            int iColorUtilsCompanion5 = lazyGridSpanLayoutProvider.ColorUtilsCompanion(lazyGridMeasuredItem10.getICustomTabsCallback());
            if (iColorUtilsCompanion5 != -1 && iColorUtilsCompanion5 == i91) {
                iCustomTabsCallbackDefault5 = Math.max(iCustomTabsCallbackDefault5, lazyGridMeasuredItem10.getICustomTabsCallbackDefault());
            } else {
                i92 += iCustomTabsCallbackDefault5;
                iCustomTabsCallbackDefault5 = lazyGridMeasuredItem10.getICustomTabsCallbackDefault();
                i91 = iColorUtilsCompanion5;
            }
            ItemInfo itemInfoIsEnabledMessageCompanion4 = lazyGridItemPlacementAnimator2.IsEnabledMessage.IsEnabledMessageCompanion(lazyGridMeasuredItem10.getCoroutineDebuggingKt());
            Intrinsics.checkNotNull(itemInfoIsEnabledMessageCompanion4);
            lazyGridMeasuredItem10.IsEnabledMessage(i69 + i92, itemInfoIsEnabledMessageCompanion4.IsEnabledMessage, i13, i14, -1, -1);
            arrayList4.add(lazyGridMeasuredItem10);
            lazyGridItemPlacementAnimator2.FlutterError(lazyGridMeasuredItem10);
        }
        lazyGridItemPlacementAnimator2.ToggleMessageCompanion.clear();
        lazyGridItemPlacementAnimator2.Messages_gKt.clear();
        lazyGridItemPlacementAnimator2.ToggleMessage.clear();
        lazyGridItemPlacementAnimator2.ColorUtilsCompanion.clear();
        lazyGridItemPlacementAnimator2.ColorUtils.FlutterError();
        int i94 = i12;
        boolean z5 = i94 != i + (-1) || i11 > i2;
        MeasureResult measureResultInvoke = function3.invoke(Integer.valueOf(i13), Integer.valueOf(i14), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridMeasureKt$measureLazyGrid$5
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                FlutterError(placementScope);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x009e  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void FlutterError(androidx.compose.ui.layout.Placeable.PlacementScope r26) {
                /*
                    Method dump skipped, instruction units count: 316
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.LazyGridMeasureKt$measureLazyGrid$5.FlutterError(androidx.compose.ui.layout.Placeable$PlacementScope):void");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
        if (list3.isEmpty() && list4.isEmpty()) {
            arrayList = arrayList4;
        } else {
            ArrayList arrayList5 = new ArrayList(arrayList4.size());
            int size17 = arrayList4.size();
            int i95 = 0;
            while (i95 < size17) {
                Object obj2 = arrayList4.get(i95);
                int iCustomTabsCallback3 = ((LazyGridMeasuredItem) obj2).getICustomTabsCallback();
                int i96 = i53;
                if (i96 <= iCustomTabsCallback3 && iCustomTabsCallback3 <= i94) {
                    arrayList5.add(obj2);
                }
                i95++;
                i53 = i96;
            }
            arrayList = arrayList5;
        }
        return new LazyGridMeasureResult(lazyGridMeasuredLine3, i10, z5, f2, measureResultInvoke, z3, arrayList, i34, i39, i, z2, z ? Orientation.Vertical : Orientation.Horizontal, i4, i5);
    }
}
