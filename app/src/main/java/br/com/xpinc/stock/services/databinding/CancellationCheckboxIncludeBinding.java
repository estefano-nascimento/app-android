package br.com.xpinc.stock.services.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.toggles.SomaCheckBox;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class CancellationCheckboxIncludeBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;
    public final SomaCheckBox ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final SomaLoadingButton IsEnabledMessageCompanion;
    private final ConstraintLayout WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 31;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = WakelockPlusApi + 83;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutIsEnabledMessage;
    }

    private CancellationCheckboxIncludeBinding(ConstraintLayout constraintLayout, SomaLoadingButton somaLoadingButton, SomaCheckBox somaCheckBox, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, SomaTextView somaTextView) {
        this.WakelockPlusApiCompanion = constraintLayout;
        this.IsEnabledMessageCompanion = somaLoadingButton;
        this.ColorUtils = somaCheckBox;
        this.ColorUtilsCompanion = constraintLayout2;
        this.FlutterError = constraintLayout3;
        this.IsEnabledMessage = somaTextView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0058, code lost:
    
        if (r3 != null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0066, code lost:
    
        if (r3 != null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0068, code lost:
    
        r8 = r1;
        r10 = new br.com.xpinc.stock.services.databinding.CancellationCheckboxIncludeBinding(r8, r5, r6, r7, r8, r3);
        r1 = br.com.xpinc.stock.services.databinding.CancellationCheckboxIncludeBinding.Messages_gKt + 67;
        br.com.xpinc.stock.services.databinding.CancellationCheckboxIncludeBinding.WakelockPlusApi = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007a, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007b, code lost:
    
        r1 = r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r2
      0x0027: PHI (r2v3 com.xpinc.soma.buttons.SomaLoadingButton) = (r2v2 com.xpinc.soma.buttons.SomaLoadingButton), (r2v12 com.xpinc.soma.buttons.SomaLoadingButton) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.stock.services.databinding.CancellationCheckboxIncludeBinding IsEnabledMessage(android.view.View r10) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.databinding.CancellationCheckboxIncludeBinding.WakelockPlusApi
            int r1 = r1 + 49
            int r2 = r1 % 128
            br.com.xpinc.stock.services.databinding.CancellationCheckboxIncludeBinding.Messages_gKt = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L1d
            int r1 = br.com.xpinc.stock.services.R.id.IsEnabledMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            com.xpinc.soma.buttons.SomaLoadingButton r2 = (com.xpinc.soma.buttons.SomaLoadingButton) r2
            r3 = 16
            int r3 = r3 / 0
            if (r2 == 0) goto L7c
            goto L27
        L1d:
            int r1 = br.com.xpinc.stock.services.R.id.IsEnabledMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            com.xpinc.soma.buttons.SomaLoadingButton r2 = (com.xpinc.soma.buttons.SomaLoadingButton) r2
            if (r2 == 0) goto L7c
        L27:
            r5 = r2
            int r1 = br.com.xpinc.stock.services.R.id.WakelockPlusApi
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            r6 = r2
            com.xpinc.soma.toggles.SomaCheckBox r6 = (com.xpinc.soma.toggles.SomaCheckBox) r6
            if (r6 == 0) goto L7c
            int r1 = br.com.xpinc.stock.services.R.id.WakelockPlusApiCompanionExternalSyntheticLambda1
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            r7 = r2
            androidx.constraintlayout.widget.ConstraintLayout r7 = (androidx.constraintlayout.widget.ConstraintLayout) r7
            if (r7 == 0) goto L7c
            int r1 = br.com.xpinc.stock.services.databinding.CancellationCheckboxIncludeBinding.Messages_gKt
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xpinc.stock.services.databinding.CancellationCheckboxIncludeBinding.WakelockPlusApi = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L5b
            r1 = r10
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
            int r2 = br.com.xpinc.stock.services.R.id.ITrustedWebActivityServiceDefault
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r2)
            com.xpinc.soma.typography.SomaTextView r3 = (com.xpinc.soma.typography.SomaTextView) r3
            r4 = 17
            int r4 = r4 / 0
            if (r3 == 0) goto L7b
            goto L68
        L5b:
            r1 = r10
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
            int r2 = br.com.xpinc.stock.services.R.id.ITrustedWebActivityServiceDefault
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r2)
            com.xpinc.soma.typography.SomaTextView r3 = (com.xpinc.soma.typography.SomaTextView) r3
            if (r3 == 0) goto L7b
        L68:
            r8 = r1
            r9 = r3
            br.com.xpinc.stock.services.databinding.CancellationCheckboxIncludeBinding r10 = new br.com.xpinc.stock.services.databinding.CancellationCheckboxIncludeBinding
            r3 = r10
            r4 = r8
            r3.<init>(r4, r5, r6, r7, r8, r9)
            int r1 = br.com.xpinc.stock.services.databinding.CancellationCheckboxIncludeBinding.Messages_gKt
            int r1 = r1 + 67
            int r2 = r1 % 128
            br.com.xpinc.stock.services.databinding.CancellationCheckboxIncludeBinding.WakelockPlusApi = r2
            int r1 = r1 % r0
            return r10
        L7b:
            r1 = r2
        L7c:
            android.content.res.Resources r10 = r10.getResources()
            java.lang.String r10 = r10.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r10 = r1.concat(r10)
            r0.<init>(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.databinding.CancellationCheckboxIncludeBinding.IsEnabledMessage(android.view.View):br.com.xpinc.stock.services.databinding.CancellationCheckboxIncludeBinding");
    }

    private ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 33;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.WakelockPlusApiCompanion;
        int i5 = i2 + 121;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 60 / 0;
        }
        return constraintLayout;
    }
}
