package br.com.xpinc.credit.rotativeloan.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.credit.network.databinding.CreditNetworkCommonErrorViewBinding;
import br.com.xpinc.credit.rotativeloan.R;
import com.google.android.material.card.MaterialCardView;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.inputs.SomaTransactions;
import com.xpinc.soma.progress.SomaProgressView;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityRotativeLoanPaymentPartialBinding implements ViewBinding {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final SomaButton ColorUtils;
    public final SomaProgressView ColorUtilsCompanion;
    public final MaterialCardView FlutterError;
    public final CreditNetworkCommonErrorViewBinding IsEnabledMessage;
    public final ConstraintLayout IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    private final ConstraintLayout ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;
    public final SomaToolbar WakelockPlusApi;
    public final SomaTransactions WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        if (i3 == 0) {
            int i4 = 80 / 0;
        }
        return constraintLayoutIsEnabledMessageCompanion;
    }

    private ActivityRotativeLoanPaymentPartialBinding(ConstraintLayout constraintLayout, SomaButton somaButton, MaterialCardView materialCardView, CreditNetworkCommonErrorViewBinding creditNetworkCommonErrorViewBinding, SomaProgressView somaProgressView, ConstraintLayout constraintLayout2, SomaTextView somaTextView, SomaTextView somaTextView2, SomaToolbar somaToolbar, SomaTransactions somaTransactions) {
        this.ToggleMessage = constraintLayout;
        this.ColorUtils = somaButton;
        this.FlutterError = materialCardView;
        this.IsEnabledMessage = creditNetworkCommonErrorViewBinding;
        this.ColorUtilsCompanion = somaProgressView;
        this.IsEnabledMessageCompanion = constraintLayout2;
        this.ToggleMessageCompanion = somaTextView;
        this.Messages_gKt = somaTextView2;
        this.WakelockPlusApi = somaToolbar;
        this.WakelockPlusApiCompanion = somaTransactions;
    }

    public static ActivityRotativeLoanPaymentPartialBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(layoutInflater);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ActivityRotativeLoanPaymentPartialBinding activityRotativeLoanPaymentPartialBindingIsEnabledMessage = IsEnabledMessage(layoutInflater);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        int i4 = i3 % 2;
        return activityRotativeLoanPaymentPartialBindingIsEnabledMessage;
    }

    private static ActivityRotativeLoanPaymentPartialBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.WakelockPlusApiCompanioncodec2;
            z = true;
        } else {
            i = R.layout.WakelockPlusApiCompanioncodec2;
            z = false;
        }
        return FlutterError(layoutInflater.inflate(i, (ViewGroup) null, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r2
      0x0027: PHI (r2v3 com.xpinc.soma.buttons.SomaButton) = (r2v2 com.xpinc.soma.buttons.SomaButton), (r2v11 com.xpinc.soma.buttons.SomaButton) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanPaymentPartialBinding FlutterError(android.view.View r14) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanPaymentPartialBinding.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r1 = r1 + 91
            int r2 = r1 % 128
            br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanPaymentPartialBinding.WakelockPlusApiCompanionExternalSyntheticLambda0 = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1d
            int r1 = br.com.xpinc.credit.rotativeloan.R.id.FlutterError
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r14, r1)
            com.xpinc.soma.buttons.SomaButton r2 = (com.xpinc.soma.buttons.SomaButton) r2
            r3 = 86
            int r3 = r3 / 0
            if (r2 == 0) goto La3
            goto L27
        L1d:
            int r1 = br.com.xpinc.credit.rotativeloan.R.id.FlutterError
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r14, r1)
            com.xpinc.soma.buttons.SomaButton r2 = (com.xpinc.soma.buttons.SomaButton) r2
            if (r2 == 0) goto La3
        L27:
            r5 = r2
            int r1 = br.com.xpinc.credit.rotativeloan.R.id.WakelockPlusApiCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r14, r1)
            r6 = r2
            com.google.android.material.card.MaterialCardView r6 = (com.google.android.material.card.MaterialCardView) r6
            if (r6 == 0) goto La3
            int r1 = br.com.xpinc.credit.rotativeloan.R.id.ICustomTabsService_Parcel
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r14, r1)
            if (r2 == 0) goto La3
            br.com.xpinc.credit.network.databinding.CreditNetworkCommonErrorViewBinding r7 = br.com.xpinc.credit.network.databinding.CreditNetworkCommonErrorViewBinding.IsEnabledMessage(r2)
            int r1 = br.com.xpinc.credit.rotativeloan.R.id.AudioAttributesCompatParcelizer
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r14, r1)
            r8 = r2
            com.xpinc.soma.progress.SomaProgressView r8 = (com.xpinc.soma.progress.SomaProgressView) r8
            if (r8 == 0) goto La3
            int r1 = br.com.xpinc.credit.rotativeloan.R.id.MediaBrowserCompatMediaBrowserImplApi213
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r14, r1)
            r9 = r2
            androidx.constraintlayout.widget.ConstraintLayout r9 = (androidx.constraintlayout.widget.ConstraintLayout) r9
            if (r9 == 0) goto La3
            int r1 = br.com.xpinc.credit.rotativeloan.R.id.MediaBrowserCompatMediaBrowserImplApi216
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r14, r1)
            r10 = r2
            com.xpinc.soma.typography.SomaTextView r10 = (com.xpinc.soma.typography.SomaTextView) r10
            if (r10 == 0) goto La3
            int r1 = br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanPaymentPartialBinding.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r1 = r1 + 51
            int r2 = r1 % 128
            br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanPaymentPartialBinding.WakelockPlusApiCompanionExternalSyntheticLambda0 = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L96
            int r1 = br.com.xpinc.credit.rotativeloan.R.id.MediaBrowserCompatMediaBrowserImplApi217
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r14, r1)
            r11 = r0
            com.xpinc.soma.typography.SomaTextView r11 = (com.xpinc.soma.typography.SomaTextView) r11
            if (r11 == 0) goto La3
            int r1 = br.com.xpinc.credit.rotativeloan.R.id.MediaBrowserCompatMediaBrowserImplBase3
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r14, r1)
            r12 = r0
            com.xpinc.soma.toolbar.SomaToolbar r12 = (com.xpinc.soma.toolbar.SomaToolbar) r12
            if (r12 == 0) goto La3
            int r1 = br.com.xpinc.credit.rotativeloan.R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection1
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r14, r1)
            r13 = r0
            com.xpinc.soma.inputs.SomaTransactions r13 = (com.xpinc.soma.inputs.SomaTransactions) r13
            if (r13 == 0) goto La3
            br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanPaymentPartialBinding r0 = new br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanPaymentPartialBinding
            r4 = r14
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r0
        L96:
            int r0 = br.com.xpinc.credit.rotativeloan.R.id.MediaBrowserCompatMediaBrowserImplApi217
            android.view.View r14 = androidx.viewbinding.ViewBindings.findChildViewById(r14, r0)
            com.xpinc.soma.typography.SomaTextView r14 = (com.xpinc.soma.typography.SomaTextView) r14
            r14 = 0
            r14.hashCode()
            throw r14
        La3:
            android.content.res.Resources r14 = r14.getResources()
            java.lang.String r14 = r14.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r14 = r1.concat(r14)
            r0.<init>(r14)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanPaymentPartialBinding.FlutterError(android.view.View):br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanPaymentPartialBinding");
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 41;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.ToggleMessage;
        int i5 = i3 + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 92 / 0;
        }
        return constraintLayout;
    }
}
