package br.com.xpinc.stock.services.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import com.xpinc.soma.cards.SomaCardRecommendation;

/* JADX INFO: loaded from: classes8.dex */
public final class NewServicesTabIncludeBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final SomaCardRecommendation ColorUtils;
    public final LinearLayout ColorUtilsCompanion;
    private final LinearLayout FlutterError;
    public final SomaCardRecommendation IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = WakelockPlusApiCompanion + 71;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return linearLayoutIsEnabledMessageCompanion;
    }

    private NewServicesTabIncludeBinding(LinearLayout linearLayout, SomaCardRecommendation somaCardRecommendation, SomaCardRecommendation somaCardRecommendation2, LinearLayout linearLayout2) {
        this.FlutterError = linearLayout;
        this.IsEnabledMessageCompanion = somaCardRecommendation;
        this.ColorUtils = somaCardRecommendation2;
        this.ColorUtilsCompanion = linearLayout2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r3
      0x0027: PHI (r3v2 com.xpinc.soma.cards.SomaCardRecommendation) = (r3v1 com.xpinc.soma.cards.SomaCardRecommendation), (r3v4 com.xpinc.soma.cards.SomaCardRecommendation) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.stock.services.databinding.NewServicesTabIncludeBinding ColorUtilsCompanion(android.view.View r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.databinding.NewServicesTabIncludeBinding.IsEnabledMessage
            int r1 = r1 + 43
            int r2 = r1 % 128
            br.com.xpinc.stock.services.databinding.NewServicesTabIncludeBinding.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            r2 = 69
            if (r1 != 0) goto L1d
            int r1 = br.com.xpinc.stock.services.R.id.ColorUtils
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            com.xpinc.soma.cards.SomaCardRecommendation r3 = (com.xpinc.soma.cards.SomaCardRecommendation) r3
            int r4 = r2 / 0
            if (r3 == 0) goto L41
            goto L27
        L1d:
            int r1 = br.com.xpinc.stock.services.R.id.ColorUtils
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            com.xpinc.soma.cards.SomaCardRecommendation r3 = (com.xpinc.soma.cards.SomaCardRecommendation) r3
            if (r3 == 0) goto L41
        L27:
            int r1 = br.com.xpinc.stock.services.R.id.WakelockPlusApiCompanion
            android.view.View r4 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            com.xpinc.soma.cards.SomaCardRecommendation r4 = (com.xpinc.soma.cards.SomaCardRecommendation) r4
            if (r4 == 0) goto L41
            android.widget.LinearLayout r5 = (android.widget.LinearLayout) r5
            br.com.xpinc.stock.services.databinding.NewServicesTabIncludeBinding r1 = new br.com.xpinc.stock.services.databinding.NewServicesTabIncludeBinding
            r1.<init>(r5, r3, r4, r5)
            int r5 = br.com.xpinc.stock.services.databinding.NewServicesTabIncludeBinding.IsEnabledMessage
            int r5 = r5 + r2
            int r2 = r5 % 128
            br.com.xpinc.stock.services.databinding.NewServicesTabIncludeBinding.WakelockPlusApiCompanion = r2
            int r5 = r5 % r0
            return r1
        L41:
            android.content.res.Resources r5 = r5.getResources()
            java.lang.String r5 = r5.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r5 = r1.concat(r5)
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.databinding.NewServicesTabIncludeBinding.ColorUtilsCompanion(android.view.View):br.com.xpinc.stock.services.databinding.NewServicesTabIncludeBinding");
    }

    private LinearLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 41;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        LinearLayout linearLayout = this.FlutterError;
        int i5 = i2 + 115;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return linearLayout;
    }
}
