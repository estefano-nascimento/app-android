package br.com.xpinc.credit.rotativeloan.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.credit.rotativeloan.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanPaymentResumeDetailItemBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int WakelockPlusApi = 1;
    private final ConstraintLayout ColorUtils;
    public final SomaTextView FlutterError;
    public final View IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        ConstraintLayout constraintLayoutFlutterError;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            constraintLayoutFlutterError = FlutterError();
            int i3 = 3 / 0;
        } else {
            constraintLayoutFlutterError = FlutterError();
        }
        int i4 = ColorUtilsCompanion + 125;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutFlutterError;
    }

    private RotativeLoanPaymentResumeDetailItemBinding(ConstraintLayout constraintLayout, SomaTextView somaTextView, SomaTextView somaTextView2, View view) {
        this.ColorUtils = constraintLayout;
        this.IsEnabledMessageCompanion = somaTextView;
        this.FlutterError = somaTextView2;
        this.IsEnabledMessage = view;
    }

    public static RotativeLoanPaymentResumeDetailItemBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanPaymentResumeDetailItemBinding rotativeLoanPaymentResumeDetailItemBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(R.layout.ICustomTabsServiceStubProxy, viewGroup, false));
        int i4 = ColorUtilsCompanion + 67;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanPaymentResumeDetailItemBindingColorUtilsCompanion;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r2
      0x0027: PHI (r2v3 com.xpinc.soma.typography.SomaTextView) = (r2v2 com.xpinc.soma.typography.SomaTextView), (r2v6 com.xpinc.soma.typography.SomaTextView) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanPaymentResumeDetailItemBinding ColorUtilsCompanion(android.view.View r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanPaymentResumeDetailItemBinding.WakelockPlusApi
            int r1 = r1 + 67
            int r2 = r1 % 128
            br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanPaymentResumeDetailItemBinding.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1d
            int r1 = br.com.xpinc.credit.rotativeloan.R.id.ITrustedWebActivityService
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            com.xpinc.soma.typography.SomaTextView r2 = (com.xpinc.soma.typography.SomaTextView) r2
            r3 = 10
            int r3 = r3 / 0
            if (r2 == 0) goto L4a
            goto L27
        L1d:
            int r1 = br.com.xpinc.credit.rotativeloan.R.id.ITrustedWebActivityService
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            com.xpinc.soma.typography.SomaTextView r2 = (com.xpinc.soma.typography.SomaTextView) r2
            if (r2 == 0) goto L4a
        L27:
            int r1 = br.com.xpinc.credit.rotativeloan.R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            com.xpinc.soma.typography.SomaTextView r3 = (com.xpinc.soma.typography.SomaTextView) r3
            if (r3 == 0) goto L4a
            int r1 = br.com.xpinc.credit.rotativeloan.R.id.MediaBrowserCompatMediaBrowserServiceCallbackImpl
            android.view.View r4 = androidx.viewbinding.ViewBindings.findChildViewById(r5, r1)
            if (r4 == 0) goto L4a
            br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanPaymentResumeDetailItemBinding r1 = new br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanPaymentResumeDetailItemBinding
            androidx.constraintlayout.widget.ConstraintLayout r5 = (androidx.constraintlayout.widget.ConstraintLayout) r5
            r1.<init>(r5, r2, r3, r4)
            int r5 = br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanPaymentResumeDetailItemBinding.WakelockPlusApi
            int r5 = r5 + 93
            int r2 = r5 % 128
            br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanPaymentResumeDetailItemBinding.ColorUtilsCompanion = r2
            int r5 = r5 % r0
            return r1
        L4a:
            android.content.res.Resources r5 = r5.getResources()
            java.lang.String r5 = r5.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r5 = r1.concat(r5)
            r0.<init>(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanPaymentResumeDetailItemBinding.ColorUtilsCompanion(android.view.View):br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanPaymentResumeDetailItemBinding");
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 13;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.ColorUtils;
        int i5 = i2 + 77;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return constraintLayout;
        }
        throw null;
    }
}
