package br.com.xpinc.soma.assetcard.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.soma.assetcard.R;
import br.com.xpinc.soma.assetcard.components.SomaAssetCardActionHeaderView;
import br.com.xpinc.soma.assetcard.components.SomaAssetCardBodyView;
import br.com.xpinc.soma.assetcard.components.SomaAssetCardButtonsView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class SomaAssetShelfCardViewBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final SomaTextView ColorUtils;
    public final SomaAssetCardButtonsView ColorUtilsCompanion;
    private final View FlutterError;
    public final SomaAssetCardActionHeaderView IsEnabledMessage;
    public final SomaAssetCardBodyView IsEnabledMessageCompanion;

    private SomaAssetShelfCardViewBinding(View view, SomaAssetCardBodyView somaAssetCardBodyView, SomaAssetCardButtonsView somaAssetCardButtonsView, SomaTextView somaTextView, SomaAssetCardActionHeaderView somaAssetCardActionHeaderView) {
        this.FlutterError = view;
        this.IsEnabledMessageCompanion = somaAssetCardBodyView;
        this.ColorUtilsCompanion = somaAssetCardButtonsView;
        this.ColorUtils = somaTextView;
        this.IsEnabledMessage = somaAssetCardActionHeaderView;
    }

    public static SomaAssetShelfCardViewBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 87;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        layoutInflater.inflate(R.layout.ToggleMessage, viewGroup);
        SomaAssetShelfCardViewBinding somaAssetShelfCardViewBindingIsEnabledMessage = IsEnabledMessage(viewGroup);
        int i4 = Messages_gKt + 11;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return somaAssetShelfCardViewBindingIsEnabledMessage;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r2
      0x0027: PHI (r2v3 br.com.xpinc.soma.assetcard.components.SomaAssetCardBodyView) = 
      (r2v2 br.com.xpinc.soma.assetcard.components.SomaAssetCardBodyView)
      (r2v10 br.com.xpinc.soma.assetcard.components.SomaAssetCardBodyView)
     binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.soma.assetcard.databinding.SomaAssetShelfCardViewBinding IsEnabledMessage(android.view.View r9) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.soma.assetcard.databinding.SomaAssetShelfCardViewBinding.WakelockPlusApiCompanion
            int r1 = r1 + 39
            int r2 = r1 % 128
            br.com.xpinc.soma.assetcard.databinding.SomaAssetShelfCardViewBinding.Messages_gKt = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1d
            int r1 = br.com.xpinc.soma.assetcard.R.id.WakelockPlusApiCodec
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            br.com.xpinc.soma.assetcard.components.SomaAssetCardBodyView r2 = (br.com.xpinc.soma.assetcard.components.SomaAssetCardBodyView) r2
            r3 = 19
            int r3 = r3 / 0
            if (r2 == 0) goto L78
            goto L27
        L1d:
            int r1 = br.com.xpinc.soma.assetcard.R.id.WakelockPlusApiCodec
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            br.com.xpinc.soma.assetcard.components.SomaAssetCardBodyView r2 = (br.com.xpinc.soma.assetcard.components.SomaAssetCardBodyView) r2
            if (r2 == 0) goto L78
        L27:
            r5 = r2
            int r1 = br.com.xpinc.soma.assetcard.R.id.ICustomTabsCallback
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r6 = r2
            br.com.xpinc.soma.assetcard.components.SomaAssetCardButtonsView r6 = (br.com.xpinc.soma.assetcard.components.SomaAssetCardButtonsView) r6
            if (r6 == 0) goto L78
            int r1 = br.com.xpinc.soma.assetcard.databinding.SomaAssetShelfCardViewBinding.Messages_gKt
            int r1 = r1 + 23
            int r2 = r1 % 128
            br.com.xpinc.soma.assetcard.databinding.SomaAssetShelfCardViewBinding.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L6b
            int r1 = br.com.xpinc.soma.assetcard.R.id._BOUNDARY
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r7 = r2
            com.xpinc.soma.typography.SomaTextView r7 = (com.xpinc.soma.typography.SomaTextView) r7
            if (r7 == 0) goto L78
            int r1 = br.com.xpinc.soma.assetcard.R.id.CoroutineDebuggingKt
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r8 = r2
            br.com.xpinc.soma.assetcard.components.SomaAssetCardActionHeaderView r8 = (br.com.xpinc.soma.assetcard.components.SomaAssetCardActionHeaderView) r8
            if (r8 == 0) goto L78
            br.com.xpinc.soma.assetcard.databinding.SomaAssetShelfCardViewBinding r1 = new br.com.xpinc.soma.assetcard.databinding.SomaAssetShelfCardViewBinding
            r3 = r1
            r4 = r9
            r3.<init>(r4, r5, r6, r7, r8)
            int r9 = br.com.xpinc.soma.assetcard.databinding.SomaAssetShelfCardViewBinding.WakelockPlusApiCompanion
            int r9 = r9 + 81
            int r2 = r9 % 128
            br.com.xpinc.soma.assetcard.databinding.SomaAssetShelfCardViewBinding.Messages_gKt = r2
            int r9 = r9 % r0
            if (r9 == 0) goto L6a
            r9 = 77
            int r9 = r9 / 0
        L6a:
            return r1
        L6b:
            int r0 = br.com.xpinc.soma.assetcard.R.id._BOUNDARY
            android.view.View r9 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r0)
            com.xpinc.soma.typography.SomaTextView r9 = (com.xpinc.soma.typography.SomaTextView) r9
            r9 = 0
            r9.hashCode()
            throw r9
        L78:
            android.content.res.Resources r9 = r9.getResources()
            java.lang.String r9 = r9.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r9 = r1.concat(r9)
            r0.<init>(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.soma.assetcard.databinding.SomaAssetShelfCardViewBinding.IsEnabledMessage(android.view.View):br.com.xpinc.soma.assetcard.databinding.SomaAssetShelfCardViewBinding");
    }

    @Override // androidx.viewbinding.ViewBinding
    public final View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 95;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        View view = this.FlutterError;
        int i4 = i3 + 15;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return view;
    }
}
