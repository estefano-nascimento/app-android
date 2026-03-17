package br.com.xpinc.credit.rotativeloan.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.credit.network.databinding.CreditNetworkCommonErrorViewBinding;
import br.com.xpinc.credit.rotativeloan.R;
import com.xpinc.soma.progress.SomaProgressView;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityRotativeLoanContractsDetailsBinding implements ViewBinding {
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;
    public final CreditNetworkCommonErrorViewBinding ColorUtils;
    public final SomaProgressView ColorUtilsCompanion;
    public final LinearLayoutCompat FlutterError;
    public final NestedScrollView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    private final ConstraintLayout ToggleMessage;
    public final SomaTextView WakelockPlusApi;
    public final SomaToolbar WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 85;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = Messages_gKt + 71;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return constraintLayoutIsEnabledMessage;
        }
        throw null;
    }

    private ActivityRotativeLoanContractsDetailsBinding(ConstraintLayout constraintLayout, CreditNetworkCommonErrorViewBinding creditNetworkCommonErrorViewBinding, NestedScrollView nestedScrollView, LinearLayoutCompat linearLayoutCompat, SomaProgressView somaProgressView, SomaTextView somaTextView, SomaTextView somaTextView2, SomaToolbar somaToolbar) {
        this.ToggleMessage = constraintLayout;
        this.ColorUtils = creditNetworkCommonErrorViewBinding;
        this.IsEnabledMessage = nestedScrollView;
        this.FlutterError = linearLayoutCompat;
        this.ColorUtilsCompanion = somaProgressView;
        this.IsEnabledMessageCompanion = somaTextView;
        this.WakelockPlusApi = somaTextView2;
        this.WakelockPlusApiCompanion = somaToolbar;
    }

    public static ActivityRotativeLoanContractsDetailsBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 87;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ActivityRotativeLoanContractsDetailsBinding activityRotativeLoanContractsDetailsBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater);
        int i4 = Messages_gKt + 61;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return activityRotativeLoanContractsDetailsBindingColorUtilsCompanion;
    }

    private static ActivityRotativeLoanContractsDetailsBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ActivityRotativeLoanContractsDetailsBinding activityRotativeLoanContractsDetailsBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater.inflate(R.layout.FlutterError, (ViewGroup) null, false));
        int i4 = Messages_gKt + 115;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return activityRotativeLoanContractsDetailsBindingIsEnabledMessageCompanion;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0077 A[PHI: r0
      0x0077: PHI (r0v3 com.xpinc.soma.typography.SomaTextView) = (r0v2 com.xpinc.soma.typography.SomaTextView), (r0v7 com.xpinc.soma.typography.SomaTextView) binds: [B:23:0x0075, B:20:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023 A[PHI: r2
      0x0023: PHI (r2v2 android.view.View) = (r2v1 android.view.View), (r2v10 android.view.View) binds: [B:8:0x0021, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanContractsDetailsBinding IsEnabledMessageCompanion(android.view.View r12) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanContractsDetailsBinding.Messages_gKt
            int r1 = r1 + 117
            int r2 = r1 % 128
            br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanContractsDetailsBinding.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1b
            int r1 = br.com.xpinc.credit.rotativeloan.R.id.ICustomTabsService_Parcel
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            r3 = 99
            int r3 = r3 / 0
            if (r2 == 0) goto L8d
            goto L23
        L1b:
            int r1 = br.com.xpinc.credit.rotativeloan.R.id.ICustomTabsService_Parcel
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            if (r2 == 0) goto L8d
        L23:
            br.com.xpinc.credit.network.databinding.CreditNetworkCommonErrorViewBinding r5 = br.com.xpinc.credit.network.databinding.CreditNetworkCommonErrorViewBinding.IsEnabledMessage(r2)
            int r1 = br.com.xpinc.credit.rotativeloan.R.id.ITrustedWebActivityServiceDefault
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            r6 = r2
            androidx.core.widget.NestedScrollView r6 = (androidx.core.widget.NestedScrollView) r6
            if (r6 == 0) goto L8d
            int r1 = br.com.xpinc.credit.rotativeloan.R.id.ITrustedWebActivityServiceStubProxy
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            r7 = r2
            androidx.appcompat.widget.LinearLayoutCompat r7 = (androidx.appcompat.widget.LinearLayoutCompat) r7
            if (r7 == 0) goto L8d
            int r1 = br.com.xpinc.credit.rotativeloan.R.id.AudioAttributesCompatParcelizer
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            r8 = r2
            com.xpinc.soma.progress.SomaProgressView r8 = (com.xpinc.soma.progress.SomaProgressView) r8
            if (r8 == 0) goto L8d
            int r1 = br.com.xpinc.credit.rotativeloan.R.id.MediaBrowserCompatMediaBrowserImplBase
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            r9 = r2
            com.xpinc.soma.typography.SomaTextView r9 = (com.xpinc.soma.typography.SomaTextView) r9
            if (r9 == 0) goto L8d
            int r1 = br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanContractsDetailsBinding.ToggleMessageCompanion
            int r1 = r1 + 47
            int r2 = r1 % 128
            br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanContractsDetailsBinding.Messages_gKt = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L6d
            int r1 = br.com.xpinc.credit.rotativeloan.R.id.MediaBrowserCompatMediaBrowserImplBase1
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            com.xpinc.soma.typography.SomaTextView r0 = (com.xpinc.soma.typography.SomaTextView) r0
            r2 = 68
            int r2 = r2 / 0
            if (r0 == 0) goto L8d
            goto L77
        L6d:
            int r1 = br.com.xpinc.credit.rotativeloan.R.id.MediaBrowserCompatMediaBrowserImplBase1
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            com.xpinc.soma.typography.SomaTextView r0 = (com.xpinc.soma.typography.SomaTextView) r0
            if (r0 == 0) goto L8d
        L77:
            r10 = r0
            int r1 = br.com.xpinc.credit.rotativeloan.R.id.MediaBrowserCompatMediaBrowserImplBase3
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            r11 = r0
            com.xpinc.soma.toolbar.SomaToolbar r11 = (com.xpinc.soma.toolbar.SomaToolbar) r11
            if (r11 == 0) goto L8d
            br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanContractsDetailsBinding r0 = new br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanContractsDetailsBinding
            r4 = r12
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
        L8d:
            android.content.res.Resources r12 = r12.getResources()
            java.lang.String r12 = r12.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r12 = r1.concat(r12)
            r0.<init>(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanContractsDetailsBinding.IsEnabledMessageCompanion(android.view.View):br.com.xpinc.credit.rotativeloan.databinding.ActivityRotativeLoanContractsDetailsBinding");
    }

    public final ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 11;
        ToggleMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        ConstraintLayout constraintLayout = this.ToggleMessage;
        int i4 = i2 + 7;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return constraintLayout;
        }
        obj.hashCode();
        throw null;
    }
}
