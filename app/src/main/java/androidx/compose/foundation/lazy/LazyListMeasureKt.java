package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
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
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0095\u0002\u0010-\u001a\u00020,2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00000\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00002\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00000\u00102\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2/\u0010+\u001a+\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0&¢\u0006\u0002\b)\u0012\u0004\u0012\u00020*0%H\u0000ø\u0001\u0000¢\u0006\u0004\b-\u0010.\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"", "p0", "Landroidx/compose/foundation/lazy/LazyListMeasuredItemProvider;", "p1", "p2", "p3", "p4", "p5", "p6", "p7", "", "p8", "Landroidx/compose/ui/unit/Constraints;", "p9", "", "p10", "", "p11", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "p12", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "p13", "p14", "Landroidx/compose/ui/unit/Density;", "p15", "Landroidx/compose/foundation/lazy/LazyListItemAnimator;", "p16", "p17", "p18", "p19", "p20", "Landroidx/compose/foundation/lazy/LazyListLayoutInfo;", "p21", "Lkotlinx/coroutines/CoroutineScope;", "p22", "Landroidx/compose/foundation/lazy/layout/ObservableScopeInvalidator;", "p23", "Lkotlin/Function3;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/ui/layout/MeasureResult;", "p24", "Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "IsEnabledMessageCompanion", "(ILandroidx/compose/foundation/lazy/LazyListMeasuredItemProvider;IIIIIIFJZLjava/util/List;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;ZLandroidx/compose/ui/unit/Density;Landroidx/compose/foundation/lazy/LazyListItemAnimator;ILjava/util/List;ZZLandroidx/compose/foundation/lazy/LazyListLayoutInfo;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/lazy/LazyListMeasureResult;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyListMeasureKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final LazyListMeasureResult IsEnabledMessageCompanion(int i, LazyListMeasuredItemProvider lazyListMeasuredItemProvider, int i2, int i3, int i4, int i5, int i6, int i7, float f, long j, boolean z, List<Integer> list, Arrangement.Vertical vertical, Arrangement.Horizontal horizontal, boolean z2, Density density, LazyListItemAnimator lazyListItemAnimator, int i8, List<Integer> list2, boolean z3, final boolean z4, LazyListLayoutInfo lazyListLayoutInfo, CoroutineScope coroutineScope, final MutableState<Unit> mutableState, Function3<? super Integer, ? super Integer, ? super Function1<? super Placeable.PlacementScope, Unit>, ? extends MeasureResult> function3) {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        LazyListMeasuredItem lazyListMeasuredItem;
        int i16;
        int i17;
        ArrayList arrayList;
        ArrayList arrayListEmptyList;
        int i18;
        long j2;
        int i19;
        ArrayList arrayList2;
        int i20;
        int i21;
        ArrayList arrayList3;
        LazyListItemInfo lazyListItemInfo;
        float f2;
        LazyListMeasuredItem lazyListMeasuredItem2;
        Object obj;
        int iCustomTabsCallbackDefault;
        Object obj2;
        int wakelockPlusApi;
        int iMin;
        LazyListMeasuredItem lazyListMeasuredItem3;
        Object obj3;
        int i22;
        int i23;
        if (i3 < 0) {
            throw new IllegalArgumentException("invalid beforeContentPadding".toString());
        }
        if (i4 < 0) {
            throw new IllegalArgumentException("invalid afterContentPadding".toString());
        }
        if (i <= 0) {
            int iWakelockPlusApi = Constraints.WakelockPlusApi(j);
            int iToggleMessage = Constraints.ToggleMessage(j);
            lazyListItemAnimator.IsEnabledMessageCompanion(0, iWakelockPlusApi, iToggleMessage, new ArrayList(), lazyListMeasuredItemProvider, z, z4, z3, coroutineScope);
            return new LazyListMeasureResult(null, 0, false, 0.0f, function3.invoke(Integer.valueOf(iWakelockPlusApi), Integer.valueOf(iToggleMessage), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$3
                public final void IsEnabledMessageCompanion(Placeable.PlacementScope placementScope) {
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                    IsEnabledMessageCompanion(placementScope);
                    return Unit.INSTANCE;
                }
            }), 0.0f, false, CollectionsKt.emptyList(), -i3, i2 + i4, 0, z2, z ? Orientation.Vertical : Orientation.Horizontal, i4, i5);
        }
        int i24 = i6;
        if (i24 >= i) {
            i24 = i - 1;
            i9 = 0;
        } else {
            i9 = i7;
        }
        int iRoundToInt = MathKt.roundToInt(f);
        int i25 = i9 - iRoundToInt;
        if (i24 == 0 && i25 < 0) {
            iRoundToInt += i25;
            i25 = 0;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        int i26 = -i3;
        int i27 = (i5 < 0 ? i5 : 0) + i26;
        int iCustomTabsCallbackDefault2 = i25 + i27;
        int iMax = 0;
        while (iCustomTabsCallbackDefault2 < 0 && i24 > 0) {
            int i28 = i24 - 1;
            LazyListMeasuredItem lazyListMeasuredItemFlutterError = lazyListMeasuredItemProvider.FlutterError(i28);
            arrayDeque.add(0, lazyListMeasuredItemFlutterError);
            iMax = Math.max(iMax, lazyListMeasuredItemFlutterError.getColorUtils());
            iCustomTabsCallbackDefault2 += lazyListMeasuredItemFlutterError.getICustomTabsCallbackDefault();
            i24 = i28;
        }
        if (iCustomTabsCallbackDefault2 < i27) {
            iRoundToInt += iCustomTabsCallbackDefault2;
            iCustomTabsCallbackDefault2 = i27;
        }
        int i29 = iCustomTabsCallbackDefault2 - i27;
        int i30 = i2 + i4;
        int i31 = i24;
        int i32 = iMax;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i30, 0);
        int iCustomTabsCallbackDefault3 = -i29;
        int i33 = i31;
        int iCustomTabsCallbackDefault4 = i29;
        int i34 = 0;
        boolean z5 = false;
        while (i34 < arrayDeque.size()) {
            if (iCustomTabsCallbackDefault3 >= iCoerceAtLeast) {
                arrayDeque.remove(i34);
                z5 = true;
            } else {
                i33++;
                iCustomTabsCallbackDefault3 += ((LazyListMeasuredItem) arrayDeque.get(i34)).getICustomTabsCallbackDefault();
                i34++;
            }
        }
        int iMax2 = i32;
        int i35 = i33;
        while (i35 < i && (iCustomTabsCallbackDefault3 < iCoerceAtLeast || iCustomTabsCallbackDefault3 <= 0 || arrayDeque.isEmpty())) {
            int i36 = iCoerceAtLeast;
            LazyListMeasuredItem lazyListMeasuredItemFlutterError2 = lazyListMeasuredItemProvider.FlutterError(i35);
            int iCustomTabsCallbackDefault5 = iCustomTabsCallbackDefault3 + lazyListMeasuredItemFlutterError2.getICustomTabsCallbackDefault();
            if (iCustomTabsCallbackDefault5 <= i27) {
                i22 = iCustomTabsCallbackDefault5;
                if (i35 != i - 1) {
                    i23 = i35 + 1;
                    iCustomTabsCallbackDefault4 -= lazyListMeasuredItemFlutterError2.getICustomTabsCallbackDefault();
                    z5 = true;
                }
                i35++;
                iCoerceAtLeast = i36;
                i31 = i23;
                iCustomTabsCallbackDefault3 = i22;
            } else {
                i22 = iCustomTabsCallbackDefault5;
            }
            int iMax3 = Math.max(iMax2, lazyListMeasuredItemFlutterError2.getColorUtils());
            arrayDeque.add(lazyListMeasuredItemFlutterError2);
            iMax2 = iMax3;
            i23 = i31;
            i35++;
            iCoerceAtLeast = i36;
            i31 = i23;
            iCustomTabsCallbackDefault3 = i22;
        }
        if (iCustomTabsCallbackDefault3 < i2) {
            int i37 = i2 - iCustomTabsCallbackDefault3;
            int i38 = iCustomTabsCallbackDefault3 + i37;
            int i39 = i31;
            i10 = i35;
            int iCustomTabsCallbackDefault6 = iCustomTabsCallbackDefault4 - i37;
            while (iCustomTabsCallbackDefault6 < i3 && i39 > 0) {
                int i40 = i39 - 1;
                LazyListMeasuredItem lazyListMeasuredItemFlutterError3 = lazyListMeasuredItemProvider.FlutterError(i40);
                arrayDeque.add(0, lazyListMeasuredItemFlutterError3);
                iMax2 = Math.max(iMax2, lazyListMeasuredItemFlutterError3.getColorUtils());
                iCustomTabsCallbackDefault6 += lazyListMeasuredItemFlutterError3.getICustomTabsCallbackDefault();
                i39 = i40;
            }
            i12 = i37 + iRoundToInt;
            if (iCustomTabsCallbackDefault6 < 0) {
                i12 += iCustomTabsCallbackDefault6;
                int i41 = i38 + iCustomTabsCallbackDefault6;
                i11 = i39;
                i13 = iMax2;
                i14 = i41;
                i15 = 0;
            } else {
                i13 = iMax2;
                i14 = i38;
                i15 = iCustomTabsCallbackDefault6;
                i11 = i39;
            }
        } else {
            i10 = i35;
            i11 = i31;
            i12 = iRoundToInt;
            i13 = iMax2;
            i14 = iCustomTabsCallbackDefault3;
            i15 = iCustomTabsCallbackDefault4;
        }
        int i42 = i13;
        float f3 = (MathKt.getSign(MathKt.roundToInt(f)) != MathKt.getSign(i12) || Math.abs(MathKt.roundToInt(f)) < Math.abs(i12)) ? f : i12;
        float f4 = f - f3;
        float f5 = (!z4 || i12 <= iRoundToInt || f4 > 0.0f) ? 0.0f : (i12 - iRoundToInt) + f4;
        if (i15 < 0) {
            throw new IllegalArgumentException("negative currentFirstItemScrollOffset".toString());
        }
        int i43 = -i15;
        LazyListMeasuredItem lazyListMeasuredItem4 = (LazyListMeasuredItem) arrayDeque.first();
        if (i3 > 0 || i5 < 0) {
            int size = arrayDeque.size();
            LazyListMeasuredItem lazyListMeasuredItem5 = lazyListMeasuredItem4;
            int i44 = 0;
            while (i44 < size) {
                int i45 = size;
                int iCustomTabsCallbackDefault7 = ((LazyListMeasuredItem) arrayDeque.get(i44)).getICustomTabsCallbackDefault();
                if (i15 == 0 || iCustomTabsCallbackDefault7 > i15 || i44 == CollectionsKt.getLastIndex(arrayDeque)) {
                    break;
                }
                i15 -= iCustomTabsCallbackDefault7;
                i44++;
                lazyListMeasuredItem5 = (LazyListMeasuredItem) arrayDeque.get(i44);
                size = i45;
            }
            lazyListMeasuredItem = lazyListMeasuredItem5;
            i16 = i15;
        } else {
            i16 = i15;
            lazyListMeasuredItem = lazyListMeasuredItem4;
        }
        int iMax4 = Math.max(0, i11 - i8);
        int i46 = i11 - 1;
        ArrayList arrayListEmptyList2 = null;
        if (iMax4 <= i46) {
            while (true) {
                if (arrayListEmptyList2 == null) {
                    arrayListEmptyList2 = new ArrayList();
                }
                arrayListEmptyList2.add(lazyListMeasuredItemProvider.FlutterError(i46));
                if (i46 == iMax4) {
                    break;
                }
                i46--;
            }
        }
        int size2 = list2.size() - 1;
        if (size2 >= 0) {
            while (true) {
                int i47 = size2 - 1;
                int iIntValue = list2.get(size2).intValue();
                if (iIntValue < iMax4) {
                    if (arrayListEmptyList2 == null) {
                        arrayListEmptyList2 = new ArrayList();
                    }
                    arrayListEmptyList2.add(lazyListMeasuredItemProvider.FlutterError(iIntValue));
                }
                if (i47 < 0) {
                    break;
                }
                size2 = i47;
            }
        }
        if (arrayListEmptyList2 == null) {
            arrayListEmptyList2 = CollectionsKt.emptyList();
        }
        int iMax5 = i42;
        int i48 = 0;
        for (int size3 = arrayListEmptyList2.size(); i48 < size3; size3 = size3) {
            iMax5 = Math.max(iMax5, ((LazyListMeasuredItem) arrayListEmptyList2.get(i48)).getColorUtils());
            i48++;
        }
        ArrayDeque arrayDeque2 = arrayDeque;
        int i49 = iMax5;
        int i50 = i - 1;
        int iMin2 = Math.min(((LazyListMeasuredItem) CollectionsKt.last((List) arrayDeque2)).getWakelockPlusApi() + i8, i50);
        int wakelockPlusApi2 = ((LazyListMeasuredItem) CollectionsKt.last((List) arrayDeque2)).getWakelockPlusApi() + 1;
        if (wakelockPlusApi2 <= iMin2) {
            ArrayList arrayList4 = null;
            while (true) {
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                }
                i17 = i14;
                arrayList = arrayList4;
                arrayList.add(lazyListMeasuredItemProvider.FlutterError(wakelockPlusApi2));
                if (wakelockPlusApi2 == iMin2) {
                    break;
                }
                wakelockPlusApi2++;
                arrayList4 = arrayList;
                i14 = i17;
            }
        } else {
            i17 = i14;
            arrayList = null;
        }
        if (z4 && lazyListLayoutInfo != null && (!lazyListLayoutInfo.ToggleMessage().isEmpty())) {
            List<LazyListItemInfo> listToggleMessage = lazyListLayoutInfo.ToggleMessage();
            int size4 = listToggleMessage.size() - 1;
            while (size4 >= 0) {
                arrayList3 = arrayList;
                if (listToggleMessage.get(size4).getWakelockPlusApi() > iMin2 && (size4 == 0 || listToggleMessage.get(size4 - 1).getWakelockPlusApi() <= iMin2)) {
                    lazyListItemInfo = listToggleMessage.get(size4);
                    break;
                }
                size4--;
                arrayList = arrayList3;
            }
            arrayList3 = arrayList;
            lazyListItemInfo = null;
            LazyListItemInfo lazyListItemInfo2 = (LazyListItemInfo) CollectionsKt.last((List) lazyListLayoutInfo.ToggleMessage());
            if (lazyListItemInfo != null && (wakelockPlusApi = lazyListItemInfo.getWakelockPlusApi()) <= (iMin = Math.min(lazyListItemInfo2.getWakelockPlusApi(), i50))) {
                arrayListEmptyList = arrayList3;
                while (true) {
                    if (arrayListEmptyList != null) {
                        int size5 = arrayListEmptyList.size();
                        int i51 = 0;
                        while (true) {
                            if (i51 >= size5) {
                                obj3 = null;
                                break;
                            }
                            Object obj4 = arrayListEmptyList.get(i51);
                            if (((LazyListMeasuredItem) obj4).getWakelockPlusApi() == wakelockPlusApi) {
                                obj3 = obj4;
                                break;
                            }
                            i51++;
                        }
                        lazyListMeasuredItem3 = (LazyListMeasuredItem) obj3;
                    } else {
                        lazyListMeasuredItem3 = null;
                    }
                    if (lazyListMeasuredItem3 == null) {
                        if (arrayListEmptyList == null) {
                            arrayListEmptyList = new ArrayList();
                        }
                        arrayListEmptyList.add(lazyListMeasuredItemProvider.FlutterError(wakelockPlusApi));
                    }
                    if (wakelockPlusApi == iMin) {
                        break;
                    }
                    wakelockPlusApi++;
                }
            } else {
                arrayListEmptyList = arrayList3;
            }
            float artificialStackFrames = ((lazyListLayoutInfo.getArtificialStackFrames() - lazyListItemInfo2.getWakelockPlusApiCompanioncodec2()) - lazyListItemInfo2.getCoroutineDebuggingKt()) - f3;
            if (artificialStackFrames > 0.0f) {
                int wakelockPlusApi3 = lazyListItemInfo2.getWakelockPlusApi() + 1;
                int i52 = 0;
                while (wakelockPlusApi3 < i && i52 < artificialStackFrames) {
                    if (wakelockPlusApi3 <= iMin2) {
                        int size6 = arrayDeque2.size();
                        int i53 = 0;
                        while (true) {
                            if (i53 >= size6) {
                                f2 = artificialStackFrames;
                                obj2 = null;
                                break;
                            }
                            obj2 = arrayDeque2.get(i53);
                            f2 = artificialStackFrames;
                            if (((LazyListMeasuredItem) obj2).getWakelockPlusApi() == wakelockPlusApi3) {
                                break;
                            }
                            i53++;
                            artificialStackFrames = f2;
                        }
                        lazyListMeasuredItem2 = (LazyListMeasuredItem) obj2;
                    } else {
                        f2 = artificialStackFrames;
                        if (arrayListEmptyList != null) {
                            int size7 = arrayListEmptyList.size();
                            int i54 = 0;
                            while (true) {
                                if (i54 >= size7) {
                                    obj = null;
                                    break;
                                }
                                obj = arrayListEmptyList.get(i54);
                                if (((LazyListMeasuredItem) obj).getWakelockPlusApi() == wakelockPlusApi3) {
                                    break;
                                }
                                i54++;
                            }
                            lazyListMeasuredItem2 = (LazyListMeasuredItem) obj;
                        } else {
                            lazyListMeasuredItem2 = null;
                        }
                    }
                    if (lazyListMeasuredItem2 != null) {
                        wakelockPlusApi3++;
                        iCustomTabsCallbackDefault = lazyListMeasuredItem2.getICustomTabsCallbackDefault();
                    } else {
                        if (arrayListEmptyList == null) {
                            arrayListEmptyList = new ArrayList();
                        }
                        arrayListEmptyList.add(lazyListMeasuredItemProvider.FlutterError(wakelockPlusApi3));
                        wakelockPlusApi3++;
                        iCustomTabsCallbackDefault = ((LazyListMeasuredItem) CollectionsKt.last(arrayListEmptyList)).getICustomTabsCallbackDefault();
                    }
                    i52 += iCustomTabsCallbackDefault;
                    artificialStackFrames = f2;
                }
            }
        } else {
            arrayListEmptyList = arrayList;
        }
        if (arrayListEmptyList != null && ((LazyListMeasuredItem) CollectionsKt.last(arrayListEmptyList)).getWakelockPlusApi() > iMin2) {
            iMin2 = ((LazyListMeasuredItem) CollectionsKt.last(arrayListEmptyList)).getWakelockPlusApi();
        }
        int size8 = list2.size();
        for (int i55 = 0; i55 < size8; i55++) {
            int iIntValue2 = list2.get(i55).intValue();
            if (iIntValue2 > iMin2) {
                if (arrayListEmptyList == null) {
                    arrayListEmptyList = new ArrayList();
                }
                arrayListEmptyList.add(lazyListMeasuredItemProvider.FlutterError(iIntValue2));
            }
        }
        if (arrayListEmptyList == null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        }
        int size9 = arrayListEmptyList.size();
        int iMax6 = i49;
        for (int i56 = 0; i56 < size9; i56++) {
            iMax6 = Math.max(iMax6, ((LazyListMeasuredItem) arrayListEmptyList.get(i56)).getColorUtils());
        }
        boolean z6 = Intrinsics.areEqual(lazyListMeasuredItem, arrayDeque.first()) && arrayListEmptyList2.isEmpty() && arrayListEmptyList.isEmpty();
        if (z) {
            j2 = j;
            i18 = iMax6;
        } else {
            i18 = i17;
            j2 = j;
        }
        int iColorUtilsCompanion = ConstraintsKt.ColorUtilsCompanion(j2, i18);
        if (z) {
            iMax6 = i17;
        }
        int iColorUtils = ConstraintsKt.ColorUtils(j2, iMax6);
        int i57 = z ? iColorUtils : iColorUtilsCompanion;
        int i58 = i17;
        boolean z7 = i58 < Math.min(i57, i2);
        if (z7 && i43 != 0) {
            throw new IllegalStateException("non-zero itemsScrollOffset".toString());
        }
        ArrayList arrayList5 = new ArrayList(arrayDeque2.size() + arrayListEmptyList2.size() + arrayListEmptyList.size());
        if (z7) {
            if (!arrayListEmptyList2.isEmpty() || !arrayListEmptyList.isEmpty()) {
                throw new IllegalArgumentException("no extra items".toString());
            }
            int size10 = arrayDeque2.size();
            int[] iArr = new int[size10];
            for (int i59 = 0; i59 < size10; i59++) {
                iArr[i59] = ((LazyListMeasuredItem) arrayDeque2.get(z2 ? (size10 - i59) - 1 : i59)).getCoroutineDebuggingKt();
            }
            int[] iArr2 = new int[size10];
            int i60 = 0;
            while (true) {
                i19 = 0;
                if (i60 >= size10) {
                    break;
                }
                iArr2[i60] = 0;
                i60++;
            }
            if (z) {
                if (vertical == null) {
                    throw new IllegalArgumentException("null verticalArrangement when isVertical == true".toString());
                }
                vertical.IsEnabledMessageCompanion(density, i57, iArr, iArr2);
            } else {
                if (horizontal == null) {
                    throw new IllegalArgumentException("null horizontalArrangement when isVertical == false".toString());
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
                    int coroutineDebuggingKt = iArr2[first];
                    if (z2) {
                        i20 = size10;
                        i21 = (size10 - first) - 1;
                    } else {
                        i20 = size10;
                        i21 = first;
                    }
                    LazyListMeasuredItem lazyListMeasuredItem6 = (LazyListMeasuredItem) arrayDeque2.get(i21);
                    if (z2) {
                        coroutineDebuggingKt = (i57 - coroutineDebuggingKt) - lazyListMeasuredItem6.getCoroutineDebuggingKt();
                    }
                    int i61 = i57;
                    lazyListMeasuredItem6.IsEnabledMessage(coroutineDebuggingKt, iColorUtilsCompanion, iColorUtils);
                    arrayList5.add(lazyListMeasuredItem6);
                    if (first == last) {
                        break;
                    }
                    first += step;
                    size10 = i20;
                    i57 = i61;
                }
            }
        } else {
            i19 = 0;
            int size11 = arrayListEmptyList2.size();
            int iCustomTabsCallbackDefault8 = i43;
            for (int i62 = 0; i62 < size11; i62++) {
                LazyListMeasuredItem lazyListMeasuredItem7 = (LazyListMeasuredItem) arrayListEmptyList2.get(i62);
                iCustomTabsCallbackDefault8 -= lazyListMeasuredItem7.getICustomTabsCallbackDefault();
                lazyListMeasuredItem7.IsEnabledMessage(iCustomTabsCallbackDefault8, iColorUtilsCompanion, iColorUtils);
                arrayList5.add(lazyListMeasuredItem7);
            }
            int size12 = arrayDeque2.size();
            int iCustomTabsCallbackDefault9 = i43;
            for (int i63 = 0; i63 < size12; i63++) {
                LazyListMeasuredItem lazyListMeasuredItem8 = (LazyListMeasuredItem) arrayDeque2.get(i63);
                lazyListMeasuredItem8.IsEnabledMessage(iCustomTabsCallbackDefault9, iColorUtilsCompanion, iColorUtils);
                arrayList5.add(lazyListMeasuredItem8);
                iCustomTabsCallbackDefault9 += lazyListMeasuredItem8.getICustomTabsCallbackDefault();
            }
            int size13 = arrayListEmptyList.size();
            for (int i64 = 0; i64 < size13; i64++) {
                LazyListMeasuredItem lazyListMeasuredItem9 = (LazyListMeasuredItem) arrayListEmptyList.get(i64);
                lazyListMeasuredItem9.IsEnabledMessage(iCustomTabsCallbackDefault9, iColorUtilsCompanion, iColorUtils);
                arrayList5.add(lazyListMeasuredItem9);
                iCustomTabsCallbackDefault9 += lazyListMeasuredItem9.getICustomTabsCallbackDefault();
            }
        }
        final ArrayList arrayList6 = arrayList5;
        LazyListMeasuredItem lazyListMeasuredItem10 = lazyListMeasuredItem;
        int i65 = i10;
        boolean z8 = z6;
        float f6 = f3;
        lazyListItemAnimator.IsEnabledMessageCompanion((int) f3, iColorUtilsCompanion, iColorUtils, arrayList6, lazyListMeasuredItemProvider, z, z4, z3, coroutineScope);
        final LazyListMeasuredItem lazyListMeasuredItemIsEnabledMessage = list.isEmpty() ^ true ? LazyListHeadersKt.IsEnabledMessage(arrayList6, lazyListMeasuredItemProvider, list, i3, iColorUtilsCompanion, iColorUtils) : null;
        boolean z9 = (i65 < i || i58 > i2) ? 1 : i19;
        MeasureResult measureResultInvoke = function3.invoke(Integer.valueOf(iColorUtilsCompanion), Integer.valueOf(iColorUtils), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.LazyListMeasureKt$measureLazyList$7
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                ColorUtilsCompanion(placementScope);
                return Unit.INSTANCE;
            }

            public final void ColorUtilsCompanion(Placeable.PlacementScope placementScope) {
                List<LazyListMeasuredItem> list3 = arrayList6;
                LazyListMeasuredItem lazyListMeasuredItem11 = lazyListMeasuredItemIsEnabledMessage;
                boolean z10 = z4;
                int size14 = list3.size();
                for (int i66 = 0; i66 < size14; i66++) {
                    LazyListMeasuredItem lazyListMeasuredItem12 = list3.get(i66);
                    if (lazyListMeasuredItem12 != lazyListMeasuredItem11) {
                        lazyListMeasuredItem12.ColorUtilsCompanion(placementScope, z10);
                    }
                }
                LazyListMeasuredItem lazyListMeasuredItem13 = lazyListMeasuredItemIsEnabledMessage;
                if (lazyListMeasuredItem13 != null) {
                    lazyListMeasuredItem13.ColorUtilsCompanion(placementScope, z4);
                }
                ObservableScopeInvalidator.FlutterError(mutableState);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
        if (z8) {
            arrayList2 = arrayList6;
        } else {
            ArrayList arrayList7 = new ArrayList(arrayList6.size());
            int size14 = arrayList6.size();
            for (int i66 = i19; i66 < size14; i66++) {
                LazyListMeasuredItem lazyListMeasuredItem11 = arrayList6.get(i66);
                LazyListMeasuredItem lazyListMeasuredItem12 = lazyListMeasuredItem11;
                if ((lazyListMeasuredItem12.getWakelockPlusApi() >= ((LazyListMeasuredItem) arrayDeque.first()).getWakelockPlusApi() && lazyListMeasuredItem12.getWakelockPlusApi() <= ((LazyListMeasuredItem) arrayDeque.last()).getWakelockPlusApi()) || lazyListMeasuredItem12 == lazyListMeasuredItemIsEnabledMessage) {
                    arrayList7.add(lazyListMeasuredItem11);
                }
            }
            arrayList2 = arrayList7;
        }
        return new LazyListMeasureResult(lazyListMeasuredItem10, i16, z9, f6, measureResultInvoke, f5, z5, arrayList2, i26, i30, i, z2, z ? Orientation.Vertical : Orientation.Horizontal, i4, i5);
    }
}
