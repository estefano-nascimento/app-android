package br.com.xpinc.stock.services.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.toggles.SomaCheckBox;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class TermoCheckboxIncludeBinding implements ViewBinding {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    public final ConstraintLayout ColorUtils;
    public final SomaCheckBox ColorUtilsCompanion;
    public final LinkText FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final SomaLoadingButton IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    private final ConstraintLayout WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 83;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i4 = ToggleMessage + 17;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayoutFlutterError;
        }
        throw null;
    }

    private TermoCheckboxIncludeBinding(ConstraintLayout constraintLayout, SomaLoadingButton somaLoadingButton, SomaCheckBox somaCheckBox, ConstraintLayout constraintLayout2, LinkText linkText, ConstraintLayout constraintLayout3, SomaTextView somaTextView) {
        this.WakelockPlusApiCompanion = constraintLayout;
        this.IsEnabledMessageCompanion = somaLoadingButton;
        this.ColorUtilsCompanion = somaCheckBox;
        this.ColorUtils = constraintLayout2;
        this.FlutterError = linkText;
        this.IsEnabledMessage = constraintLayout3;
        this.Messages_gKt = somaTextView;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r2
      0x0027: PHI (r2v3 com.xpinc.soma.buttons.SomaLoadingButton) = (r2v2 com.xpinc.soma.buttons.SomaLoadingButton), (r2v11 com.xpinc.soma.buttons.SomaLoadingButton) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.stock.services.databinding.TermoCheckboxIncludeBinding IsEnabledMessageCompanion(android.view.View r11) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.databinding.TermoCheckboxIncludeBinding.WakelockPlusApi
            int r1 = r1 + 113
            int r2 = r1 % 128
            br.com.xpinc.stock.services.databinding.TermoCheckboxIncludeBinding.ToggleMessage = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1d
            int r1 = br.com.xpinc.stock.services.R.id.IsEnabledMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            com.xpinc.soma.buttons.SomaLoadingButton r2 = (com.xpinc.soma.buttons.SomaLoadingButton) r2
            r3 = 65
            int r3 = r3 / 0
            if (r2 == 0) goto L89
            goto L27
        L1d:
            int r1 = br.com.xpinc.stock.services.R.id.IsEnabledMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            com.xpinc.soma.buttons.SomaLoadingButton r2 = (com.xpinc.soma.buttons.SomaLoadingButton) r2
            if (r2 == 0) goto L89
        L27:
            r5 = r2
            int r1 = br.com.xpinc.stock.services.R.id.WakelockPlusApi
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r6 = r2
            com.xpinc.soma.toggles.SomaCheckBox r6 = (com.xpinc.soma.toggles.SomaCheckBox) r6
            if (r6 == 0) goto L89
            int r1 = br.com.xpinc.stock.services.databinding.TermoCheckboxIncludeBinding.ToggleMessage
            int r1 = r1 + 79
            int r2 = r1 % 128
            br.com.xpinc.stock.services.databinding.TermoCheckboxIncludeBinding.WakelockPlusApi = r2
            int r1 = r1 % r0
            int r1 = br.com.xpinc.stock.services.R.id.WakelockPlusApiCompanionExternalSyntheticLambda1
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r7 = r2
            androidx.constraintlayout.widget.ConstraintLayout r7 = (androidx.constraintlayout.widget.ConstraintLayout) r7
            if (r7 == 0) goto L89
            int r1 = br.com.xpinc.stock.services.databinding.TermoCheckboxIncludeBinding.WakelockPlusApi
            int r1 = r1 + 11
            int r2 = r1 % 128
            br.com.xpinc.stock.services.databinding.TermoCheckboxIncludeBinding.ToggleMessage = r2
            int r1 = r1 % r0
            int r1 = br.com.xpinc.stock.services.R.id.ICustomTabsCallbackStubProxy
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r8 = r2
            com.xpinc.soma.typography.LinkText r8 = (com.xpinc.soma.typography.LinkText) r8
            if (r8 == 0) goto L89
            int r1 = br.com.xpinc.stock.services.databinding.TermoCheckboxIncludeBinding.WakelockPlusApi
            int r1 = r1 + 89
            int r2 = r1 % 128
            br.com.xpinc.stock.services.databinding.TermoCheckboxIncludeBinding.ToggleMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L7c
            r9 = r11
            androidx.constraintlayout.widget.ConstraintLayout r9 = (androidx.constraintlayout.widget.ConstraintLayout) r9
            int r1 = br.com.xpinc.stock.services.R.id.ITrustedWebActivityCallbackStubProxy
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r10 = r0
            com.xpinc.soma.typography.SomaTextView r10 = (com.xpinc.soma.typography.SomaTextView) r10
            if (r10 == 0) goto L89
            br.com.xpinc.stock.services.databinding.TermoCheckboxIncludeBinding r11 = new br.com.xpinc.stock.services.databinding.TermoCheckboxIncludeBinding
            r3 = r11
            r4 = r9
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            return r11
        L7c:
            r0 = r11
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            int r0 = br.com.xpinc.stock.services.R.id.ITrustedWebActivityCallbackStubProxy
            android.view.View r11 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r0)
            com.xpinc.soma.typography.SomaTextView r11 = (com.xpinc.soma.typography.SomaTextView) r11
            r11 = 0
            throw r11
        L89:
            android.content.res.Resources r11 = r11.getResources()
            java.lang.String r11 = r11.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r11 = r1.concat(r11)
            r0.<init>(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.databinding.TermoCheckboxIncludeBinding.IsEnabledMessageCompanion(android.view.View):br.com.xpinc.stock.services.databinding.TermoCheckboxIncludeBinding");
    }

    private ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 19;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.WakelockPlusApiCompanion;
        int i5 = i2 + 19;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
