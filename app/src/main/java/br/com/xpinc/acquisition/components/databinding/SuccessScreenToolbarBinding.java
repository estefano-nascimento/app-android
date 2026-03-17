package br.com.xpinc.acquisition.components.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.acquisition.components.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class SuccessScreenToolbarBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int WakelockPlusApi = 1;
    public final ImageView ColorUtils;
    private final ConstraintLayout FlutterError;
    public final ImageView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        ConstraintLayout constraintLayoutColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
            int i3 = 83 / 0;
        } else {
            constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        }
        int i4 = WakelockPlusApi + 107;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtilsCompanion;
    }

    private SuccessScreenToolbarBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, SomaTextView somaTextView) {
        this.FlutterError = constraintLayout;
        this.ColorUtils = imageView;
        this.IsEnabledMessage = imageView2;
        this.IsEnabledMessageCompanion = somaTextView;
    }

    public static SuccessScreenToolbarBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        WakelockPlusApi = i2 % 128;
        View viewInflate = i2 % 2 == 0 ? layoutInflater.inflate(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda1, viewGroup, false) : layoutInflater.inflate(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda1, viewGroup, false);
        viewGroup.addView(viewInflate);
        return ColorUtilsCompanion(viewInflate);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0042, code lost:
    
        if (r4 != null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
    
        if (r4 != null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004f, code lost:
    
        r1 = new br.com.xpinc.acquisition.components.databinding.SuccessScreenToolbarBinding((androidx.constraintlayout.widget.ConstraintLayout) r6, r2, r3, r4);
        r6 = br.com.xpinc.acquisition.components.databinding.SuccessScreenToolbarBinding.ColorUtilsCompanion + 5;
        br.com.xpinc.acquisition.components.databinding.SuccessScreenToolbarBinding.WakelockPlusApi = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005f, code lost:
    
        if ((r6 % 2) != 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0061, code lost:
    
        r6 = 85 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0065, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.acquisition.components.databinding.SuccessScreenToolbarBinding ColorUtilsCompanion(android.view.View r6) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.components.databinding.SuccessScreenToolbarBinding.ColorUtilsCompanion
            int r1 = r1 + 115
            int r2 = r1 % 128
            br.com.xpinc.acquisition.components.databinding.SuccessScreenToolbarBinding.WakelockPlusApi = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L7a
            int r1 = br.com.xpinc.acquisition.components.R.id.FlutterError
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r6, r1)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            if (r2 == 0) goto L66
            int r1 = br.com.xpinc.acquisition.components.databinding.SuccessScreenToolbarBinding.WakelockPlusApi
            int r1 = r1 + 109
            int r3 = r1 % 128
            br.com.xpinc.acquisition.components.databinding.SuccessScreenToolbarBinding.ColorUtilsCompanion = r3
            int r1 = r1 % r0
            int r1 = br.com.xpinc.acquisition.components.R.id.WakelockPlusApiCompanioncodec2
            android.view.View r3 = androidx.viewbinding.ViewBindings.findChildViewById(r6, r1)
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            if (r3 == 0) goto L66
            int r1 = br.com.xpinc.acquisition.components.databinding.SuccessScreenToolbarBinding.WakelockPlusApi
            int r1 = r1 + 79
            int r4 = r1 % 128
            br.com.xpinc.acquisition.components.databinding.SuccessScreenToolbarBinding.ColorUtilsCompanion = r4
            int r1 = r1 % r0
            if (r1 == 0) goto L45
            int r1 = br.com.xpinc.acquisition.components.R.id._BOUNDARY
            android.view.View r4 = androidx.viewbinding.ViewBindings.findChildViewById(r6, r1)
            com.xpinc.soma.typography.SomaTextView r4 = (com.xpinc.soma.typography.SomaTextView) r4
            r5 = 31
            int r5 = r5 / 0
            if (r4 == 0) goto L66
            goto L4f
        L45:
            int r1 = br.com.xpinc.acquisition.components.R.id._BOUNDARY
            android.view.View r4 = androidx.viewbinding.ViewBindings.findChildViewById(r6, r1)
            com.xpinc.soma.typography.SomaTextView r4 = (com.xpinc.soma.typography.SomaTextView) r4
            if (r4 == 0) goto L66
        L4f:
            br.com.xpinc.acquisition.components.databinding.SuccessScreenToolbarBinding r1 = new br.com.xpinc.acquisition.components.databinding.SuccessScreenToolbarBinding
            androidx.constraintlayout.widget.ConstraintLayout r6 = (androidx.constraintlayout.widget.ConstraintLayout) r6
            r1.<init>(r6, r2, r3, r4)
            int r6 = br.com.xpinc.acquisition.components.databinding.SuccessScreenToolbarBinding.ColorUtilsCompanion
            int r6 = r6 + 5
            int r2 = r6 % 128
            br.com.xpinc.acquisition.components.databinding.SuccessScreenToolbarBinding.WakelockPlusApi = r2
            int r6 = r6 % r0
            if (r6 != 0) goto L65
            r6 = 85
            int r6 = r6 / 0
        L65:
            return r1
        L66:
            android.content.res.Resources r6 = r6.getResources()
            java.lang.String r6 = r6.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r6 = r1.concat(r6)
            r0.<init>(r6)
            throw r0
        L7a:
            int r0 = br.com.xpinc.acquisition.components.R.id.FlutterError
            android.view.View r6 = androidx.viewbinding.ViewBindings.findChildViewById(r6, r0)
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            r6 = 0
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.components.databinding.SuccessScreenToolbarBinding.ColorUtilsCompanion(android.view.View):br.com.xpinc.acquisition.components.databinding.SuccessScreenToolbarBinding");
    }

    private ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 111;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.FlutterError;
        }
        throw null;
    }
}
