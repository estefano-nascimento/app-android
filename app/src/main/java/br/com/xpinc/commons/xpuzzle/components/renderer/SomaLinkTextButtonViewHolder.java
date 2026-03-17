package br.com.xpinc.commons.xpuzzle.components.renderer;

import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\u000e"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaLinkTextButtonViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/widget/LinearLayout;", "p0", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p1", "<init>", "(Landroid/widget/LinearLayout;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "IsEnabledMessage", "Landroid/widget/LinearLayout;", "IsEnabledMessageCompanion", "()Landroid/widget/LinearLayout;", "FlutterError", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "()Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaLinkTextButtonViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final IAnalytics FlutterError;
    private final LinearLayout IsEnabledMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaLinkTextButtonViewHolder(LinearLayout linearLayout, IAnalytics iAnalytics) {
        super(linearLayout);
        Intrinsics.checkNotNullParameter(linearLayout, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.IsEnabledMessage = linearLayout;
        this.FlutterError = iAnalytics;
    }

    public final LinearLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        LinearLayout linearLayout = this.IsEnabledMessage;
        int i5 = i3 + 93;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 38 / 0;
        }
        return linearLayout;
    }

    public final IAnalytics IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 53;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        IAnalytics iAnalytics = this.FlutterError;
        int i4 = i2 + 47;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iAnalytics;
    }
}
