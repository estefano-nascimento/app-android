package br.com.xpinc.soma.assetcard.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.soma.assetcard.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class SomaAssetCardTitleViewBinding implements ViewBinding {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion;
    public final View ColorUtils;
    public final LinearLayout ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final ConstraintLayout IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final SomaTextView ToggleMessageCompanion;
    private final View WakelockPlusApi;

    private SomaAssetCardTitleViewBinding(View view, View view2, LinearLayout linearLayout, LinearLayout linearLayout2, SomaTextView somaTextView, ConstraintLayout constraintLayout, SomaTextView somaTextView2, SomaTextView somaTextView3) {
        this.WakelockPlusApi = view;
        this.ColorUtils = view2;
        this.FlutterError = linearLayout;
        this.ColorUtilsCompanion = linearLayout2;
        this.IsEnabledMessage = somaTextView;
        this.IsEnabledMessageCompanion = constraintLayout;
        this.ToggleMessageCompanion = somaTextView2;
        this.Messages_gKt = somaTextView3;
    }

    public static SomaAssetCardTitleViewBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 47;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        layoutInflater.inflate(R.layout.Messages_gKt, viewGroup);
        SomaAssetCardTitleViewBinding somaAssetCardTitleViewBindingFlutterError = FlutterError(viewGroup);
        int i4 = WakelockPlusApiCompanion + 25;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return somaAssetCardTitleViewBindingFlutterError;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0059 A[PHI: r0
      0x0059: PHI (r0v5 com.xpinc.soma.typography.SomaTextView) = (r0v4 com.xpinc.soma.typography.SomaTextView), (r0v11 com.xpinc.soma.typography.SomaTextView) binds: [B:16:0x0057, B:13:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.soma.assetcard.databinding.SomaAssetCardTitleViewBinding FlutterError(android.view.View r11) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.soma.assetcard.databinding.SomaAssetCardTitleViewBinding.WakelockPlusApiCompanion
            int r1 = r1 + 49
            int r2 = r1 % 128
            br.com.xpinc.soma.assetcard.databinding.SomaAssetCardTitleViewBinding.ToggleMessage = r2
            int r1 = r1 % r0
            int r1 = br.com.xpinc.soma.assetcard.R.id.ColorUtils
            android.view.View r4 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            if (r4 == 0) goto L8d
            int r1 = br.com.xpinc.soma.assetcard.databinding.SomaAssetCardTitleViewBinding.ToggleMessage
            int r1 = r1 + 75
            int r2 = r1 % 128
            br.com.xpinc.soma.assetcard.databinding.SomaAssetCardTitleViewBinding.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L83
            int r1 = br.com.xpinc.soma.assetcard.R.id.ToggleMessage
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r5 = r2
            android.widget.LinearLayout r5 = (android.widget.LinearLayout) r5
            if (r5 == 0) goto L8d
            int r1 = br.com.xpinc.soma.assetcard.R.id.Messages_gKt
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r6 = r2
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            if (r6 == 0) goto L8d
            int r1 = br.com.xpinc.soma.assetcard.databinding.SomaAssetCardTitleViewBinding.ToggleMessage
            int r1 = r1 + 121
            int r2 = r1 % 128
            br.com.xpinc.soma.assetcard.databinding.SomaAssetCardTitleViewBinding.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L4f
            int r1 = br.com.xpinc.soma.assetcard.R.id.ToggleMessageCompanion
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            com.xpinc.soma.typography.SomaTextView r0 = (com.xpinc.soma.typography.SomaTextView) r0
            r2 = 14
            int r2 = r2 / 0
            if (r0 == 0) goto L8d
            goto L59
        L4f:
            int r1 = br.com.xpinc.soma.assetcard.R.id.ToggleMessageCompanion
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            com.xpinc.soma.typography.SomaTextView r0 = (com.xpinc.soma.typography.SomaTextView) r0
            if (r0 == 0) goto L8d
        L59:
            r7 = r0
            int r1 = br.com.xpinc.soma.assetcard.R.id.WakelockPlusApi
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r8 = r0
            androidx.constraintlayout.widget.ConstraintLayout r8 = (androidx.constraintlayout.widget.ConstraintLayout) r8
            if (r8 == 0) goto L8d
            int r1 = br.com.xpinc.soma.assetcard.R.id.WakelockPlusApiCompanion
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r9 = r0
            com.xpinc.soma.typography.SomaTextView r9 = (com.xpinc.soma.typography.SomaTextView) r9
            if (r9 == 0) goto L8d
            int r1 = br.com.xpinc.soma.assetcard.R.id.WakelockPlusApiCompanionExternalSyntheticLambda0
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r10 = r0
            com.xpinc.soma.typography.SomaTextView r10 = (com.xpinc.soma.typography.SomaTextView) r10
            if (r10 == 0) goto L8d
            br.com.xpinc.soma.assetcard.databinding.SomaAssetCardTitleViewBinding r0 = new br.com.xpinc.soma.assetcard.databinding.SomaAssetCardTitleViewBinding
            r2 = r0
            r3 = r11
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
        L83:
            int r0 = br.com.xpinc.soma.assetcard.R.id.ToggleMessage
            android.view.View r11 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r0)
            android.widget.LinearLayout r11 = (android.widget.LinearLayout) r11
            r11 = 0
            throw r11
        L8d:
            android.content.res.Resources r11 = r11.getResources()
            java.lang.String r11 = r11.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r11 = r1.concat(r11)
            r0.<init>(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.soma.assetcard.databinding.SomaAssetCardTitleViewBinding.FlutterError(android.view.View):br.com.xpinc.soma.assetcard.databinding.SomaAssetCardTitleViewBinding");
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 113;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.WakelockPlusApi;
        }
        throw null;
    }
}
