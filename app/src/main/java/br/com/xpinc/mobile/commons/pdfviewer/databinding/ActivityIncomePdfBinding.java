package br.com.xpinc.mobile.commons.pdfviewer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.ViewFlipper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.mobile.commons.pdfviewer.R;
import com.github.barteksc.pdfviewer.PDFView;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityIncomePdfBinding implements ViewBinding {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;
    public final PDFView ColorUtils;
    public final ProgressBar ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;
    public final LayoutIncomePermissionErrorBinding IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;
    public final ToolbarBlackBinding Messages_gKt;
    private final ConstraintLayout ToggleMessageCompanion;
    public final ViewFlipper WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 53;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ActivityIncomePdfBinding(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, LayoutIncomePermissionErrorBinding layoutIncomePermissionErrorBinding, PDFView pDFView, ProgressBar progressBar, ToolbarBlackBinding toolbarBlackBinding, ViewFlipper viewFlipper) {
        this.ToggleMessageCompanion = constraintLayout;
        this.IsEnabledMessageCompanion = imageView;
        this.FlutterError = constraintLayout2;
        this.IsEnabledMessage = layoutIncomePermissionErrorBinding;
        this.ColorUtils = pDFView;
        this.ColorUtilsCompanion = progressBar;
        this.Messages_gKt = toolbarBlackBinding;
        this.WakelockPlusApiCompanion = viewFlipper;
    }

    public static ActivityIncomePdfBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 3;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ActivityIncomePdfBinding activityIncomePdfBindingColorUtils = ColorUtils(layoutInflater);
        int i4 = ToggleMessage + 43;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 59 / 0;
        }
        return activityIncomePdfBindingColorUtils;
    }

    private static ActivityIncomePdfBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 63;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ActivityIncomePdfBinding activityIncomePdfBindingIsEnabledMessage = IsEnabledMessage(layoutInflater.inflate(R.layout.ColorUtilsCompanion, (ViewGroup) null, false));
        int i4 = ToggleMessage + 5;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return activityIncomePdfBindingIsEnabledMessage;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r2
      0x0027: PHI (r2v3 android.widget.ImageView) = (r2v2 android.widget.ImageView), (r2v9 android.widget.ImageView) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.mobile.commons.pdfviewer.databinding.ActivityIncomePdfBinding IsEnabledMessage(android.view.View r12) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.pdfviewer.databinding.ActivityIncomePdfBinding.WakelockPlusApi
            int r1 = r1 + 101
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.pdfviewer.databinding.ActivityIncomePdfBinding.ToggleMessage = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1d
            int r1 = br.com.xpinc.mobile.commons.pdfviewer.R.id.FlutterError
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            r3 = 45
            int r3 = r3 / 0
            if (r2 == 0) goto L8a
            goto L27
        L1d:
            int r1 = br.com.xpinc.mobile.commons.pdfviewer.R.id.FlutterError
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            if (r2 == 0) goto L8a
        L27:
            r5 = r2
            r6 = r12
            androidx.constraintlayout.widget.ConstraintLayout r6 = (androidx.constraintlayout.widget.ConstraintLayout) r6
            int r1 = br.com.xpinc.mobile.commons.pdfviewer.R.id.Messages_gKt
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            if (r2 == 0) goto L8a
            int r1 = br.com.xpinc.mobile.commons.pdfviewer.databinding.ActivityIncomePdfBinding.ToggleMessage
            int r1 = r1 + 1
            int r3 = r1 % 128
            br.com.xpinc.mobile.commons.pdfviewer.databinding.ActivityIncomePdfBinding.WakelockPlusApi = r3
            int r1 = r1 % r0
            br.com.xpinc.mobile.commons.pdfviewer.databinding.LayoutIncomePermissionErrorBinding r7 = br.com.xpinc.mobile.commons.pdfviewer.databinding.LayoutIncomePermissionErrorBinding.ColorUtils(r2)
            int r1 = br.com.xpinc.mobile.commons.pdfviewer.R.id.ToggleMessage
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            r8 = r2
            com.github.barteksc.pdfviewer.PDFView r8 = (com.github.barteksc.pdfviewer.PDFView) r8
            if (r8 == 0) goto L8a
            int r1 = br.com.xpinc.mobile.commons.pdfviewer.R.id.ToggleMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            r9 = r2
            android.widget.ProgressBar r9 = (android.widget.ProgressBar) r9
            if (r9 == 0) goto L8a
            int r1 = br.com.xpinc.mobile.commons.pdfviewer.databinding.ActivityIncomePdfBinding.WakelockPlusApi
            int r1 = r1 + 73
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.pdfviewer.databinding.ActivityIncomePdfBinding.ToggleMessage = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L80
            int r1 = br.com.xpinc.mobile.commons.pdfviewer.R.id.WakelockPlusApiCompanioncodec2
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            if (r0 == 0) goto L8a
            br.com.xpinc.mobile.commons.pdfviewer.databinding.ToolbarBlackBinding r10 = br.com.xpinc.mobile.commons.pdfviewer.databinding.ToolbarBlackBinding.ColorUtilsCompanion(r0)
            int r1 = br.com.xpinc.mobile.commons.pdfviewer.R.id.WakelockPlusApiCompanionExternalSyntheticLambda0
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r12, r1)
            r11 = r0
            android.widget.ViewFlipper r11 = (android.widget.ViewFlipper) r11
            if (r11 == 0) goto L8a
            br.com.xpinc.mobile.commons.pdfviewer.databinding.ActivityIncomePdfBinding r12 = new br.com.xpinc.mobile.commons.pdfviewer.databinding.ActivityIncomePdfBinding
            r3 = r12
            r4 = r6
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            return r12
        L80:
            int r0 = br.com.xpinc.mobile.commons.pdfviewer.R.id.WakelockPlusApiCompanioncodec2
            androidx.viewbinding.ViewBindings.findChildViewById(r12, r0)
            r12 = 0
            r12.hashCode()
            throw r12
        L8a:
            android.content.res.Resources r12 = r12.getResources()
            java.lang.String r12 = r12.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r12 = r1.concat(r12)
            r0.<init>(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.pdfviewer.databinding.ActivityIncomePdfBinding.IsEnabledMessage(android.view.View):br.com.xpinc.mobile.commons.pdfviewer.databinding.ActivityIncomePdfBinding");
    }

    public final ConstraintLayout IsEnabledMessage() {
        ConstraintLayout constraintLayout;
        int i = 2 % 2;
        int i2 = ToggleMessage + 117;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        if (i2 % 2 != 0) {
            constraintLayout = this.ToggleMessageCompanion;
            int i4 = 64 / 0;
        } else {
            constraintLayout = this.ToggleMessageCompanion;
        }
        int i5 = i3 + 95;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 2 / 0;
        }
        return constraintLayout;
    }
}
