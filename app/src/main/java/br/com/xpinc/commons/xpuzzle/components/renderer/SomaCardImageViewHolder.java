package br.com.xpinc.commons.xpuzzle.components.renderer;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import com.xpinc.soma.cards.SomaCardImage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u000b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u001a\u0010\u000f\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000b\u0010\u000e"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCardImageViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/xpinc/soma/cards/SomaCardImage;", "p0", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p1", "<init>", "(Lcom/xpinc/soma/cards/SomaCardImage;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "ColorUtils", "Lcom/xpinc/soma/cards/SomaCardImage;", "()Lcom/xpinc/soma/cards/SomaCardImage;", "FlutterError", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "()Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardImageViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SomaCardImage FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IAnalytics ColorUtilsCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaCardImageViewHolder(SomaCardImage somaCardImage, IAnalytics iAnalytics) {
        super(somaCardImage);
        Intrinsics.checkNotNullParameter(somaCardImage, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.FlutterError = somaCardImage;
        this.ColorUtilsCompanion = iAnalytics;
    }

    public final SomaCardImage ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 107;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        SomaCardImage somaCardImage = this.FlutterError;
        int i5 = i2 + 25;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 38 / 0;
        }
        return somaCardImage;
    }

    public final IAnalytics FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 3;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        IAnalytics iAnalytics = this.ColorUtilsCompanion;
        int i5 = i2 + 25;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return iAnalytics;
    }
}
