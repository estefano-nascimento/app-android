package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider;
import androidx.compose.ui.unit.Constraints;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b \u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\"\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J;\u0010\u0010\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\b\u001a\u00020\u0006H&¢\u0006\u0004\b\u0010\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001c\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001eR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001fR\u0014\u0010!\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001bR\u0014\u0010#\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLineProvider;", "", "", "p0", "Landroidx/compose/foundation/lazy/grid/LazyGridSlots;", "p1", "", "p2", "p3", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItemProvider;", "p4", "Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider;", "p5", "<init>", "(ZLandroidx/compose/foundation/lazy/grid/LazyGridSlots;IILandroidx/compose/foundation/lazy/grid/LazyGridMeasuredItemProvider;Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider;)V", "Landroidx/compose/ui/unit/Constraints;", "ColorUtils", "(II)J", "", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "", "Landroidx/compose/foundation/lazy/grid/GridItemSpan;", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLine;", "(I[Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;Ljava/util/List;I)Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLine;", "IsEnabledMessageCompanion", "(I)Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredLine;", "IsEnabledMessage", "I", "FlutterError", "Z", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItemProvider;", "Landroidx/compose/foundation/lazy/grid/LazyGridSlots;", "ToggleMessageCompanion", "ColorUtilsCompanion", "Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider;", "ToggleMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class LazyGridMeasuredLineProvider {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final LazyGridMeasuredItemProvider FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final LazyGridSpanLayoutProvider ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final boolean IsEnabledMessageCompanion;
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final LazyGridSlots ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    public abstract LazyGridMeasuredLine ColorUtils(int p0, LazyGridMeasuredItem[] p1, List<GridItemSpan> p2, int p3);

    public LazyGridMeasuredLineProvider(boolean z, LazyGridSlots lazyGridSlots, int i, int i2, LazyGridMeasuredItemProvider lazyGridMeasuredItemProvider, LazyGridSpanLayoutProvider lazyGridSpanLayoutProvider) {
        this.IsEnabledMessageCompanion = z;
        this.ColorUtils = lazyGridSlots;
        this.IsEnabledMessage = i;
        this.ColorUtilsCompanion = i2;
        this.FlutterError = lazyGridMeasuredItemProvider;
        this.ToggleMessage = lazyGridSpanLayoutProvider;
    }

    public final long ColorUtils(int p0, int p1) {
        int i;
        if (p1 == 1) {
            i = this.ColorUtils.getIsEnabledMessageCompanion()[p0];
        } else {
            int i2 = (p1 + p0) - 1;
            i = (this.ColorUtils.getColorUtils()[i2] + this.ColorUtils.getIsEnabledMessageCompanion()[i2]) - this.ColorUtils.getColorUtils()[p0];
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i, 0);
        if (this.IsEnabledMessageCompanion) {
            return Constraints.FlutterError.IsEnabledMessageCompanion(iCoerceAtLeast);
        }
        return Constraints.FlutterError.IsEnabledMessage(iCoerceAtLeast);
    }

    public final LazyGridMeasuredLine IsEnabledMessageCompanion(int p0) {
        LazyGridSpanLayoutProvider.LineConfiguration lineConfigurationIsEnabledMessage = this.ToggleMessage.IsEnabledMessage(p0);
        int size = lineConfigurationIsEnabledMessage.IsEnabledMessage().size();
        int i = (size == 0 || lineConfigurationIsEnabledMessage.getFlutterError() + size == this.IsEnabledMessage) ? 0 : this.ColorUtilsCompanion;
        LazyGridMeasuredItem[] lazyGridMeasuredItemArr = new LazyGridMeasuredItem[size];
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            int iIsEnabledMessageCompanion = GridItemSpan.IsEnabledMessageCompanion(lineConfigurationIsEnabledMessage.IsEnabledMessage().get(i3).ColorUtils);
            LazyGridMeasuredItem lazyGridMeasuredItemFlutterError = this.FlutterError.FlutterError(lineConfigurationIsEnabledMessage.getFlutterError() + i3, i, ColorUtils(i2, iIsEnabledMessageCompanion));
            i2 += iIsEnabledMessageCompanion;
            Unit unit = Unit.INSTANCE;
            lazyGridMeasuredItemArr[i3] = lazyGridMeasuredItemFlutterError;
        }
        return ColorUtils(p0, lazyGridMeasuredItemArr, lineConfigurationIsEnabledMessage.IsEnabledMessage(), i);
    }
}
