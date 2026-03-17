package br.com.xpinc.stock.services.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.stock.services.R;
import com.xpinc.soma.toggles.SomaRadioButton;

/* JADX INFO: loaded from: classes4.dex */
public final class CancellationReasonsItemBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final ConstraintLayout ColorUtils;
    public final SomaRadioButton ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessage = IsEnabledMessage();
        if (i3 == 0) {
            int i4 = 27 / 0;
        }
        return constraintLayoutIsEnabledMessage;
    }

    private CancellationReasonsItemBinding(ConstraintLayout constraintLayout, SomaRadioButton somaRadioButton) {
        this.ColorUtils = constraintLayout;
        this.ColorUtilsCompanion = somaRadioButton;
    }

    public static CancellationReasonsItemBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 91;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.layout.IsEnabledMessageCompanion;
            z = true;
        } else {
            i = R.layout.IsEnabledMessageCompanion;
            z = false;
        }
        CancellationReasonsItemBinding cancellationReasonsItemBindingFlutterError = FlutterError(layoutInflater.inflate(i, viewGroup, z));
        int i4 = IsEnabledMessage + 47;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return cancellationReasonsItemBindingFlutterError;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0037, code lost:
    
        if ((r4 % 2) != 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0039, code lost:
    
        r4 = 31 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003d, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0051, code lost:
    
        throw new java.lang.NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r1)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001a, code lost:
    
        if (r2 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0025, code lost:
    
        if (r2 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        r1 = new br.com.xpinc.stock.services.databinding.CancellationReasonsItemBinding((androidx.constraintlayout.widget.ConstraintLayout) r4, r2);
        r4 = br.com.xpinc.stock.services.databinding.CancellationReasonsItemBinding.FlutterError + 3;
        br.com.xpinc.stock.services.databinding.CancellationReasonsItemBinding.IsEnabledMessage = r4 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.stock.services.databinding.CancellationReasonsItemBinding FlutterError(android.view.View r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.databinding.CancellationReasonsItemBinding.IsEnabledMessage
            int r1 = r1 + 87
            int r2 = r1 % 128
            br.com.xpinc.stock.services.databinding.CancellationReasonsItemBinding.FlutterError = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1d
            int r1 = br.com.xpinc.stock.services.R.id.IEngagementSignalsCallbackStub
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            com.xpinc.soma.toggles.SomaRadioButton r2 = (com.xpinc.soma.toggles.SomaRadioButton) r2
            r3 = 32
            int r3 = r3 / 0
            if (r2 == 0) goto L3e
            goto L27
        L1d:
            int r1 = br.com.xpinc.stock.services.R.id.IEngagementSignalsCallbackStub
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r4, r1)
            com.xpinc.soma.toggles.SomaRadioButton r2 = (com.xpinc.soma.toggles.SomaRadioButton) r2
            if (r2 == 0) goto L3e
        L27:
            br.com.xpinc.stock.services.databinding.CancellationReasonsItemBinding r1 = new br.com.xpinc.stock.services.databinding.CancellationReasonsItemBinding
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r1.<init>(r4, r2)
            int r4 = br.com.xpinc.stock.services.databinding.CancellationReasonsItemBinding.FlutterError
            int r4 = r4 + 3
            int r2 = r4 % 128
            br.com.xpinc.stock.services.databinding.CancellationReasonsItemBinding.IsEnabledMessage = r2
            int r4 = r4 % r0
            if (r4 != 0) goto L3d
            r4 = 31
            int r4 = r4 / 0
        L3d:
            return r1
        L3e:
            android.content.res.Resources r4 = r4.getResources()
            java.lang.String r4 = r4.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r4 = r1.concat(r4)
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.databinding.CancellationReasonsItemBinding.FlutterError(android.view.View):br.com.xpinc.stock.services.databinding.CancellationReasonsItemBinding");
    }

    public final ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 105;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.ColorUtils;
        int i5 = i2 + 9;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
