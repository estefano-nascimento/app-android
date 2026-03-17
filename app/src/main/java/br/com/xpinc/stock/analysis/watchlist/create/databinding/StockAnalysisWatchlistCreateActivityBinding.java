package br.com.xpinc.stock.analysis.watchlist.create.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.stock.analysis.watchlist.create.R;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public final class StockAnalysisWatchlistCreateActivityBinding implements ViewBinding {
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    public final SomaLoadingButton ColorUtils;
    public final ProgressBar ColorUtilsCompanion;
    public final SomaToolbar FlutterError;
    private final ConstraintLayout IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = WakelockPlusApi + 117;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtilsCompanion;
    }

    private StockAnalysisWatchlistCreateActivityBinding(ConstraintLayout constraintLayout, SomaLoadingButton somaLoadingButton, ProgressBar progressBar, SomaToolbar somaToolbar) {
        this.IsEnabledMessage = constraintLayout;
        this.ColorUtils = somaLoadingButton;
        this.ColorUtilsCompanion = progressBar;
        this.FlutterError = somaToolbar;
    }

    public static StockAnalysisWatchlistCreateActivityBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(layoutInflater);
        }
        ColorUtils(layoutInflater);
        throw null;
    }

    private static StockAnalysisWatchlistCreateActivityBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 89;
        IsEnabledMessageCompanion = i2 % 128;
        StockAnalysisWatchlistCreateActivityBinding stockAnalysisWatchlistCreateActivityBindingFlutterError = FlutterError(i2 % 2 != 0 ? layoutInflater.inflate(R.layout.ColorUtils, (ViewGroup) null, true) : layoutInflater.inflate(R.layout.ColorUtils, (ViewGroup) null, false));
        int i3 = IsEnabledMessageCompanion + 61;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 23 / 0;
        }
        return stockAnalysisWatchlistCreateActivityBindingFlutterError;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r2
      0x0027: PHI (r2v3 com.xpinc.soma.buttons.SomaLoadingButton) = (r2v2 com.xpinc.soma.buttons.SomaLoadingButton), (r2v6 com.xpinc.soma.buttons.SomaLoadingButton) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistCreateActivityBinding FlutterError(android.view.View r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistCreateActivityBinding.WakelockPlusApi
            int r1 = r1 + 71
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistCreateActivityBinding.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1d
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.R.id.FlutterError
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            com.xpinc.soma.buttons.SomaLoadingButton r2 = (com.xpinc.soma.buttons.SomaLoadingButton) r2
            r3 = 12
            int r3 = r3 / 0
            if (r2 == 0) goto L53
            goto L27
        L1d:
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.R.id.FlutterError
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            com.xpinc.soma.buttons.SomaLoadingButton r2 = (com.xpinc.soma.buttons.SomaLoadingButton) r2
            if (r2 == 0) goto L53
        L27:
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.R.id.WakelockPlusApi
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            android.widget.ProgressBar r3 = (android.widget.ProgressBar) r3
            if (r3 == 0) goto L53
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.R.id.ICustomTabsCallback
            android.view.View r4 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            com.xpinc.soma.toolbar.SomaToolbar r4 = (com.xpinc.soma.toolbar.SomaToolbar) r4
            if (r4 == 0) goto L53
            br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistCreateActivityBinding r1 = new br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistCreateActivityBinding
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            r1.<init>(r5, r2, r3, r4)
            int r5 = br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistCreateActivityBinding.WakelockPlusApi
            int r5 = r5 + 109
            int r2 = r5 % 128
            br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistCreateActivityBinding.IsEnabledMessageCompanion = r2
            int r5 = r5 % r0
            if (r5 != 0) goto L4e
            return r1
        L4e:
            r5 = 0
            r5.hashCode()
            throw r5
        L53:
            android.content.res.Resources r5 = r5.getResources()
            java.lang.String r5 = r5.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r5 = r1.concat(r5)
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistCreateActivityBinding.FlutterError(android.view.View):br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistCreateActivityBinding");
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 125;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessage;
        }
        throw null;
    }
}
