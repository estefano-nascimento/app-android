package br.com.xpinc.credit.rotativeloan.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.credit.rotativeloan.R;
import com.xpinc.soma.cells.cell.SomaCell;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanAutomaticPaymentItemBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final ConstraintLayout ColorUtils;
    public final SomaCell IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private RotativeLoanAutomaticPaymentItemBinding(ConstraintLayout constraintLayout, SomaCell somaCell) {
        this.ColorUtils = constraintLayout;
        this.IsEnabledMessage = somaCell;
    }

    public static RotativeLoanAutomaticPaymentItemBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanAutomaticPaymentItemBinding rotativeLoanAutomaticPaymentItemBindingFlutterError = FlutterError(layoutInflater.inflate(R.layout._CREATION, viewGroup, false));
        int i4 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 43 / 0;
        }
        return rotativeLoanAutomaticPaymentItemBindingFlutterError;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0019, code lost:
    
        if (r2 != null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0024, code lost:
    
        if (r2 != null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0026, code lost:
    
        r1 = new br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanAutomaticPaymentItemBinding((androidx.constraintlayout.widget.ConstraintLayout) r4, r2);
        r4 = br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanAutomaticPaymentItemBinding.IsEnabledMessageCompanion + 51;
        br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanAutomaticPaymentItemBinding.ColorUtilsCompanion = r4 % 128;
        r4 = r4 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0036, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004a, code lost:
    
        throw new java.lang.NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r1)));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanAutomaticPaymentItemBinding FlutterError(android.view.View r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanAutomaticPaymentItemBinding.ColorUtilsCompanion
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanAutomaticPaymentItemBinding.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1c
            int r1 = br.com.xpinc.credit.rotativeloan.R.id.ITrustedWebActivityCallback
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            com.xpinc.soma.cells.cell.SomaCell r2 = (com.xpinc.soma.cells.cell.SomaCell) r2
            r3 = 6
            int r3 = r3 / 0
            if (r2 == 0) goto L37
            goto L26
        L1c:
            int r1 = br.com.xpinc.credit.rotativeloan.R.id.ITrustedWebActivityCallback
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            com.xpinc.soma.cells.cell.SomaCell r2 = (com.xpinc.soma.cells.cell.SomaCell) r2
            if (r2 == 0) goto L37
        L26:
            br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanAutomaticPaymentItemBinding r1 = new br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanAutomaticPaymentItemBinding
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r1.<init>(r4, r2)
            int r4 = br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanAutomaticPaymentItemBinding.IsEnabledMessageCompanion
            int r4 = r4 + 51
            int r2 = r4 % 128
            br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanAutomaticPaymentItemBinding.ColorUtilsCompanion = r2
            int r4 = r4 % r0
            return r1
        L37:
            android.content.res.Resources r4 = r4.getResources()
            java.lang.String r4 = r4.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r4 = r1.concat(r4)
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanAutomaticPaymentItemBinding.FlutterError(android.view.View):br.com.xpinc.credit.rotativeloan.databinding.RotativeLoanAutomaticPaymentItemBinding");
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayout = this.ColorUtils;
        if (i3 != 0) {
            int i4 = 8 / 0;
        }
        return constraintLayout;
    }
}
