package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.unit.IntSize;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\"\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a*\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\t\u001a1\u0010\u0010\u001a\u00020\u000f2\u0018\u0010\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a%\u0010\u0012\u001a\u0004\u0018\u00010\r2\b\u0010\u0001\u001a\u0004\u0018\u00010\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001e\u0010\u0005\u001a\u00020\u0014*\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u0004H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0015\u001a\u0013\u0010\u0016\u001a\u00020\u000f*\u00020\u000eH\u0000¢\u0006\u0004\b\u0016\u0010\u0017\"\u0014\u0010\u0005\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/text/selection/SelectionManager;", "p0", "Landroidx/compose/ui/unit/IntSize;", "p1", "Landroidx/compose/ui/geometry/Offset;", "ColorUtils", "(Landroidx/compose/foundation/text/selection/SelectionManager;J)J", "Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;", "p2", "(Landroidx/compose/foundation/text/selection/SelectionManager;JLandroidx/compose/foundation/text/selection/Selection$AnchorInfo;)J", "", "Lkotlin/Pair;", "Landroidx/compose/foundation/text/selection/Selectable;", "Landroidx/compose/foundation/text/selection/Selection;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/geometry/Rect;", "IsEnabledMessageCompanion", "(Ljava/util/List;Landroidx/compose/ui/layout/LayoutCoordinates;)Landroidx/compose/ui/geometry/Rect;", "IsEnabledMessage", "(Landroidx/compose/foundation/text/selection/Selection;Landroidx/compose/foundation/text/selection/Selection;)Landroidx/compose/foundation/text/selection/Selection;", "", "(Landroidx/compose/ui/geometry/Rect;J)Z", "ColorUtilsCompanion", "(Landroidx/compose/ui/layout/LayoutCoordinates;)Landroidx/compose/ui/geometry/Rect;", "FlutterError", "Landroidx/compose/ui/geometry/Rect;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SelectionManagerKt {
    private static final Rect FlutterError = new Rect(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    public static final Selection IsEnabledMessage(Selection selection, Selection selection2) {
        if (selection == null) {
            return selection2;
        }
        if (selection2 != null) {
            boolean z = selection.IsEnabledMessageCompanion;
            if (z || selection2.IsEnabledMessageCompanion) {
                selection = new Selection(selection2.IsEnabledMessageCompanion ? selection2.FlutterError : selection2.ColorUtilsCompanion, z ? selection.ColorUtilsCompanion : selection.FlutterError, true);
            } else {
                selection = Selection.FlutterError(selection, null, selection2.ColorUtilsCompanion, false, 5);
            }
        }
        return selection == null ? selection2 : selection;
    }

    public static final Rect IsEnabledMessageCompanion(List<? extends Pair<? extends Selectable, Selection>> list, LayoutCoordinates layoutCoordinates) {
        int i;
        LayoutCoordinates layoutCoordinatesColorUtilsCompanion;
        if (list.isEmpty()) {
            return FlutterError;
        }
        Rect rect = FlutterError;
        float fMin = rect.ColorUtils;
        float fMin2 = rect.FlutterError;
        float fMax = rect.IsEnabledMessageCompanion;
        float fMax2 = rect.IsEnabledMessage;
        int size = list.size();
        int i2 = 0;
        while (i2 < size) {
            Pair<? extends Selectable, Selection> pair = list.get(i2);
            Selectable selectableComponent1 = pair.component1();
            Selection selectionComponent2 = pair.component2();
            int colorUtilsCompanion = selectionComponent2.getFlutterError().getColorUtilsCompanion();
            int colorUtilsCompanion2 = selectionComponent2.getColorUtilsCompanion().getColorUtilsCompanion();
            if (colorUtilsCompanion == colorUtilsCompanion2 || (layoutCoordinatesColorUtilsCompanion = selectableComponent1.ColorUtilsCompanion()) == null) {
                i = size;
            } else {
                int iMin = Math.min(colorUtilsCompanion, colorUtilsCompanion2);
                int iMax = Math.max(colorUtilsCompanion, colorUtilsCompanion2) - 1;
                int[] iArr = iMin == iMax ? new int[]{iMin} : new int[]{iMin, iMax};
                Rect rect2 = FlutterError;
                float fMin3 = rect2.ColorUtils;
                float fMin4 = rect2.FlutterError;
                float fMax3 = rect2.IsEnabledMessageCompanion;
                float fMax4 = rect2.IsEnabledMessage;
                int length = iArr.length;
                i = size;
                int i3 = 0;
                while (i3 < length) {
                    int i4 = length;
                    Rect rectIsEnabledMessage = selectableComponent1.IsEnabledMessage(iArr[i3]);
                    fMin3 = Math.min(fMin3, rectIsEnabledMessage.getColorUtils());
                    fMin4 = Math.min(fMin4, rectIsEnabledMessage.getFlutterError());
                    fMax3 = Math.max(fMax3, rectIsEnabledMessage.getIsEnabledMessageCompanion());
                    fMax4 = Math.max(fMax4, rectIsEnabledMessage.getIsEnabledMessage());
                    i3++;
                    length = i4;
                }
                long jColorUtils = OffsetKt.ColorUtils(fMin3, fMin4);
                long jColorUtils2 = OffsetKt.ColorUtils(fMax3, fMax4);
                long jIsEnabledMessage = layoutCoordinates.IsEnabledMessage(layoutCoordinatesColorUtilsCompanion, jColorUtils);
                long jIsEnabledMessage2 = layoutCoordinates.IsEnabledMessage(layoutCoordinatesColorUtilsCompanion, jColorUtils2);
                fMin = Math.min(fMin, Offset.ToggleMessage(jIsEnabledMessage));
                fMin2 = Math.min(fMin2, Offset.Messages_gKt(jIsEnabledMessage));
                fMax = Math.max(fMax, Offset.ToggleMessage(jIsEnabledMessage2));
                fMax2 = Math.max(fMax2, Offset.Messages_gKt(jIsEnabledMessage2));
            }
            i2++;
            size = i;
        }
        return new Rect(fMin, fMin2, fMax, fMax2);
    }

    public static final long ColorUtils(SelectionManager selectionManager, long j) {
        Selection isEnabledMessage = selectionManager.FlutterError.getIsEnabledMessage();
        if (isEnabledMessage != null) {
            Handle handleWakelockPlusApiCompanion = selectionManager.WakelockPlusApiCompanion();
            int i = handleWakelockPlusApiCompanion == null ? -1 : WhenMappings.$EnumSwitchMapping$0[handleWakelockPlusApiCompanion.ordinal()];
            if (i == -1) {
                Offset.Companion companion = Offset.ColorUtilsCompanion;
                return Offset.Companion.ColorUtilsCompanion();
            }
            if (i == 1) {
                return ColorUtils(selectionManager, j, isEnabledMessage.getFlutterError());
            }
            if (i == 2) {
                return ColorUtils(selectionManager, j, isEnabledMessage.getColorUtilsCompanion());
            }
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            throw new IllegalStateException("SelectionContainer does not support cursor".toString());
        }
        Offset.Companion companion2 = Offset.ColorUtilsCompanion;
        return Offset.Companion.ColorUtilsCompanion();
    }

    private static final long ColorUtils(SelectionManager selectionManager, long j, Selection.AnchorInfo anchorInfo) {
        float fCoerceIn;
        Selectable selectable = selectionManager._BOUNDARY.IsEnabledMessage.get(Long.valueOf(anchorInfo.getIsEnabledMessage()));
        if (selectable == null) {
            Offset.Companion companion = Offset.ColorUtilsCompanion;
            return Offset.Companion.ColorUtilsCompanion();
        }
        LayoutCoordinates layoutCoordinates = selectionManager.IsEnabledMessage;
        if (layoutCoordinates == null) {
            Offset.Companion companion2 = Offset.ColorUtilsCompanion;
            return Offset.Companion.ColorUtilsCompanion();
        }
        LayoutCoordinates layoutCoordinatesColorUtilsCompanion = selectable.ColorUtilsCompanion();
        if (layoutCoordinatesColorUtilsCompanion == null) {
            Offset.Companion companion3 = Offset.ColorUtilsCompanion;
            return Offset.Companion.ColorUtilsCompanion();
        }
        int colorUtilsCompanion = anchorInfo.getColorUtilsCompanion();
        if (colorUtilsCompanion > selectable.FlutterError()) {
            Offset.Companion companion4 = Offset.ColorUtilsCompanion;
            return Offset.Companion.ColorUtilsCompanion();
        }
        Offset offsetColorUtilsCompanion = selectionManager.ColorUtilsCompanion();
        Intrinsics.checkNotNull(offsetColorUtilsCompanion);
        float fToggleMessage = Offset.ToggleMessage(layoutCoordinatesColorUtilsCompanion.IsEnabledMessage(layoutCoordinates, offsetColorUtilsCompanion.ColorUtils));
        long jFlutterError = selectable.FlutterError(colorUtilsCompanion);
        if (TextRange.ColorUtils(jFlutterError)) {
            fCoerceIn = selectable.ColorUtils(colorUtilsCompanion);
        } else {
            float fColorUtils = selectable.ColorUtils(TextRange.Messages_gKt(jFlutterError));
            float fColorUtilsCompanion = selectable.ColorUtilsCompanion(TextRange.IsEnabledMessage(jFlutterError) - 1);
            fCoerceIn = RangesKt.coerceIn(fToggleMessage, Math.min(fColorUtils, fColorUtilsCompanion), Math.max(fColorUtils, fColorUtilsCompanion));
        }
        if (fCoerceIn == -1.0f) {
            Offset.Companion companion5 = Offset.ColorUtilsCompanion;
            return Offset.Companion.ColorUtilsCompanion();
        }
        if (Math.abs(fToggleMessage - fCoerceIn) > IntSize.ColorUtilsCompanion(j) / 2) {
            Offset.Companion companion6 = Offset.ColorUtilsCompanion;
            return Offset.Companion.ColorUtilsCompanion();
        }
        float fIsEnabledMessageCompanion = selectable.IsEnabledMessageCompanion(colorUtilsCompanion);
        if (fIsEnabledMessageCompanion == -1.0f) {
            Offset.Companion companion7 = Offset.ColorUtilsCompanion;
            return Offset.Companion.ColorUtilsCompanion();
        }
        return layoutCoordinates.IsEnabledMessage(layoutCoordinatesColorUtilsCompanion, OffsetKt.ColorUtils(fCoerceIn, fIsEnabledMessageCompanion));
    }

    public static final Rect ColorUtilsCompanion(LayoutCoordinates layoutCoordinates) {
        Rect rectFlutterError = LayoutCoordinatesKt.FlutterError(layoutCoordinates);
        return RectKt.IsEnabledMessageCompanion(layoutCoordinates.IsEnabledMessageCompanion(OffsetKt.ColorUtils(rectFlutterError.ColorUtils, rectFlutterError.FlutterError)), layoutCoordinates.IsEnabledMessageCompanion(OffsetKt.ColorUtils(rectFlutterError.IsEnabledMessageCompanion, rectFlutterError.IsEnabledMessage)));
    }

    public static final boolean ColorUtils(Rect rect, long j) {
        float colorUtils = rect.getColorUtils();
        float isEnabledMessageCompanion = rect.getIsEnabledMessageCompanion();
        float fToggleMessage = Offset.ToggleMessage(j);
        if (colorUtils <= fToggleMessage && fToggleMessage <= isEnabledMessageCompanion) {
            float flutterError = rect.getFlutterError();
            float isEnabledMessage = rect.getIsEnabledMessage();
            float fMessages_gKt = Offset.Messages_gKt(j);
            if (flutterError <= fMessages_gKt && fMessages_gKt <= isEnabledMessage) {
                return true;
            }
        }
        return false;
    }

    public static final /* synthetic */ List IsEnabledMessageCompanion(List list) {
        int size = list.size();
        return (size == 0 || size == 1) ? list : CollectionsKt.listOf(CollectionsKt.first(list), CollectionsKt.last(list));
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Handle.values().length];
            try {
                iArr[Handle.SelectionStart.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Handle.SelectionEnd.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Handle.Cursor.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
