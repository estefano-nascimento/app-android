package br.com.xpinc.commons.xpuzzle.components.renderer;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import com.xpinc.soma.cells.SomaCellItemView;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "Use SomaCellViewHolder instead.")
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0010\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCellItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/xpinc/soma/cells/SomaCellItemView;", "p0", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p1", "<init>", "(Lcom/xpinc/soma/cells/SomaCellItemView;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "ColorUtilsCompanion", "Lcom/xpinc/soma/cells/SomaCellItemView;", "IsEnabledMessage", "()Lcom/xpinc/soma/cells/SomaCellItemView;", "FlutterError", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCellItemViewHolder extends RecyclerView.ViewHolder {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SomaCellItemView IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IAnalytics ColorUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaCellItemViewHolder(SomaCellItemView somaCellItemView, IAnalytics iAnalytics) {
        super(somaCellItemView);
        Intrinsics.checkNotNullParameter(somaCellItemView, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.IsEnabledMessage = somaCellItemView;
        this.ColorUtils = iAnalytics;
    }

    public final SomaCellItemView IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        SomaCellItemView somaCellItemView = this.IsEnabledMessage;
        int i5 = i3 + 85;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return somaCellItemView;
    }

    public final IAnalytics IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        IAnalytics iAnalytics = this.ColorUtils;
        int i5 = i3 + 25;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 18 / 0;
        }
        return iAnalytics;
    }
}
