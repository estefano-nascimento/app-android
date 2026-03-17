package br.com.xpinc.soma.assetcard.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.soma.assetcard.R;
import br.com.xpinc.soma.assetcard.components.SomaAssetCardTitleView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class SomaAssetCardSimpleHeaderViewBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int ToggleMessageCompanion = 1;
    public final AppCompatImageView ColorUtils;
    public final SomaTextView FlutterError;
    private final View IsEnabledMessage;
    public final SomaAssetCardTitleView IsEnabledMessageCompanion;

    private SomaAssetCardSimpleHeaderViewBinding(View view, SomaTextView somaTextView, AppCompatImageView appCompatImageView, SomaAssetCardTitleView somaAssetCardTitleView) {
        this.IsEnabledMessage = view;
        this.FlutterError = somaTextView;
        this.ColorUtils = appCompatImageView;
        this.IsEnabledMessageCompanion = somaAssetCardTitleView;
    }

    public static SomaAssetCardSimpleHeaderViewBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            layoutInflater.inflate(R.layout.WakelockPlusApi, viewGroup);
            SomaAssetCardSimpleHeaderViewBinding somaAssetCardSimpleHeaderViewBindingColorUtilsCompanion = ColorUtilsCompanion(viewGroup);
            int i3 = 68 / 0;
            return somaAssetCardSimpleHeaderViewBindingColorUtilsCompanion;
        }
        layoutInflater.inflate(R.layout.WakelockPlusApi, viewGroup);
        return ColorUtilsCompanion(viewGroup);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003a A[PHI: r0
      0x003a: PHI (r0v4 androidx.appcompat.widget.AppCompatImageView) = (r0v3 androidx.appcompat.widget.AppCompatImageView), (r0v6 androidx.appcompat.widget.AppCompatImageView) binds: [B:10:0x0038, B:7:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.soma.assetcard.databinding.SomaAssetCardSimpleHeaderViewBinding ColorUtilsCompanion(android.view.View r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.soma.assetcard.databinding.SomaAssetCardSimpleHeaderViewBinding.ColorUtilsCompanion
            int r1 = r1 + 67
            int r2 = r1 % 128
            br.com.xpinc.soma.assetcard.databinding.SomaAssetCardSimpleHeaderViewBinding.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            int r1 = br.com.xpinc.soma.assetcard.R.id.IsEnabledMessage
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            com.xpinc.soma.typography.SomaTextView r2 = (com.xpinc.soma.typography.SomaTextView) r2
            if (r2 == 0) goto L4a
            int r1 = br.com.xpinc.soma.assetcard.databinding.SomaAssetCardSimpleHeaderViewBinding.ColorUtilsCompanion
            int r1 = r1 + 89
            int r3 = r1 % 128
            br.com.xpinc.soma.assetcard.databinding.SomaAssetCardSimpleHeaderViewBinding.ToggleMessageCompanion = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L30
            int r1 = br.com.xpinc.soma.assetcard.R.id.ColorUtilsCompanion
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            androidx.appcompat.widget.AppCompatImageView r0 = (androidx.appcompat.widget.AppCompatImageView) r0
            r3 = 48
            int r3 = r3 / 0
            if (r0 == 0) goto L4a
            goto L3a
        L30:
            int r1 = br.com.xpinc.soma.assetcard.R.id.ColorUtilsCompanion
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            androidx.appcompat.widget.AppCompatImageView r0 = (androidx.appcompat.widget.AppCompatImageView) r0
            if (r0 == 0) goto L4a
        L3a:
            int r1 = br.com.xpinc.soma.assetcard.R.id.WakelockPlusApiCompanioncodec2
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            br.com.xpinc.soma.assetcard.components.SomaAssetCardTitleView r3 = (br.com.xpinc.soma.assetcard.components.SomaAssetCardTitleView) r3
            if (r3 == 0) goto L4a
            br.com.xpinc.soma.assetcard.databinding.SomaAssetCardSimpleHeaderViewBinding r1 = new br.com.xpinc.soma.assetcard.databinding.SomaAssetCardSimpleHeaderViewBinding
            r1.<init>(r4, r2, r0, r3)
            return r1
        L4a:
            android.content.res.Resources r4 = r4.getResources()
            java.lang.String r4 = r4.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r4 = r1.concat(r4)
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.soma.assetcard.databinding.SomaAssetCardSimpleHeaderViewBinding.ColorUtilsCompanion(android.view.View):br.com.xpinc.soma.assetcard.databinding.SomaAssetCardSimpleHeaderViewBinding");
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 29;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        View view = this.IsEnabledMessage;
        int i5 = i2 + 25;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return view;
    }
}
