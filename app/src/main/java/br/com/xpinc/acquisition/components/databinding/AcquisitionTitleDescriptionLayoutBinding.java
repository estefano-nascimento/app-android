package br.com.xpinc.acquisition.components.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.acquisition.components.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class AcquisitionTitleDescriptionLayoutBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    public final SomaTextView FlutterError;
    public final SomaTextView IsEnabledMessage;
    private final LinearLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutIsEnabledMessage = IsEnabledMessage();
        if (i3 == 0) {
            int i4 = 94 / 0;
        }
        return linearLayoutIsEnabledMessage;
    }

    private AcquisitionTitleDescriptionLayoutBinding(LinearLayout linearLayout, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.IsEnabledMessageCompanion = linearLayout;
        this.IsEnabledMessage = somaTextView;
        this.FlutterError = somaTextView2;
    }

    public static AcquisitionTitleDescriptionLayoutBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.WakelockPlusApiCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        AcquisitionTitleDescriptionLayoutBinding acquisitionTitleDescriptionLayoutBindingIsEnabledMessage = IsEnabledMessage(viewInflate);
        int i4 = ColorUtils + 15;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 92 / 0;
        }
        return acquisitionTitleDescriptionLayoutBindingIsEnabledMessage;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r2
      0x0027: PHI (r2v3 com.xpinc.soma.typography.SomaTextView) = (r2v2 com.xpinc.soma.typography.SomaTextView), (r2v5 com.xpinc.soma.typography.SomaTextView) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.acquisition.components.databinding.AcquisitionTitleDescriptionLayoutBinding IsEnabledMessage(android.view.View r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.components.databinding.AcquisitionTitleDescriptionLayoutBinding.ColorUtilsCompanion
            int r1 = r1 + 39
            int r2 = r1 % 128
            br.com.xpinc.acquisition.components.databinding.AcquisitionTitleDescriptionLayoutBinding.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1d
            int r1 = br.com.xpinc.acquisition.components.R.id.CoroutineDebuggingKt
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            com.xpinc.soma.typography.SomaTextView r2 = (com.xpinc.soma.typography.SomaTextView) r2
            r3 = 45
            int r3 = r3 / 0
            if (r2 == 0) goto L42
            goto L27
        L1d:
            int r1 = br.com.xpinc.acquisition.components.R.id.CoroutineDebuggingKt
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            com.xpinc.soma.typography.SomaTextView r2 = (com.xpinc.soma.typography.SomaTextView) r2
            if (r2 == 0) goto L42
        L27:
            int r1 = br.com.xpinc.acquisition.components.databinding.AcquisitionTitleDescriptionLayoutBinding.ColorUtilsCompanion
            int r1 = r1 + 9
            int r3 = r1 % 128
            br.com.xpinc.acquisition.components.databinding.AcquisitionTitleDescriptionLayoutBinding.ColorUtils = r3
            int r1 = r1 % r0
            int r1 = br.com.xpinc.acquisition.components.R.id.ICustomTabsCallback
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            com.xpinc.soma.typography.SomaTextView r0 = (com.xpinc.soma.typography.SomaTextView) r0
            if (r0 == 0) goto L42
            br.com.xpinc.acquisition.components.databinding.AcquisitionTitleDescriptionLayoutBinding r1 = new br.com.xpinc.acquisition.components.databinding.AcquisitionTitleDescriptionLayoutBinding
            android.widget.LinearLayout r4 = (android.widget.LinearLayout) r4
            r1.<init>(r4, r2, r0)
            return r1
        L42:
            android.content.res.Resources r4 = r4.getResources()
            java.lang.String r4 = r4.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r4 = r1.concat(r4)
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.components.databinding.AcquisitionTitleDescriptionLayoutBinding.IsEnabledMessage(android.view.View):br.com.xpinc.acquisition.components.databinding.AcquisitionTitleDescriptionLayoutBinding");
    }

    public final LinearLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 119;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        LinearLayout linearLayout = this.IsEnabledMessageCompanion;
        int i5 = i2 + 57;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return linearLayout;
    }
}
