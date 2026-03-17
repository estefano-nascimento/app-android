package br.com.xpinc.stock.analysis.watchlist.create.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.stock.analysis.watchlist.create.R;
import com.xpinc.soma.toggles.SomaCheckBox;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class StockAnalysisWatchlistNewSymbolItemBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int WakelockPlusApi = 1;
    public final SomaTextView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final SomaCheckBox IsEnabledMessage;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockAnalysisWatchlistNewSymbolItemBinding(ConstraintLayout constraintLayout, SomaCheckBox somaCheckBox, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.IsEnabledMessageCompanion = constraintLayout;
        this.IsEnabledMessage = somaCheckBox;
        this.ColorUtilsCompanion = somaTextView;
        this.FlutterError = somaTextView2;
    }

    public static StockAnalysisWatchlistNewSymbolItemBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 45;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.layout.ColorUtilsCompanion;
            z = true;
        } else {
            i = R.layout.ColorUtilsCompanion;
            z = false;
        }
        StockAnalysisWatchlistNewSymbolItemBinding stockAnalysisWatchlistNewSymbolItemBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater.inflate(i, viewGroup, z));
        int i4 = ColorUtils + 121;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return stockAnalysisWatchlistNewSymbolItemBindingIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003a A[PHI: r3
      0x003a: PHI (r3v3 com.xpinc.soma.typography.SomaTextView) = (r3v2 com.xpinc.soma.typography.SomaTextView), (r3v5 com.xpinc.soma.typography.SomaTextView) binds: [B:10:0x0038, B:7:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistNewSymbolItemBinding IsEnabledMessageCompanion(android.view.View r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistNewSymbolItemBinding.ColorUtils
            int r1 = r1 + 119
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistNewSymbolItemBinding.WakelockPlusApi = r2
            int r1 = r1 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.R.id.ColorUtils
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            com.xpinc.soma.toggles.SomaCheckBox r2 = (com.xpinc.soma.toggles.SomaCheckBox) r2
            if (r2 == 0) goto L55
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistNewSymbolItemBinding.ColorUtils
            int r1 = r1 + 37
            int r3 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistNewSymbolItemBinding.WakelockPlusApi = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L30
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.R.id.WakelockPlusApiCompanionExternalSyntheticLambda1
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            com.xpinc.soma.typography.SomaTextView r3 = (com.xpinc.soma.typography.SomaTextView) r3
            r4 = 80
            int r4 = r4 / 0
            if (r3 == 0) goto L55
            goto L3a
        L30:
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.R.id.WakelockPlusApiCompanionExternalSyntheticLambda1
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            com.xpinc.soma.typography.SomaTextView r3 = (com.xpinc.soma.typography.SomaTextView) r3
            if (r3 == 0) goto L55
        L3a:
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistNewSymbolItemBinding.ColorUtils
            int r1 = r1 + 63
            int r4 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistNewSymbolItemBinding.WakelockPlusApi = r4
            int r1 = r1 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.R.id.WakelockPlusApiCodec
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            com.xpinc.soma.typography.SomaTextView r0 = (com.xpinc.soma.typography.SomaTextView) r0
            if (r0 == 0) goto L55
            br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistNewSymbolItemBinding r1 = new br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistNewSymbolItemBinding
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            r1.<init>(r5, r2, r3, r0)
            return r1
        L55:
            android.content.res.Resources r5 = r5.getResources()
            java.lang.String r5 = r5.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r5 = r1.concat(r5)
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistNewSymbolItemBinding.IsEnabledMessageCompanion(android.view.View):br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistNewSymbolItemBinding");
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessageCompanion;
        int i5 = i3 + 65;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return constraintLayout;
        }
        throw null;
    }
}
