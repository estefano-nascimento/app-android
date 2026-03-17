package androidx.compose.foundation.lazy.grid;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0000\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0011\u001a\u00020\f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016R\u001a\u0010\u0015\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0011\u0010\u0016R\u0014\u0010\u001d\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0014R\u0014\u0010 \u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010!"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLine;", "", "", "p0", "", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "p1", "Landroidx/compose/foundation/lazy/grid/LazyGridSlots;", "p2", "", "Landroidx/compose/foundation/lazy/grid/GridItemSpan;", "p3", "", "p4", "p5", "<init>", "(I[Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;Landroidx/compose/foundation/lazy/grid/LazyGridSlots;Ljava/util/List;ZI)V", "ColorUtils", "(III)[Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "FlutterError", "I", "IsEnabledMessage", "()I", "Z", "ColorUtilsCompanion", "[Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "()[Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "IsEnabledMessageCompanion", "ToggleMessageCompanion", "Messages_gKt", "ToggleMessage", "Landroidx/compose/foundation/lazy/grid/LazyGridSlots;", "WakelockPlusApiCompanion", "Ljava/util/List;", "WakelockPlusApi"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyGridMeasuredLine {
    private final boolean ColorUtils;
    final LazyGridMeasuredItem[] ColorUtilsCompanion;
    private final int FlutterError;
    private final int IsEnabledMessage;
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final List<GridItemSpan> WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final LazyGridSlots WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final int Messages_gKt;

    public LazyGridMeasuredLine(int i, LazyGridMeasuredItem[] lazyGridMeasuredItemArr, LazyGridSlots lazyGridSlots, List<GridItemSpan> list, boolean z, int i2) {
        this.FlutterError = i;
        this.ColorUtilsCompanion = lazyGridMeasuredItemArr;
        this.WakelockPlusApiCompanion = lazyGridSlots;
        this.WakelockPlusApi = list;
        this.ColorUtils = z;
        this.Messages_gKt = i2;
        int iMax = 0;
        for (LazyGridMeasuredItem lazyGridMeasuredItem : lazyGridMeasuredItemArr) {
            iMax = Math.max(iMax, lazyGridMeasuredItem.getICustomTabsCallbackDefault());
        }
        this.IsEnabledMessageCompanion = iMax;
        this.IsEnabledMessage = RangesKt.coerceAtLeast(iMax + this.Messages_gKt, 0);
    }

    public final LazyGridMeasuredItem[] ColorUtils(int p0, int p1, int p2) {
        LazyGridMeasuredItem[] lazyGridMeasuredItemArr = this.ColorUtilsCompanion;
        int length = lazyGridMeasuredItemArr.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            LazyGridMeasuredItem lazyGridMeasuredItem = lazyGridMeasuredItemArr[i];
            int iIsEnabledMessageCompanion = GridItemSpan.IsEnabledMessageCompanion(this.WakelockPlusApi.get(i2).ColorUtils);
            int i4 = this.WakelockPlusApiCompanion.getColorUtils()[i3];
            boolean z = this.ColorUtils;
            lazyGridMeasuredItem.IsEnabledMessage(p0, i4, p1, p2, z ? this.FlutterError : i3, z ? i3 : this.FlutterError);
            Unit unit = Unit.INSTANCE;
            i3 += iIsEnabledMessageCompanion;
            i++;
            i2++;
        }
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final int getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final int getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final LazyGridMeasuredItem[] getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final int getFlutterError() {
        return this.FlutterError;
    }
}
