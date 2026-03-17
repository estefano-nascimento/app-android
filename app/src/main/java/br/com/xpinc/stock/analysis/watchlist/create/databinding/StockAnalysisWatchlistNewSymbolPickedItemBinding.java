package br.com.xpinc.stock.analysis.watchlist.create.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.stock.analysis.watchlist.create.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class StockAnalysisWatchlistNewSymbolPickedItemBinding implements ViewBinding {
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private final ConstraintLayout ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    public final SomaTextView IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 39;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 13 / 0;
        } else {
            constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = IsEnabledMessageCompanion + 99;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutIsEnabledMessageCompanion;
    }

    private StockAnalysisWatchlistNewSymbolPickedItemBinding(ConstraintLayout constraintLayout, ImageView imageView, LinearLayout linearLayout, SomaTextView somaTextView) {
        this.ColorUtils = constraintLayout;
        this.ColorUtilsCompanion = imageView;
        this.FlutterError = linearLayout;
        this.IsEnabledMessage = somaTextView;
    }

    public static StockAnalysisWatchlistNewSymbolPickedItemBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 101;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.layout.FlutterError;
            z = true;
        } else {
            i = R.layout.FlutterError;
            z = false;
        }
        return FlutterError(layoutInflater.inflate(i, viewGroup, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003a A[PHI: r3
      0x003a: PHI (r3v3 android.widget.LinearLayout) = (r3v2 android.widget.LinearLayout), (r3v5 android.widget.LinearLayout) binds: [B:10:0x0038, B:7:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistNewSymbolPickedItemBinding FlutterError(android.view.View r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistNewSymbolPickedItemBinding.WakelockPlusApi
            int r1 = r1 + 83
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistNewSymbolPickedItemBinding.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.R.id.ToggleMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            if (r2 == 0) goto L55
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistNewSymbolPickedItemBinding.WakelockPlusApi
            int r1 = r1 + 51
            int r3 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistNewSymbolPickedItemBinding.IsEnabledMessageCompanion = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L30
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.R.id.WakelockPlusApiCompanion
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            android.widget.LinearLayout r3 = (android.widget.LinearLayout) r3
            r4 = 74
            int r4 = r4 / 0
            if (r3 == 0) goto L55
            goto L3a
        L30:
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.R.id.WakelockPlusApiCompanion
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            android.widget.LinearLayout r3 = (android.widget.LinearLayout) r3
            if (r3 == 0) goto L55
        L3a:
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistNewSymbolPickedItemBinding.WakelockPlusApi
            int r1 = r1 + 49
            int r4 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistNewSymbolPickedItemBinding.IsEnabledMessageCompanion = r4
            int r1 = r1 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.R.id._BOUNDARY
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            com.xpinc.soma.typography.SomaTextView r0 = (com.xpinc.soma.typography.SomaTextView) r0
            if (r0 == 0) goto L55
            br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistNewSymbolPickedItemBinding r1 = new br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistNewSymbolPickedItemBinding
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
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistNewSymbolPickedItemBinding.FlutterError(android.view.View):br.com.xpinc.stock.analysis.watchlist.create.databinding.StockAnalysisWatchlistNewSymbolPickedItemBinding");
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.ColorUtils;
        int i5 = i3 + 23;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 18 / 0;
        }
        return constraintLayout;
    }
}
