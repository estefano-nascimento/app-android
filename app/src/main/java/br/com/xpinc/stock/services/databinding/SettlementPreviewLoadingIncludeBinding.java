package br.com.xpinc.stock.services.databinding;

import android.view.View;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.stock.widget.xpviewcomponents.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class SettlementPreviewLoadingIncludeBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final ShimmerFrameLayout ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ShimmerFrameLayout shimmerFrameLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = FlutterError + 9;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return shimmerFrameLayoutIsEnabledMessage;
    }

    private ShimmerFrameLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
