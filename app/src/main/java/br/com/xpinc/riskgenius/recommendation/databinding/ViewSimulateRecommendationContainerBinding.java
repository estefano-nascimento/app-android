package br.com.xpinc.riskgenius.recommendation.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.riskgenius.recommendation.R;
import br.com.xpinc.soma.riskgenius.SomaCardRisk;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewSimulateRecommendationContainerBinding implements ViewBinding {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    public final SomaTextView ColorUtils;
    public final SomaCardRisk ColorUtilsCompanion;
    private final View FlutterError;
    public final ShimmerFrameLayout IsEnabledMessage;
    public final SomaCardRisk IsEnabledMessageCompanion;

    private ViewSimulateRecommendationContainerBinding(View view, SomaTextView somaTextView, SomaCardRisk somaCardRisk, SomaCardRisk somaCardRisk2, ShimmerFrameLayout shimmerFrameLayout) {
        this.FlutterError = view;
        this.ColorUtils = somaTextView;
        this.IsEnabledMessageCompanion = somaCardRisk;
        this.ColorUtilsCompanion = somaCardRisk2;
        this.IsEnabledMessage = shimmerFrameLayout;
    }

    public static ViewSimulateRecommendationContainerBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 47;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            layoutInflater.inflate(R.layout.FlutterError, viewGroup);
            ViewSimulateRecommendationContainerBinding viewSimulateRecommendationContainerBindingFlutterError = FlutterError(viewGroup);
            int i3 = WakelockPlusApi + 41;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            return viewSimulateRecommendationContainerBindingFlutterError;
        }
        layoutInflater.inflate(R.layout.FlutterError, viewGroup);
        FlutterError(viewGroup);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003b A[PHI: r2
      0x003b: PHI (r2v5 br.com.xpinc.soma.riskgenius.SomaCardRisk) = (r2v4 br.com.xpinc.soma.riskgenius.SomaCardRisk), (r2v10 br.com.xpinc.soma.riskgenius.SomaCardRisk) binds: [B:10:0x0039, B:7:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.riskgenius.recommendation.databinding.ViewSimulateRecommendationContainerBinding FlutterError(android.view.View r9) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.riskgenius.recommendation.databinding.ViewSimulateRecommendationContainerBinding.ToggleMessage
            int r1 = r1 + 87
            int r2 = r1 % 128
            br.com.xpinc.riskgenius.recommendation.databinding.ViewSimulateRecommendationContainerBinding.WakelockPlusApi = r2
            int r1 = r1 % r0
            int r1 = br.com.xpinc.riskgenius.recommendation.R.id.IsEnabledMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r5 = r2
            com.xpinc.soma.typography.SomaTextView r5 = (com.xpinc.soma.typography.SomaTextView) r5
            if (r5 == 0) goto L7e
            int r1 = br.com.xpinc.riskgenius.recommendation.databinding.ViewSimulateRecommendationContainerBinding.ToggleMessage
            int r1 = r1 + 17
            int r2 = r1 % 128
            br.com.xpinc.riskgenius.recommendation.databinding.ViewSimulateRecommendationContainerBinding.WakelockPlusApi = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L31
            int r1 = br.com.xpinc.riskgenius.recommendation.R.id.ColorUtilsCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            br.com.xpinc.soma.riskgenius.SomaCardRisk r2 = (br.com.xpinc.soma.riskgenius.SomaCardRisk) r2
            r3 = 9
            int r3 = r3 / 0
            if (r2 == 0) goto L7e
            goto L3b
        L31:
            int r1 = br.com.xpinc.riskgenius.recommendation.R.id.ColorUtilsCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            br.com.xpinc.soma.riskgenius.SomaCardRisk r2 = (br.com.xpinc.soma.riskgenius.SomaCardRisk) r2
            if (r2 == 0) goto L7e
        L3b:
            r6 = r2
            int r1 = br.com.xpinc.riskgenius.recommendation.R.id.ColorUtils
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r7 = r2
            br.com.xpinc.soma.riskgenius.SomaCardRisk r7 = (br.com.xpinc.soma.riskgenius.SomaCardRisk) r7
            if (r7 == 0) goto L7e
            int r1 = br.com.xpinc.riskgenius.recommendation.databinding.ViewSimulateRecommendationContainerBinding.ToggleMessage
            int r1 = r1 + 29
            int r2 = r1 % 128
            br.com.xpinc.riskgenius.recommendation.databinding.ViewSimulateRecommendationContainerBinding.WakelockPlusApi = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L75
            int r1 = br.com.xpinc.riskgenius.recommendation.R.id.IsEnabledMessage
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r8 = r3
            com.facebook.shimmer.ShimmerFrameLayout r8 = (com.facebook.shimmer.ShimmerFrameLayout) r8
            if (r8 == 0) goto L7e
            br.com.xpinc.riskgenius.recommendation.databinding.ViewSimulateRecommendationContainerBinding r1 = new br.com.xpinc.riskgenius.recommendation.databinding.ViewSimulateRecommendationContainerBinding
            r3 = r1
            r4 = r9
            r3.<init>(r4, r5, r6, r7, r8)
            int r9 = br.com.xpinc.riskgenius.recommendation.databinding.ViewSimulateRecommendationContainerBinding.WakelockPlusApi
            int r9 = r9 + 85
            int r3 = r9 % 128
            br.com.xpinc.riskgenius.recommendation.databinding.ViewSimulateRecommendationContainerBinding.ToggleMessage = r3
            int r9 = r9 % r0
            if (r9 != 0) goto L71
            return r1
        L71:
            r2.hashCode()
            throw r2
        L75:
            int r0 = br.com.xpinc.riskgenius.recommendation.R.id.IsEnabledMessage
            android.view.View r9 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r0)
            com.facebook.shimmer.ShimmerFrameLayout r9 = (com.facebook.shimmer.ShimmerFrameLayout) r9
            throw r2
        L7e:
            android.content.res.Resources r9 = r9.getResources()
            java.lang.String r9 = r9.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r9 = r1.concat(r9)
            r0.<init>(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.riskgenius.recommendation.databinding.ViewSimulateRecommendationContainerBinding.FlutterError(android.view.View):br.com.xpinc.riskgenius.recommendation.databinding.ViewSimulateRecommendationContainerBinding");
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        View view = this.FlutterError;
        if (i3 != 0) {
            int i4 = 67 / 0;
        }
        return view;
    }
}
