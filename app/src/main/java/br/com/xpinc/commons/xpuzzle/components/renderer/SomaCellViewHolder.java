package br.com.xpinc.commons.xpuzzle.components.renderer;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import com.xpinc.soma.cells.cell.SomaCell;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCellViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/xpinc/soma/cells/cell/SomaCell;", "p0", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p1", "<init>", "(Lcom/xpinc/soma/cells/cell/SomaCell;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "ColorUtilsCompanion", "Lcom/xpinc/soma/cells/cell/SomaCell;", "ColorUtils", "()Lcom/xpinc/soma/cells/cell/SomaCell;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "()Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCellViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SomaCell ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IAnalytics ColorUtilsCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaCellViewHolder(SomaCell somaCell, IAnalytics iAnalytics) {
        super(somaCell);
        Intrinsics.checkNotNullParameter(somaCell, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.ColorUtils = somaCell;
        this.ColorUtilsCompanion = iAnalytics;
    }

    public final SomaCell ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 37;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        SomaCell somaCell = this.ColorUtils;
        int i5 = i2 + 55;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return somaCell;
    }

    public final IAnalytics IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtilsCompanion;
        }
        throw null;
    }
}
