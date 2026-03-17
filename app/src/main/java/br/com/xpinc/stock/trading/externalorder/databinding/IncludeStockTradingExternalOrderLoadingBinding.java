package br.com.xpinc.stock.trading.externalorder.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.xpinc.soma.progress.SomaProgressView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class IncludeStockTradingExternalOrderLoadingBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 1;
    public final SomaTextView ColorUtils;
    public final SomaProgressView ColorUtilsCompanion;
    private final ConstraintLayout FlutterError;
    public final SomaTextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ToggleMessage + 83;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return constraintLayoutColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private IncludeStockTradingExternalOrderLoadingBinding(ConstraintLayout constraintLayout, SomaTextView somaTextView, SomaProgressView somaProgressView, SomaTextView somaTextView2) {
        this.FlutterError = constraintLayout;
        this.ColorUtils = somaTextView;
        this.ColorUtilsCompanion = somaProgressView;
        this.IsEnabledMessageCompanion = somaTextView2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003a A[PHI: r3
      0x003a: PHI (r3v3 com.xpinc.soma.progress.SomaProgressView) = (r3v2 com.xpinc.soma.progress.SomaProgressView), (r3v5 com.xpinc.soma.progress.SomaProgressView) binds: [B:10:0x0038, B:7:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.stock.trading.externalorder.databinding.IncludeStockTradingExternalOrderLoadingBinding ColorUtilsCompanion(android.view.View r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.externalorder.databinding.IncludeStockTradingExternalOrderLoadingBinding.IsEnabledMessage
            int r1 = r1 + 35
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.externalorder.databinding.IncludeStockTradingExternalOrderLoadingBinding.ToggleMessage = r2
            int r1 = r1 % r0
            int r1 = br.com.xpinc.stock.trading.externalorder.R.id.FlutterError
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            com.xpinc.soma.typography.SomaTextView r2 = (com.xpinc.soma.typography.SomaTextView) r2
            if (r2 == 0) goto L59
            int r1 = br.com.xpinc.stock.trading.externalorder.databinding.IncludeStockTradingExternalOrderLoadingBinding.IsEnabledMessage
            int r1 = r1 + 105
            int r3 = r1 % 128
            br.com.xpinc.stock.trading.externalorder.databinding.IncludeStockTradingExternalOrderLoadingBinding.ToggleMessage = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L30
            int r1 = br.com.xpinc.stock.trading.externalorder.R.id.ColorUtilsCompanion
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            com.xpinc.soma.progress.SomaProgressView r3 = (com.xpinc.soma.progress.SomaProgressView) r3
            r4 = 36
            int r4 = r4 / 0
            if (r3 == 0) goto L59
            goto L3a
        L30:
            int r1 = br.com.xpinc.stock.trading.externalorder.R.id.ColorUtilsCompanion
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            com.xpinc.soma.progress.SomaProgressView r3 = (com.xpinc.soma.progress.SomaProgressView) r3
            if (r3 == 0) goto L59
        L3a:
            int r1 = br.com.xpinc.stock.trading.externalorder.R.id.IsEnabledMessageCompanion
            android.view.View r4 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            com.xpinc.soma.typography.SomaTextView r4 = (com.xpinc.soma.typography.SomaTextView) r4
            if (r4 == 0) goto L59
            br.com.xpinc.stock.trading.externalorder.databinding.IncludeStockTradingExternalOrderLoadingBinding r1 = new br.com.xpinc.stock.trading.externalorder.databinding.IncludeStockTradingExternalOrderLoadingBinding
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            r1.<init>(r5, r2, r3, r4)
            int r5 = br.com.xpinc.stock.trading.externalorder.databinding.IncludeStockTradingExternalOrderLoadingBinding.ToggleMessage
            int r5 = r5 + 13
            int r2 = r5 % 128
            br.com.xpinc.stock.trading.externalorder.databinding.IncludeStockTradingExternalOrderLoadingBinding.IsEnabledMessage = r2
            int r5 = r5 % r0
            if (r5 != 0) goto L57
            return r1
        L57:
            r5 = 0
            throw r5
        L59:
            android.content.res.Resources r5 = r5.getResources()
            java.lang.String r5 = r5.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r5 = r1.concat(r5)
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.externalorder.databinding.IncludeStockTradingExternalOrderLoadingBinding.ColorUtilsCompanion(android.view.View):br.com.xpinc.stock.trading.externalorder.databinding.IncludeStockTradingExternalOrderLoadingBinding");
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 3;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        ConstraintLayout constraintLayout = this.FlutterError;
        int i4 = i3 + 25;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 64 / 0;
        }
        return constraintLayout;
    }
}
