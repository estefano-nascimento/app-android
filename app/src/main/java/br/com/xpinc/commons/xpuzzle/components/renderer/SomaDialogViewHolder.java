package br.com.xpinc.commons.xpuzzle.components.renderer;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import com.xpinc.soma.dialog.SomaDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u000b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u001a\u0010\u000e\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaDialogViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/xpinc/soma/dialog/SomaDialog;", "p0", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p1", "<init>", "(Lcom/xpinc/soma/dialog/SomaDialog;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "IsEnabledMessage", "Lcom/xpinc/soma/dialog/SomaDialog;", "()Lcom/xpinc/soma/dialog/SomaDialog;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "()Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaDialogViewHolder extends RecyclerView.ViewHolder {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IAnalytics IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SomaDialog ColorUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaDialogViewHolder(SomaDialog somaDialog, IAnalytics iAnalytics) {
        super(somaDialog);
        Intrinsics.checkNotNullParameter(somaDialog, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.ColorUtils = somaDialog;
        this.IsEnabledMessageCompanion = iAnalytics;
    }

    public final SomaDialog IsEnabledMessage() {
        SomaDialog somaDialog;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            somaDialog = this.ColorUtils;
            int i4 = 53 / 0;
        } else {
            somaDialog = this.ColorUtils;
        }
        int i5 = i3 + 29;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 70 / 0;
        }
        return somaDialog;
    }

    public final IAnalytics ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        IAnalytics iAnalytics = this.IsEnabledMessageCompanion;
        int i4 = i3 + 19;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iAnalytics;
    }
}
