package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.IntrinsicMeasurable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\"\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u00008AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u001a\u0010\u0002\u001a\u00020\u0005*\u0004\u0018\u00010\u00008AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\"\u001a\u0010\b\u001a\u00020\u0005*\u0004\u0018\u00010\u00008AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0007\"\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u0000*\u00020\t8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\n\"\u001a\u0010\u0006\u001a\u00020\f*\u0004\u0018\u00010\u00008AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\r"}, d2 = {"Landroidx/compose/foundation/layout/RowColumnParentData;", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "IsEnabledMessageCompanion", "(Landroidx/compose/foundation/layout/RowColumnParentData;)Landroidx/compose/foundation/layout/CrossAxisAlignment;", "ColorUtilsCompanion", "", "ColorUtils", "(Landroidx/compose/foundation/layout/RowColumnParentData;)Z", "FlutterError", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "(Landroidx/compose/ui/layout/IntrinsicMeasurable;)Landroidx/compose/foundation/layout/RowColumnParentData;", "IsEnabledMessage", "", "(Landroidx/compose/foundation/layout/RowColumnParentData;)F"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RowColumnImplKt {
    public static final RowColumnParentData ColorUtils(IntrinsicMeasurable intrinsicMeasurable) {
        Object iCustomTabsServiceDefault = intrinsicMeasurable.getICustomTabsServiceDefault();
        if (iCustomTabsServiceDefault instanceof RowColumnParentData) {
            return (RowColumnParentData) iCustomTabsServiceDefault;
        }
        return null;
    }

    public static final /* synthetic */ Function3 ColorUtilsCompanion(LayoutOrientation layoutOrientation) {
        if (layoutOrientation == LayoutOrientation.Horizontal) {
            IntrinsicMeasureBlocks intrinsicMeasureBlocks = IntrinsicMeasureBlocks.INSTANCE;
            return IntrinsicMeasureBlocks.ColorUtilsCompanion();
        }
        IntrinsicMeasureBlocks intrinsicMeasureBlocks2 = IntrinsicMeasureBlocks.INSTANCE;
        return IntrinsicMeasureBlocks.IsEnabledMessageCompanion();
    }

    public static final /* synthetic */ Function3 ColorUtils(LayoutOrientation layoutOrientation) {
        if (layoutOrientation == LayoutOrientation.Horizontal) {
            IntrinsicMeasureBlocks intrinsicMeasureBlocks = IntrinsicMeasureBlocks.INSTANCE;
            return IntrinsicMeasureBlocks.IsEnabledMessage();
        }
        IntrinsicMeasureBlocks intrinsicMeasureBlocks2 = IntrinsicMeasureBlocks.INSTANCE;
        return IntrinsicMeasureBlocks.Messages_gKt();
    }

    public static final /* synthetic */ Function3 IsEnabledMessageCompanion(LayoutOrientation layoutOrientation) {
        if (layoutOrientation == LayoutOrientation.Horizontal) {
            IntrinsicMeasureBlocks intrinsicMeasureBlocks = IntrinsicMeasureBlocks.INSTANCE;
            return IntrinsicMeasureBlocks.ColorUtils();
        }
        IntrinsicMeasureBlocks intrinsicMeasureBlocks2 = IntrinsicMeasureBlocks.INSTANCE;
        return IntrinsicMeasureBlocks.ToggleMessageCompanion();
    }

    public static final /* synthetic */ Function3 IsEnabledMessage(LayoutOrientation layoutOrientation) {
        if (layoutOrientation == LayoutOrientation.Horizontal) {
            IntrinsicMeasureBlocks intrinsicMeasureBlocks = IntrinsicMeasureBlocks.INSTANCE;
            return IntrinsicMeasureBlocks.FlutterError();
        }
        IntrinsicMeasureBlocks intrinsicMeasureBlocks2 = IntrinsicMeasureBlocks.INSTANCE;
        return IntrinsicMeasureBlocks.WakelockPlusApi();
    }

    public static final /* synthetic */ int FlutterError(List list, Function2 function2, Function2 function22, int i, int i2, LayoutOrientation layoutOrientation, LayoutOrientation layoutOrientation2) {
        int iRoundToInt;
        int i3 = 0;
        if (layoutOrientation == layoutOrientation2) {
            if (list.isEmpty()) {
                return 0;
            }
            int size = list.size();
            int iMax = 0;
            int i4 = 0;
            float f = 0.0f;
            while (i3 < size) {
                IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) list.get(i3);
                Object iCustomTabsServiceDefault = intrinsicMeasurable.getICustomTabsServiceDefault();
                RowColumnParentData rowColumnParentData = iCustomTabsServiceDefault instanceof RowColumnParentData ? (RowColumnParentData) iCustomTabsServiceDefault : null;
                float f2 = rowColumnParentData != null ? rowColumnParentData.FlutterError : 0.0f;
                int iIntValue = ((Number) function2.invoke(intrinsicMeasurable, Integer.valueOf(i))).intValue();
                if (f2 == 0.0f) {
                    i4 += iIntValue;
                } else if (f2 > 0.0f) {
                    f += f2;
                    iMax = Math.max(iMax, MathKt.roundToInt(iIntValue / f2));
                }
                i3++;
            }
            return MathKt.roundToInt(iMax * f) + i4 + ((list.size() - 1) * i2);
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * i2, i);
        int size2 = list.size();
        int iMax2 = 0;
        float f3 = 0.0f;
        for (int i5 = 0; i5 < size2; i5++) {
            IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) list.get(i5);
            Object iCustomTabsServiceDefault2 = intrinsicMeasurable2.getICustomTabsServiceDefault();
            RowColumnParentData rowColumnParentData2 = iCustomTabsServiceDefault2 instanceof RowColumnParentData ? (RowColumnParentData) iCustomTabsServiceDefault2 : null;
            float f4 = rowColumnParentData2 != null ? rowColumnParentData2.FlutterError : 0.0f;
            if (f4 == 0.0f) {
                int iMin2 = Math.min(((Number) function22.invoke(intrinsicMeasurable2, Integer.MAX_VALUE)).intValue(), i - iMin);
                iMin += iMin2;
                iMax2 = Math.max(iMax2, ((Number) function2.invoke(intrinsicMeasurable2, Integer.valueOf(iMin2))).intValue());
            } else if (f4 > 0.0f) {
                f3 += f4;
            }
        }
        if (f3 == 0.0f) {
            iRoundToInt = 0;
        } else {
            iRoundToInt = i == Integer.MAX_VALUE ? Integer.MAX_VALUE : MathKt.roundToInt(Math.max(i - iMin, 0) / f3);
        }
        int size3 = list.size();
        while (i3 < size3) {
            IntrinsicMeasurable intrinsicMeasurable3 = (IntrinsicMeasurable) list.get(i3);
            Object iCustomTabsServiceDefault3 = intrinsicMeasurable3.getICustomTabsServiceDefault();
            RowColumnParentData rowColumnParentData3 = iCustomTabsServiceDefault3 instanceof RowColumnParentData ? (RowColumnParentData) iCustomTabsServiceDefault3 : null;
            float f5 = rowColumnParentData3 != null ? rowColumnParentData3.FlutterError : 0.0f;
            if (f5 > 0.0f) {
                iMax2 = Math.max(iMax2, ((Number) function2.invoke(intrinsicMeasurable3, Integer.valueOf(iRoundToInt != Integer.MAX_VALUE ? MathKt.roundToInt(iRoundToInt * f5) : Integer.MAX_VALUE))).intValue());
            }
            i3++;
        }
        return iMax2;
    }

    public static final CrossAxisAlignment IsEnabledMessageCompanion(RowColumnParentData rowColumnParentData) {
        if (rowColumnParentData != null) {
            return rowColumnParentData.ColorUtils;
        }
        return null;
    }

    public static final boolean ColorUtils(RowColumnParentData rowColumnParentData) {
        if (rowColumnParentData != null) {
            return rowColumnParentData.IsEnabledMessage;
        }
        return true;
    }

    public static final float IsEnabledMessage(RowColumnParentData rowColumnParentData) {
        if (rowColumnParentData != null) {
            return rowColumnParentData.FlutterError;
        }
        return 0.0f;
    }

    public static final boolean FlutterError(RowColumnParentData rowColumnParentData) {
        CrossAxisAlignment crossAxisAlignment = rowColumnParentData != null ? rowColumnParentData.ColorUtils : null;
        if (crossAxisAlignment != null) {
            return crossAxisAlignment.FlutterError();
        }
        return false;
    }
}
