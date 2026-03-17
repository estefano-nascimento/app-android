package br.com.xpinc.credit.rotativeloan.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.credit.rotativeloan.R;
import com.xpinc.soma.toggles.SomaCheckBox;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanActivationTermsCheckboxItemBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    public final SomaTextView ColorUtilsCompanion;
    public final SomaCheckBox IsEnabledMessage;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private RotativeLoanActivationTermsCheckboxItemBinding(ConstraintLayout constraintLayout, SomaCheckBox somaCheckBox, SomaTextView somaTextView) {
        this.IsEnabledMessageCompanion = constraintLayout;
        this.IsEnabledMessage = somaCheckBox;
        this.ColorUtilsCompanion = somaTextView;
    }

    public static RotativeLoanActivationTermsCheckboxItemBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanActivationTermsCheckboxItemBinding rotativeLoanActivationTermsCheckboxItemBindingFlutterError = FlutterError(layoutInflater.inflate(R.layout.ICustomTabsCallback, viewGroup, false));
        int i4 = ColorUtils + 33;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanActivationTermsCheckboxItemBindingFlutterError;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0027 A[PHI: r2
      0x0027: PHI (r2v3 com.xpinc.soma.toggles.SomaCheckBox) = (r2v2 com.xpinc.soma.toggles.SomaCheckBox), (r2v6 com.xpinc.soma.toggles.SomaCheckBox) binds: [B:23:0x0025, B:20:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanActivationTermsCheckboxItemBinding FlutterError(android.view.View r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanActivationTermsCheckboxItemBinding.ColorUtils
            int r1 = r1 + 87
            int r2 = r1 % 128
            br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanActivationTermsCheckboxItemBinding.FlutterError = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1d
            int r1 = br.com.xpinc.credit.rotativeloan.R.id.WakelockPlusApiCompanionExternalSyntheticLambda1
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            com.xpinc.soma.toggles.SomaCheckBox r2 = (com.xpinc.soma.toggles.SomaCheckBox) r2
            r3 = 83
            int r3 = r3 / 0
            if (r2 == 0) goto L42
            goto L27
        L1d:
            int r1 = br.com.xpinc.credit.rotativeloan.R.id.WakelockPlusApiCompanionExternalSyntheticLambda1
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            com.xpinc.soma.toggles.SomaCheckBox r2 = (com.xpinc.soma.toggles.SomaCheckBox) r2
            if (r2 == 0) goto L42
        L27:
            int r1 = br.com.xpinc.credit.rotativeloan.R.id.MediaBrowserCompatMediaBrowserImplApi26
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            com.xpinc.soma.typography.SomaTextView r3 = (com.xpinc.soma.typography.SomaTextView) r3
            if (r3 == 0) goto L42
            br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanActivationTermsCheckboxItemBinding r1 = new br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanActivationTermsCheckboxItemBinding
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r1.<init>(r4, r2, r3)
            int r4 = br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanActivationTermsCheckboxItemBinding.FlutterError
            int r4 = r4 + 21
            int r2 = r4 % 128
            br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanActivationTermsCheckboxItemBinding.ColorUtils = r2
            int r4 = r4 % r0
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
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanActivationTermsCheckboxItemBinding.FlutterError(android.view.View):br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanActivationTermsCheckboxItemBinding");
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 105;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        ConstraintLayout constraintLayout = this.IsEnabledMessageCompanion;
        int i4 = i2 + 79;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayout;
        }
        obj.hashCode();
        throw null;
    }
}
